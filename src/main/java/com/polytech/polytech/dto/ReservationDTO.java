package com.polytech.polytech.dto;

import java.time.LocalDateTime;

public record ReservationDTO(
        Long id,
        Long utilisateurId,
        Long boiteId,
        Integer reservationVal,
        LocalDateTime dateDebut,
        LocalDateTime dateFin
) {}
