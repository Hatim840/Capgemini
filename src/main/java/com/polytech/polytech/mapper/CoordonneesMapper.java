package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.CoordonneesDTO;
import com.polytech.polytech.entity.coordonnees;
import org.springframework.stereotype.Component;

@Component
public class CoordonneesMapper {

    public CoordonneesDTO toDto(coordonnees entity) {
        if (entity == null) {
            return null;
        }
        Long boiteId = (entity.getBoite() != null) ? entity.getBoite().getId() : null;
        return new CoordonneesDTO(
                entity.getId(),
                entity.getLatitude(),
                entity.getLongitude(),
                boiteId
        );
    }

    public coordonnees toEntity(CoordonneesDTO dto) {
        if (dto == null) {
            return null;
        }
        coordonnees entity = new coordonnees();
        entity.setId(dto.id());
        entity.setLatitude(dto.latitude());
        entity.setLongitude(dto.longitude());
        // L'association entity.setBoite(...) via dto.boiteId() sera gérée dans CoordonneesService
        return entity;
    }
}