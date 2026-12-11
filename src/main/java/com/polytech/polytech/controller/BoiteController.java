package com.polytech.polytech.controller;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.Service.BoiteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/boites")
public class BoiteController {

    private final BoiteService boiteService;

    public BoiteController(BoiteService boiteService) {
        this.boiteService = boiteService;
    }

    @GetMapping
    public ResponseEntity<List<BoiteDTO>> getAllBoites() {
        return ResponseEntity.ok(boiteService.getAllBoites());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoiteDTO> getBoiteById(@PathVariable Long id) {
        return ResponseEntity.ok(boiteService.getBoiteById(id));
    }

    @PostMapping
    public ResponseEntity<BoiteDTO> createBoite(@RequestBody BoiteDTO dto) {
        BoiteDTO created = boiteService.createBoite(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoiteDTO> updateBoite(@PathVariable Long id, @RequestBody BoiteDTO dto) {
        return ResponseEntity.ok(boiteService.updateBoite(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoite(@PathVariable Long id) {
        boiteService.deleteBoite(id);
        return ResponseEntity.noContent().build();
    }
}