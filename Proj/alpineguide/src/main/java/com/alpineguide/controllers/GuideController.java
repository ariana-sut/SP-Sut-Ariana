package com.alpineguide.controllers;

import com.alpineguide.dto.CragSummary;
import com.alpineguide.dto.GlobalStats;
import com.alpineguide.dto.PitchView;
import com.alpineguide.dto.RouteInfo;
import com.alpineguide.dto.RouteSummary;
import com.alpineguide.model.Crag;
import com.alpineguide.model.Pitch;
import com.alpineguide.model.Route;
import com.alpineguide.service.GuideService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GuideController {

    private final GuideService service;

    public GuideController(GuideService service) {
        this.service = service;
    }

    @PostMapping("/crags")
    @ResponseStatus(HttpStatus.CREATED)
    public Crag addCrag(@Valid @RequestBody Crag crag) {
        return service.addCrag(crag);
    }

    @PostMapping("/crags/{cragId}/routes")
    @ResponseStatus(HttpStatus.CREATED)
    public Route addRoute(@PathVariable Long cragId, @Valid @RequestBody Route route) {
        return service.addRoute(cragId, route);
    }

    @PostMapping("/routes/{routeId}/pitches")
    @ResponseStatus(HttpStatus.CREATED)
    public Pitch addPitch(@PathVariable Long routeId, @Valid @RequestBody Pitch pitch) {
        return service.addPitch(routeId, pitch);
    }

    @PutMapping("/crags/{cragId}")
    public Crag updateCrag(@PathVariable Long cragId, @Valid @RequestBody Crag crag) {
        return service.updateCrag(cragId, crag);
    }

    @PutMapping("/routes/{routeId}")
    public Route updateRoute(@PathVariable Long routeId, @Valid @RequestBody Route route) {
        return service.updateRoute(routeId, route);
    }

    @PutMapping("/pitches/{pitchId}")
    public Pitch updatePitch(@PathVariable Long pitchId, @Valid @RequestBody Pitch pitch) {
        return service.updatePitch(pitchId, pitch);
    }

    @DeleteMapping("/crags/{cragId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCrag(@PathVariable Long cragId) {
        service.deleteCrag(cragId);
    }

    @DeleteMapping("/routes/{routeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRoute(@PathVariable Long routeId) {
        service.deleteRoute(routeId);
    }

    @DeleteMapping("/pitches/{pitchId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePitch(@PathVariable Long pitchId) {
        service.deletePitch(pitchId);
    }

    @GetMapping("/crags")
    public List<Crag> getAllCrags() {
        return service.getAllCrags();
    }

    @GetMapping("/crags/{cragId}")
    public Crag getCrag(@PathVariable Long cragId) {
        return service.getCrag(cragId);
    }

    @GetMapping("/routes/{routeId}")
    public Route getRoute(@PathVariable Long routeId) {
        return service.getRoute(routeId);
    }

    @GetMapping("/pitches/{pitchId}")
    public Pitch getPitch(@PathVariable Long pitchId) {
        return service.getPitch(pitchId);
    }

    @GetMapping("/crags/search")
    public List<Crag> searchCrags(@RequestParam(name = "q", required = false) String q) {
        return service.searchCrags(q);
    }

    @GetMapping("/routes/search")
    public List<RouteInfo> searchRoutes(
            @RequestParam(name = "q", required = false) String q,
            @RequestParam(name = "minGrade", required = false) Integer minGrade,
            @RequestParam(name = "maxGrade", required = false) Integer maxGrade,
            @RequestParam(name = "minLength", required = false) Double minLength,
            @RequestParam(name = "sortBy", required = false) String sortBy) {
        return service.searchRoutes(q, minGrade, maxGrade, minLength, sortBy);
    }

    @GetMapping("/pitches/search")
    public List<PitchView> searchPitches(
            @RequestParam(name = "q", required = false) String q,
            @RequestParam(name = "minGrade", required = false) Integer minGrade,
            @RequestParam(name = "maxGrade", required = false) Integer maxGrade,
            @RequestParam(name = "minLength", required = false) Double minLength,
            @RequestParam(name = "maxLength", required = false) Double maxLength,
            @RequestParam(name = "sortBy", required = false) String sortBy,
            @RequestParam(name = "limit", required = false) Integer limit) {
        return service.searchPitches(q, minGrade, maxGrade, minLength, maxLength, sortBy, limit);
    }

    @GetMapping("/crags/{cragId}/summary")
    public CragSummary summarizeCrag(@PathVariable Long cragId) {
        return service.summarizeCrag(cragId);
    }

    @GetMapping("/routes/{routeId}/summary")
    public RouteSummary summarizeRoute(@PathVariable Long routeId) {
        return service.summarizeRoute(routeId);
    }

    @GetMapping("/stats")
    public GlobalStats globalStats() {
        return service.globalStats();
    }
}
