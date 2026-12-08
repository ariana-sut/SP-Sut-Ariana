package com.alpineguide.service;

import com.alpineguide.dto.CragSummary;
import com.alpineguide.dto.GlobalStats;
import com.alpineguide.dto.PitchView;
import com.alpineguide.dto.RouteInfo;
import com.alpineguide.dto.RouteSummary;
import com.alpineguide.exception.NotFoundException;
import com.alpineguide.model.Crag;
import com.alpineguide.model.Pitch;
import com.alpineguide.model.Route;
import com.alpineguide.repository.CragRepository;
import com.alpineguide.repository.PitchRepository;
import com.alpineguide.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.TreeMap;

@Service
public class GuideService {

    private final CragRepository cragRepository;
    private final RouteRepository routeRepository;
    private final PitchRepository pitchRepository;

    public GuideService(CragRepository cragRepository,
                        RouteRepository routeRepository,
                        PitchRepository pitchRepository) {
        this.cragRepository = cragRepository;
        this.routeRepository = routeRepository;
        this.pitchRepository = pitchRepository;
    }

    public Crag addCrag(Crag crag) {
        crag.setId(null);
        crag.setRoutes(new ArrayList<>());
        return cragRepository.save(crag);
    }

    @Transactional
    public Route addRoute(Long cragId, Route route) {
        Crag crag = getCrag(cragId);
        route.setId(null);
        route.setPitches(new ArrayList<>());
        route.setCrag(crag);
        return routeRepository.save(route);
    }

    @Transactional
    public Pitch addPitch(Long routeId, Pitch pitch) {
        Route route = getRoute(routeId);
        pitch.setId(null);
        pitch.setRoute(route);
        if (pitch.getPitchNumber() == null) {
            int next = route.getPitches().stream()
                    .map(Pitch::getPitchNumber)
                    .filter(Objects::nonNull)
                    .mapToInt(Integer::intValue)
                    .max()
                    .orElse(0) + 1;
            pitch.setPitchNumber(next);
        }
        return pitchRepository.save(pitch);
    }

    @Transactional
    public Crag updateCrag(Long id, Crag data) {
        Crag crag = getCrag(id);
        crag.setName(data.getName());
        crag.setMassif(data.getMassif());
        crag.setCountry(data.getCountry());
        return cragRepository.save(crag);
    }

    @Transactional
    public Route updateRoute(Long id, Route data) {
        Route route = getRoute(id);
        route.setName(data.getName());
        route.setOpenedBy(data.getOpenedBy());
        route.setYearOpened(data.getYearOpened());
        return routeRepository.save(route);
    }

    @Transactional
    public Pitch updatePitch(Long id, Pitch data) {
        Pitch pitch = getPitch(id);
        if (data.getPitchNumber() != null) {
            pitch.setPitchNumber(data.getPitchNumber());
        }
        pitch.setDescription(data.getDescription());
        pitch.setImageUrl(data.getImageUrl());
        pitch.setGrade(data.getGrade());
        pitch.setLengthMeters(data.getLengthMeters());
        return pitchRepository.save(pitch);
    }

    @Transactional
    public void deleteCrag(Long id) {
        cragRepository.delete(getCrag(id));
    }

    @Transactional
    public void deleteRoute(Long id) {
        Route route = getRoute(id);
        route.getCrag().getRoutes().remove(route);
    }

    @Transactional
    public void deletePitch(Long id) {
        Pitch pitch = getPitch(id);
        pitch.getRoute().getPitches().remove(pitch);
    }

    public List<Crag> getAllCrags() {
        return cragRepository.findAll();
    }

    public Crag getCrag(Long id) {
        return cragRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Crag-ul cu id " + id + " nu exista"));
    }

    public Route getRoute(Long id) {
        return routeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Traseul cu id " + id + " nu exista"));
    }

    public Pitch getPitch(Long id) {
        return pitchRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pitch-ul cu id " + id + " nu exista"));
    }

