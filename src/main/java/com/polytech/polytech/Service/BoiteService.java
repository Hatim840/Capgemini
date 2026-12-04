package com.polytech.polytech.Service;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.mapper.BoiteMapper;
import com.polytech.polytech.repository.BoiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoiteService {

    private final BoiteRepository boiteRepository;
    private final BoiteMapper boiteMapper;

    public BoiteService(BoiteRepository boiteRepository, BoiteMapper boiteMapper) {
        this.boiteRepository = boiteRepository;
        this.boiteMapper = boiteMapper;
    }

    public List<BoiteDTO> getAllBoites() {
        return boiteRepository.findAll()
                .stream()
                .map(boiteMapper::toDto)
                .toList();
    }

    public BoiteDTO getBoiteById(Long id) {
        boite entity = findBoiteOrThrow(id);
        return boiteMapper.toDto(entity);
    }

    public BoiteDTO createBoite(BoiteDTO dto) {
        boite entity = boiteMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nv enregistrement

        boite saved = boiteRepository.save(entity);
        return boiteMapper.toDto(saved);
    }

    public BoiteDTO updateBoite(Long id, BoiteDTO dto) {
        boite existing = findBoiteOrThrow(id);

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

    private boite findBoiteOrThrow(Long id) {
        return boiteRepository.findById(id)
                .orElseThrow(() -> boiteNotFound(id));
    }

    private RuntimeException boiteNotFound(Long id) {
        return new RuntimeException("Boîte introuvable avec l'id : " + id);
    }
}