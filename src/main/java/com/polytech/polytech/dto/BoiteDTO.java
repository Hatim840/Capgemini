package com.polytech.polytech.dto;

public record BoiteDTO(
        Long id,
        String nom,
        Integer quantite,
        String description
) {}