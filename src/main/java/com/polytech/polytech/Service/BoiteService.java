package com.polytech.polytech.Service;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.mapper.BoiteMapper;
import com.polytech.polytech.repository.BoiteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class BoiteService {

    private final BoiteRepository boiteRepository;
    private final BoiteMapper boiteMapper;

    public BoiteService(BoiteRepository boiteRepository, BoiteMapper boiteMapper) {
        this.boiteRepository = boiteRepository;
        this.boiteMapper = boiteMapper;
    }

    @Transactional(readOnly = true)
    public List<BoiteDTO> getAllBoites() {
        return boiteRepository.findAll()
                .stream()
                .map(boiteMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public BoiteDTO getBoiteById(Long id) {
        boite entity = getById(id);
        return boiteMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public boite getById(Long id) {
        return boiteRepository.findById(id)
                .orElseThrow(() -> boiteNotFound(id));
    }

    public BoiteDTO createBoite(BoiteDTO dto) {
        boite entity = boiteMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nouvel enregistrement

        boite saved = boiteRepository.save(entity);
        return boiteMapper.toDto(saved);
    }

    public BoiteDTO updateBoite(Long id, BoiteDTO dto) {
        boite existing = getById(id);

        existing.setNom(dto.nom());
        existing.setQuantite(dto.quantite());
        existing.setDescription(dto.description());

        boite updated = boiteRepository.save(existing);
        return boiteMapper.toDto(updated);
    }

    public void deleteBoite(Long id) {
        if (!boiteRepository.existsById(id)) {
            throw boiteNotFound(id);
        }
        boiteRepository.deleteById(id);
    }

    private ResponseStatusException boiteNotFound(Long id) {
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Boîte introuvable avec l'id : " + id);
    }
}