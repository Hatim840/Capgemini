package com.polytech.polytech.repository;

import com.polytech.polytech.entity.utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends JpaRepository<utilisateur, Long> {
}