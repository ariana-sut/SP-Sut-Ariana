package com.alpineguide.dto;

public record RouteInfo(
        Long routeId,
        String routeName,
        String openedBy,
        Integer yearOpened,
        Long cragId,
        String cragName,
        int pitchCount,
        double totalLengthMeters,
        Integer maxGrade,
        Double averageGrade) {
}