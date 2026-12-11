package com.polytech.polytech.Service;

import com.polytech.polytech.dto.CoordonneesDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.entity.coordonnees;
import com.polytech.polytech.mapper.CoordonneesMapper;
import com.polytech.polytech.repository.CoordonneesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CoordonneesService {

    private final CoordonneesRepository coordonneesRepository;
    private final BoiteService boiteService;
    private final CoordonneesMapper coordonneesMapper;

    public CoordonneesService(CoordonneesRepository coordonneesRepository,
                              BoiteService boiteService,
                              CoordonneesMapper coordonneesMapper) {
        this.coordonneesRepository = coordonneesRepository;
        this.boiteService = boiteService;
        this.coordonneesMapper = coordonneesMapper;
    }

    @Transactional(readOnly = true)
    public List<CoordonneesDTO> getAllCoordonnees() {
        return coordonneesRepository.findAll()
                .stream()
                .map(coordonneesMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CoordonneesDTO> getCoordonneesByBoiteId(Long boiteId) {
        return coordonneesRepository.findByBoiteId(boiteId)
                .stream()
                .map(coordonneesMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public CoordonneesDTO getCoordonneesById(Long id) {
        coordonnees entity = getById(id);
        return coordonneesMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public coordonnees getById(Long id) {
        return coordonneesRepository.findById(id)
                .orElseThrow(() -> coordonneesNotFound(id));
    }

    public CoordonneesDTO createCoordonnees(CoordonneesDTO dto) {
        coordonnees entity = coordonneesMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nouvel enregistrement

        attachBoiteIfPresent(entity, dto.boiteId());

        coordonnees saved = coordonneesRepository.save(entity);
        return coordonneesMapper.toDto(saved);
    }

    public CoordonneesDTO updateCoordonnees(Long id, CoordonneesDTO dto) {
        coordonnees existing = getById(id);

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
        boite b = boiteService.getById(boiteId);
        entity.setBoite(b);
    }

    private ResponseStatusException coordonneesNotFound(Long id) {
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Coordonnées introuvables avec l'id : " + id);
    }
}