package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.entity.utilisateur;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    public UtilisateurDTO toDto(utilisateur entity) {
        if (entity == null) {
            return null;
        }
        return new UtilisateurDTO(entity.getId(), entity.getNom(), entity.getPrenom(), entity.getMail(), entity.getUsername());
    }

    public utilisateur toEntity(UtilisateurDTO dto) {
        if (dto == null) {
            return null;
        }
        utilisateur entity = new utilisateur();
        entity.setId(dto.id());
        entity.setNom(dto.nom());
        entity.setPrenom(dto.prenom());
        entity.setMail(dto.mail());
        entity.setUsername(dto.username());
        return entity;
    }
}