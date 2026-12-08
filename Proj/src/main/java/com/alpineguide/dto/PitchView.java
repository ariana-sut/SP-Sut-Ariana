package com.alpineguide.dto;

public record PitchView(
        Long pitchId,
        Integer pitchNumber,
        String description,
        String imageUrl,
        Integer grade,
        Double lengthMeters,
        Long routeId,
        String routeName,
        Long cragId,
        String cragName) {
}