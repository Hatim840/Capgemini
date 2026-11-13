package com.polytech.polytech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coordonnees")
public class coordonnees {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitude", nullable = false)
    private String latitude;

    @Column(name = "longitude", nullable = false)
    private String longitude;

    @ManyToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private boite boite;

    public coordonnees() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }

    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }

    public boite getBoite() { return boite; }
    public void setBoite(boite boite) { this.boite = boite; }
}