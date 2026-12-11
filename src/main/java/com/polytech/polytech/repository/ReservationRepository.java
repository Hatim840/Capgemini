package com.polytech.polytech.repository;

import com.polytech.polytech.entity.reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<reservation, Long> {
    List<reservation> findByUtilisateurId(Long utilisateurId);
    List<reservation> findByBoiteId(Long boiteId);
}