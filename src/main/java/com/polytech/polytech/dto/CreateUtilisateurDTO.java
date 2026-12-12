
package com.polytech.polytech.dto;

public record CreateUtilisateurDTO(
        String nom,
        String prenom,
        String mail,
        String username,
        String password
) {}

