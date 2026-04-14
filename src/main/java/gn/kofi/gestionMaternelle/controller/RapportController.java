package gn.kofi.gestionMaternelle.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import gn.kofi.gestionMaternelle.entities.Rapport;
import gn.kofi.gestionMaternelle.service.RapportService;

@RestController
@RequestMapping("/api/rapports")
public class RapportController {

    private final RapportService service;

    public RapportController(RapportService service) {
        this.service = service;
    }

    @GetMapping
    public List<Rapport> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rapport> getOne(@PathVariable Long id) {
        Rapport rapport = service.findById(id);
        if (rapport != null) return ResponseEntity.ok(rapport);
        else return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Génération des rapports
    @PostMapping("/consultations")
    public ResponseEntity<Rapport> genererConsultations(@RequestParam String debut, @RequestParam String fin) {
        LocalDate start = LocalDate.parse(debut);
        LocalDate end = LocalDate.parse(fin);
        Rapport rapport = service.genererRapportConsultations(start, end);
        return ResponseEntity.status(201).body(rapport);
    }

    @PostMapping("/accouchements")
    public ResponseEntity<Rapport> genererAccouchements() {
        Rapport rapport = service.genererRapportAccouchements();
        return ResponseEntity.status(201).body(rapport);
    }

    @PostMapping("/vaccinations")
    public ResponseEntity<Rapport> genererVaccinations() {
        Rapport rapport = service.genererRapportVaccinations();
        return ResponseEntity.status(201).body(rapport);
    }
}