    @Transactional(readOnly = true)
    public List<Crag> searchCrags(String q) {
        if (q == null || q.isBlank()) {
            return cragRepository.findAll();
        }
        final String s = q.trim().toLowerCase();
        return cragRepository.findAll().stream()
                .filter(c -> contains(c.getName(), s)
                        || contains(c.getMassif(), s)
                        || contains(c.getCountry(), s))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RouteInfo> searchRoutes(String q, Integer minGrade, Integer maxGrade,
                                        Double minLength, String sortBy) {
        final String s = q == null ? "" : q.trim().toLowerCase();

        Comparator<RouteInfo> comparator;
        if ("grade".equals(sortBy)) {
            comparator = Comparator.comparingInt((RouteInfo r) -> r.maxGrade() == null ? 0 : r.maxGrade()).reversed();
        } else if ("length".equals(sortBy)) {
            comparator = Comparator.comparingDouble((RouteInfo r) -> r.totalLengthMeters()).reversed();
        } else {
            comparator = Comparator.comparing((RouteInfo r) -> r.routeName().toLowerCase());
        }

        return routeRepository.findAll().stream()
                .map(this::toRouteInfo)
                .filter(r -> s.isEmpty()
                        || contains(r.routeName(), s)
                        || contains(r.openedBy(), s)
                        || contains(r.cragName(), s))
                .filter(r -> minGrade == null || (r.maxGrade() != null && r.maxGrade() >= minGrade))
                .filter(r -> maxGrade == null || (r.maxGrade() != null && r.maxGrade() <= maxGrade))
                .filter(r -> minLength == null || r.totalLengthMeters() >= minLength)
                .sorted(comparator)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PitchView> searchPitches(String q, Integer minGrade, Integer maxGrade,
                                         Double minLength, Double maxLength,
                                         String sortBy, Integer limit) {
        final String s = q == null ? "" : q.trim().toLowerCase();

        Comparator<PitchView> byGrade = Comparator
                .comparingInt((PitchView v) -> v.grade() == null ? 0 : v.grade()).reversed();
        Comparator<PitchView> byLength = Comparator
                .comparingDouble((PitchView v) -> v.lengthMeters() == null ? 0 : v.lengthMeters()).reversed();
        Comparator<PitchView> comparator = "length".equals(sortBy) ? byLength : byGrade.thenComparing(byLength);

        List<PitchView> result = pitchRepository.findAll().stream()
                .filter(p -> s.isEmpty()
                        || contains(p.getDescription(), s)
                        || contains(p.getRoute().getName(), s)
                        || contains(p.getRoute().getCrag().getName(), s))
                .filter(p -> minGrade == null || (p.getGrade() != null && p.getGrade() >= minGrade))
                .filter(p -> maxGrade == null || (p.getGrade() != null && p.getGrade() <= maxGrade))
                .filter(p -> minLength == null || (p.getLengthMeters() != null && p.getLengthMeters() >= minLength))
                .filter(p -> maxLength == null || (p.getLengthMeters() != null && p.getLengthMeters() <= maxLength))
                .map(this::toPitchView)
                .sorted(comparator)
                .toList();

        if (limit != null && limit > 0 && limit < result.size()) {
            return new ArrayList<>(result.subList(0, limit));
        }
        return result;
    }

    @Transactional(readOnly = true)
    public RouteSummary summarizeRoute(Long routeId) {
        Route route = getRoute(routeId);
        List<Pitch> pitches = route.getPitches();
        Pitch hardest = hardestOf(pitches);
        return new RouteSummary(
                route.getId(),
                route.getName(),
                pitches.size(),
                totalLength(pitches),
                hardest == null ? null : hardest.getGrade(),
                averageGrade(pitches),
                hardest);
    }

    @Transactional(readOnly = true)
    public CragSummary summarizeCrag(Long cragId) {
        Crag crag = getCrag(cragId);
        List<Pitch> pitches = crag.getRoutes().stream()
                .flatMap(r -> r.getPitches().stream())
                .toList();
        Pitch hardest = hardestOf(pitches);
        return new CragSummary(
                crag.getId(),
                crag.getName(),
                crag.getRoutes().size(),
                pitches.size(),
                totalLength(pitches),
                hardest == null ? null : hardest.getGrade(),
                averageGrade(pitches),
                hardest == null ? null : hardest.getRoute().getName());
    }

    @Transactional(readOnly = true)
    public GlobalStats globalStats() {
        List<Pitch> pitches = pitchRepository.findAll();
        Pitch hardest = hardestOf(pitches);

        Map<Integer, Long> distribution = new TreeMap<>();
        for (int g = 1; g <= 10; g++) {
            distribution.put(g, 0L);
        }
        for (Pitch p : pitches) {
            if (p.getGrade() != null) {
                distribution.merge(p.getGrade(), 1L, Long::sum);
            }
        }

        return new GlobalStats(
                cragRepository.count(),
                routeRepository.count(),
                pitches.size(),
                totalLength(pitches),
                hardest == null ? null : hardest.getGrade(),
                averageGrade(pitches),
                hardest == null ? null : toPitchView(hardest),
                distribution);
    }

    private boolean contains(String value, String needle) {
        return value != null && value.toLowerCase().contains(needle);
    }

    private RouteInfo toRouteInfo(Route r) {
        List<Pitch> pitches = r.getPitches();
        Pitch hardest = hardestOf(pitches);
        Crag crag = r.getCrag();
        return new RouteInfo(
                r.getId(),
                r.getName(),
                r.getOpenedBy(),
                r.getYearOpened(),
                crag.getId(),
                crag.getName(),
                pitches.size(),
                totalLength(pitches),
                hardest == null ? null : hardest.getGrade(),
                averageGrade(pitches));
    }

    private PitchView toPitchView(Pitch p) {
        Route route = p.getRoute();
        Crag crag = route.getCrag();
        return new PitchView(
                p.getId(),
                p.getPitchNumber(),
                p.getDescription(),
                p.getImageUrl(),
                p.getGrade(),
                p.getLengthMeters(),
                route.getId(),
                route.getName(),
                crag.getId(),
                crag.getName());
    }

    private double totalLength(List<Pitch> pitches) {
        return pitches.stream()
                .filter(p -> p.getLengthMeters() != null)
                .mapToDouble(Pitch::getLengthMeters)
                .sum();
    }

    private Pitch hardestOf(List<Pitch> pitches) {
        return pitches.stream()
                .filter(p -> p.getGrade() != null)
                .max(Comparator.comparingInt(Pitch::getGrade))
                .orElse(null);
    }

    private Double averageGrade(List<Pitch> pitches) {
        OptionalDouble avg = pitches.stream()
                .filter(p -> p.getGrade() != null)
                .mapToInt(Pitch::getGrade)
                .average();
        return avg.isPresent() ? Double.valueOf(Math.round(avg.getAsDouble() * 100.0) / 100.0) : null;
    }
}
