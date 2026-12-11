package com.polytech.polytech.repository;

import com.polytech.polytech.entity.utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<utilisateur, Long> {
    boolean existsByUsername(String username);
    boolean existsByMail(String mail);
    Optional<utilisateur> findByUsername(String username);
    Optional<utilisateur> findByMail(String mail);
}