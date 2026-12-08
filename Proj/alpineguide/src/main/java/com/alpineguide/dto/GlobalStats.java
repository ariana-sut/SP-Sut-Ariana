package com.alpineguide.dto;

import java.util.Map;

public record GlobalStats(
        long cragCount,
        long routeCount,
        long pitchCount,
        double totalLengthMeters,
        Integer maxGrade,
        Double averageGrade,
        PitchView hardestPitch,
        Map<Integer, Long> gradeDistribution) {
}