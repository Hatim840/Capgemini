package com.polytech.polytech.repository;

import com.polytech.polytech.entity.coordonnees;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoordonneesRepository extends JpaRepository<coordonnees, Long> {
    List<coordonnees> findByBoiteId(Long boiteId);
}