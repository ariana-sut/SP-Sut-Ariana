package com.alpineguide.dto;

public record CragSummary(
        Long cragId,
        String cragName,
        int routeCount,
        int pitchCount,
        double totalLengthMeters,
        Integer maxGrade,
        Double averageGrade,
        String hardestRouteName) {
}