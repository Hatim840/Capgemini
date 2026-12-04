package com.polytech.polytech.Service;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.entity.reservation;
import com.polytech.polytech.entity.utilisateur;
import com.polytech.polytech.mapper.ReservationMapper;
import com.polytech.polytech.repository.BoiteRepository;
import com.polytech.polytech.repository.ReservationRepository;
import com.polytech.polytech.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final BoiteRepository boiteRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                              UtilisateurRepository utilisateurRepository,
                              BoiteRepository boiteRepository,
                              ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.boiteRepository = boiteRepository;
        this.reservationMapper = reservationMapper;
    }

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    public ReservationDTO getReservationById(Long id) {
        reservation existing = findReservationOrThrow(id);
        return reservationMapper.toDto(existing);
    }

    public ReservationDTO createReservation(ReservationDTO dto) {
        reservation entity = reservationMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nv enregistrement

        entity.setUtilisateur(findUtilisateurOrThrow(dto.utilisateurId()));
        entity.setBoite(findBoiteOrThrow(dto.boiteId()));

        reservation saved = reservationRepository.save(entity);
        return reservationMapper.toDto(saved);
    }

    public ReservationDTO updateReservation(Long id, ReservationDTO dto) {
        reservation existing = findReservationOrThrow(id);

        existing.setReservation(dto.reservationVal());
        existing.setDateDebut(dto.dateDebut());
        existing.setDateFin(dto.dateFin());

        if (dto.utilisateurId() != null) {
            existing.setUtilisateur(findUtilisateurOrThrow(dto.utilisateurId()));
        }
        if (dto.boiteId() != null) {
            existing.setBoite(findBoiteOrThrow(dto.boiteId()));
        }

        reservation updated = reservationRepository.save(existing);
        return reservationMapper.toDto(updated);
    }

    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw reservationNotFound(id);
        }
        reservationRepository.deleteById(id);
    }

    private reservation findReservationOrThrow(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> reservationNotFound(id));
    }

    private utilisateur findUtilisateurOrThrow(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> utilisateurNotFound(id));
    }

    private boite findBoiteOrThrow(Long id) {
        return boiteRepository.findById(id)
                .orElseThrow(() -> boiteNotFound(id));
    }

    private RuntimeException reservationNotFound(Long id) {
        return new RuntimeException("Réservation introuvable avec l'id : " + id);
    }

    private RuntimeException utilisateurNotFound(Long id) {
        return new RuntimeException("Utilisateur introuvable avec l'id : " + id);
    }

    private RuntimeException boiteNotFound(Long id) {
        return new RuntimeException("Boîte introuvable avec l'id : " + id);
    }
}