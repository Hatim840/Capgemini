package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.entity.reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationDTO toDto(reservation entity) {
        if (entity == null) {
            return null;
        }
        Long utilisateurId = (entity.getUtilisateur() != null) ? entity.getUtilisateur().getId() : null;
        Long boiteId = (entity.getBoite() != null) ? entity.getBoite().getId() : null;

        return new ReservationDTO(entity.getId(), utilisateurId, boiteId, entity.getReservation(), entity.getDateDebut(), entity.getDateFin());
    }

    public reservation toEntity(ReservationDTO dto) {
        if (dto == null) {
            return null;
        }
        reservation entity = new reservation();
        entity.setId(dto.id());
        entity.setReservation(dto.reservationVal());
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        return entity;
    }
}