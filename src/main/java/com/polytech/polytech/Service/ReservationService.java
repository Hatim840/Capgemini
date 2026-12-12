package com.polytech.polytech.Service;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.entity.boite;
import com.polytech.polytech.entity.reservation;
import com.polytech.polytech.entity.utilisateur;
import com.polytech.polytech.mapper.ReservationMapper;
import com.polytech.polytech.repository.ReservationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurService utilisateurService;
    private final BoiteService boiteService;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository, UtilisateurService utilisateurService, BoiteService boiteService, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.utilisateurService = utilisateurService;
        this.boiteService = boiteService;
        this.reservationMapper = reservationMapper;
    }

    @Transactional(readOnly = true)
    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservationDTO> getReservationsByUtilisateurId(Long utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId)
                .stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservationDTO> getReservationsByBoiteId(Long boiteId) {
        return reservationRepository.findByBoiteId(boiteId)
                .stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReservationDTO getReservationById(Long id) {
        reservation entity = getById(id);
        return reservationMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public reservation getById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> reservationNotFound(id));
    }

    public ReservationDTO createReservation(ReservationDTO dto) {
        validateReservationData(dto);

        utilisateur u = utilisateurService.getById(dto.utilisateurId());
        boite b = boiteService.getById(dto.boiteId());

        int nbDemande = dto.reservationVal();
        int stockActuel = (b.getQuantite() != null) ? b.getQuantite() : 0;

        if (stockActuel < nbDemande) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Stock insuffisant dans cette boîte (disponible : " + stockActuel + ")");
        }

        // Décrémente le stock disponible dans la boîte
        b.setQuantite(stockActuel - nbDemande);

        reservation entity = reservationMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nv enregistrement
        entity.setReservation(nbDemande);
        entity.setUtilisateur(u);
        entity.setBoite(b);

        reservation saved = reservationRepository.save(entity);
        return reservationMapper.toDto(saved);
    }


    public ReservationDTO updateReservation(Long id, ReservationDTO dto) {
        validateReservationData(dto);

        reservation existing = getById(id);

        // Récupère l'ancienne boîte et la quantité déjà réservée
        boite ancienneBoite = existing.getBoite();
        int ancienneQuantite = existing.getReservation();

        // Récupère la nouvelle boîte et la quantité demandée
        boite nouvelleBoite = boiteService.getById(dto.boiteId());
        int nouvelleQuantite = dto.reservationVal();

        int stockDisponible = nouvelleBoite.getQuantite() != null
                ? nouvelleBoite.getQuantite()
                : 0;

        // Si on conserve la même boîte, on réintègre temporairement
        // l'ancienne quantité pour calculer le nouveau stock disponible
        boolean memeBoite = java.util.Objects.equals(
                ancienneBoite.getId(),
                nouvelleBoite.getId()
        );

        if (memeBoite) {
            stockDisponible += ancienneQuantite;
        }

        // Vérifie que le stock permet la nouvelle réservation
        if (stockDisponible < nouvelleQuantite) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Stock insuffisant dans cette boîte (disponible : "
                            + stockDisponible + ")"
            );
        }

        // Si on change de boîte, on restitue le stock dans l'ancienne
        if (!memeBoite) {
            ancienneBoite.setQuantite(
                    (ancienneBoite.getQuantite() != null
                            ? ancienneBoite.getQuantite()
                            : 0) + ancienneQuantite
            );
        }

        // Décrémente le stock de la nouvelle boîte
        nouvelleBoite.setQuantite(stockDisponible - nouvelleQuantite);

        // Met à jour les informations de la réservation
        existing.setReservation(nouvelleQuantite);
        existing.setDateDebut(dto.dateDebut());
        existing.setDateFin(dto.dateFin());
        existing.setUtilisateur(utilisateurService.getById(dto.utilisateurId()));
        existing.setBoite(nouvelleBoite);

        reservation updated = reservationRepository.save(existing);

        return reservationMapper.toDto(updated);
    }


    public void deleteReservation(Long id) {
        reservation existing = getById(id);

        // Restitue la quantité réservée dans la boîte
        boite b = existing.getBoite();
        if (b != null && existing.getReservation() != null) {
            int stockActuel = (b.getQuantite() != null) ? b.getQuantite() : 0;
            b.setQuantite(stockActuel + existing.getReservation());
        }

        reservationRepository.delete(existing);
    }


    /**
     * Vérifie que les données de réservation sont valides.
     */
    private void validateReservationData(ReservationDTO dto) {

        if (dto == null || dto.utilisateurId() == null || dto.boiteId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "L'identifiant de l'utilisateur et de la boîte sont obligatoires"
            );
        }

        // Vérification de la quantité réservée
        if (dto.reservationVal() == null || dto.reservationVal() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La quantité réservée doit être supérieure à zéro"
            );
        }

        // Vérification des dates
        if (dto.dateDebut() == null || dto.dateFin() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Les dates de début et de fin sont obligatoires"
            );
        }

        if (!dto.dateFin().isAfter(dto.dateDebut())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La date de fin doit être postérieure à la date de début"
            );
        }
    }



    private ResponseStatusException reservationNotFound(Long id) {
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Réservation introuvable avec l'id : " + id);
    }
}