package com.polytech.polytech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "boite")
public class boite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    @Column(name = "description")
    private String description;

    public boite() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
