package com.polytech.polytech.dto;

public record CoordonneesDTO(
        Long id,
        String latitude,
        String longitude,
        Long boiteId
) {}