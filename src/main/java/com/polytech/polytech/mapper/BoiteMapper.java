package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.entity.boite;
import org.springframework.stereotype.Component;

@Component
public class BoiteMapper {

    public BoiteDTO toDto(boite entity) {
        if (entity == null) {
            return null;
        }
        return new BoiteDTO(entity.getId(), entity.getNom(), entity.getQuantite(), entity.getDescription()
        );
    }

    public boite toEntity(BoiteDTO dto) {
        if (dto == null) {
            return null;
        }
        boite entity = new boite();
        entity.setId(dto.id());
        entity.setNom(dto.nom());
        entity.setQuantite(dto.quantite());
        entity.setDescription(dto.description());
        return entity;
    }
}