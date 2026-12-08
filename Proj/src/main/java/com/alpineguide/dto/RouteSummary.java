package com.alpineguide.dto;

import com.alpineguide.model.Pitch;

public record RouteSummary(
        Long routeId,
        String routeName,
        int pitchCount,
        double totalLengthMeters,
        Integer maxGrade,
        Double averageGrade,
        Pitch hardestPitch) {
}