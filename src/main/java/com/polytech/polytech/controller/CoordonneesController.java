package com.polytech.polytech.controller;

import com.polytech.polytech.Service.CoordonneesService;
import com.polytech.polytech.dto.CoordonneesDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coordonnees")
public class CoordonneesController {

    private final CoordonneesService coordonneesService;

    public CoordonneesController(CoordonneesService coordonneesService) {
        this.coordonneesService = coordonneesService;
    }

    @GetMapping
    public ResponseEntity<List<CoordonneesDTO>> getAllCoordonnees() {
        return ResponseEntity.ok(coordonneesService.getAllCoordonnees());
    }

    @GetMapping("/boite/{boiteId}")
    public ResponseEntity<List<CoordonneesDTO>> getCoordonneesByBoiteId(@PathVariable Long boiteId) {
        return ResponseEntity.ok(coordonneesService.getCoordonneesByBoiteId(boiteId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoordonneesDTO> getCoordonneesById(@PathVariable Long id) {
        return ResponseEntity.ok(coordonneesService.getCoordonneesById(id));
    }

    @PostMapping
    public ResponseEntity<CoordonneesDTO> createCoordonnees(@RequestBody CoordonneesDTO dto) {
        CoordonneesDTO created = coordonneesService.createCoordonnees(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoordonneesDTO> updateCoordonnees(@PathVariable Long id, @RequestBody CoordonneesDTO dto) {
        return ResponseEntity.ok(coordonneesService.updateCoordonnees(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCoordonnees(@PathVariable Long id) {
        coordonneesService.deleteCoordonnees(id);
        return ResponseEntity.noContent().build();
    }
}