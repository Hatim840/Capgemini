package com.polytech.polytech.repository;

import com.polytech.polytech.entity.reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<reservation, Long> {
}