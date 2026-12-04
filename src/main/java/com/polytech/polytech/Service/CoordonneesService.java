package com.polytech.polytech.Service;

import com.polytech.polytech.dto.CoordonneesDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.entity.coordonnees;
import com.polytech.polytech.mapper.CoordonneesMapper;
import com.polytech.polytech.repository.BoiteRepository;
import com.polytech.polytech.repository.CoordonneesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoordonneesService {

    private final CoordonneesRepository coordonneesRepository;
    private final BoiteRepository boiteRepository;
    private final CoordonneesMapper coordonneesMapper;

    public CoordonneesService(CoordonneesRepository coordonneesRepository,
                              BoiteRepository boiteRepository,
                              CoordonneesMapper coordonneesMapper) {
        this.coordonneesRepository = coordonneesRepository;
        this.boiteRepository = boiteRepository;
        this.coordonneesMapper = coordonneesMapper;
    }

    public List<CoordonneesDTO> getAllCoordonnees() {
        return coordonneesRepository.findAll()
                .stream()
                .map(coordonneesMapper::toDto)
                .toList();
    }

    public CoordonneesDTO getCoordonneesById(Long id) {
        coordonnees entity = findCoordonneesOrThrow(id);
        return coordonneesMapper.toDto(entity);
    }

    public CoordonneesDTO createCoordonnees(CoordonneesDTO dto) {
        coordonnees entity = coordonneesMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nv enregistrement

        attachBoiteIfPresent(entity, dto.boiteId());

        coordonnees saved = coordonneesRepository.save(entity);
        return coordonneesMapper.toDto(saved);
    }

    public CoordonneesDTO updateCoordonnees(Long id, CoordonneesDTO dto) {
        coordonnees existing = findCoordonneesOrThrow(id);

        existing.setLatitude(dto.latitude());
        existing.setLongitude(dto.longitude());

        attachBoiteIfPresent(existing, dto.boiteId());

        coordonnees updated = coordonneesRepository.save(existing);
        return coordonneesMapper.toDto(updated);
    }

    public void deleteCoordonnees(Long id) {
        if (!coordonneesRepository.existsById(id)) {
            throw coordonneesNotFound(id);
        }
        coordonneesRepository.deleteById(id);
    }

    private void attachBoiteIfPresent(coordonnees entity, Long boiteId) {
        if (boiteId == null) {
            return;
        }

        boite b = boiteRepository.findById(boiteId)
                .orElseThrow(() -> boiteNotFound(boiteId));
        entity.setBoite(b);
    }

    private coordonnees findCoordonneesOrThrow(Long id) {
        return coordonneesRepository.findById(id)
                .orElseThrow(() -> coordonneesNotFound(id));
    }

    private RuntimeException coordonneesNotFound(Long id) {
        return new RuntimeException("Coordonnées introuvables avec l'id : " + id);
    }

    private RuntimeException boiteNotFound(Long id) {
        return new RuntimeException("Boîte introuvable avec l'id : " + id);
    }
}