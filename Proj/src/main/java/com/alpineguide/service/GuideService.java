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
}
