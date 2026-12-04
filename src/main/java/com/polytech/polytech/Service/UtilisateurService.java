package com.polytech.polytech.Service;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.entity.utilisateur;
import com.polytech.polytech.mapper.UtilisateurMapper;
import com.polytech.polytech.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    public UtilisateurService(UtilisateurRepository utilisateurRepository, UtilisateurMapper utilisateurMapper) {
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapper = utilisateurMapper;
    }

    public List<UtilisateurDTO> getAllUtilisateurs() {
        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toDto)
                .toList();
    }

    public UtilisateurDTO getUtilisateurById(Long id) {
        utilisateur existing = findUtilisateurOrThrow(id);
        return utilisateurMapper.toDto(existing);
    }

    public UtilisateurDTO createUtilisateur(UtilisateurDTO dto) {
        utilisateur entity = utilisateurMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nouvel enregistrement

        utilisateur saved = utilisateurRepository.save(entity);
        return utilisateurMapper.toDto(saved);
    }

    public UtilisateurDTO updateUtilisateur(Long id, UtilisateurDTO dto) {
        utilisateur existing = findUtilisateurOrThrow(id);

        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setMail(dto.mail());
        existing.setUsername(dto.username());

        utilisateur updated = utilisateurRepository.save(existing);
        return utilisateurMapper.toDto(updated);
    }

    public void deleteUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw utilisateurNotFound(id);
        }
        utilisateurRepository.deleteById(id);
    }

    private utilisateur findUtilisateurOrThrow(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> utilisateurNotFound(id));
    }

    private RuntimeException utilisateurNotFound(Long id) {
        return new RuntimeException("Utilisateur introuvable avec l'id : " + id);
    }
}