package com.example.announcement.controller;

import com.example.announcement.dto.AnnRequestDTO;
import com.example.announcement.dto.AnnResponseDTO;
import com.example.announcement.service.AnnService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/announcements")
public class AnnController {

    private final AnnService annService;

    public AnnController(AnnService annService) {
        this.annService = annService;
    }

    @PostMapping
    public ResponseEntity<AnnResponseDTO> create(@Valid @RequestBody AnnRequestDTO request) {
        AnnResponseDTO created = annService.createAnnouncement(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<AnnResponseDTO>> getAll() {
        return ResponseEntity.ok(annService.getAllAnnouncements());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        String message = annService.deleteAnnouncement(id);
        return ResponseEntity.ok(message);
    }
}
