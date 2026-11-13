package com.polytech.polytech.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
public class reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private utilisateur utilisateur;

    @ManyToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private boite boite;

    @Column(name = "reservation", nullable = false)
    private Integer reservationVal;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;

    public reservation() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public boite getBoite() { return boite; }
    public void setBoite(boite boite) { this.boite = boite; }

    public Integer getReservation() { return reservationVal; }
    public void setReservation(Integer reservationVal) { this.reservationVal = reservationVal; }

    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }

    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
}