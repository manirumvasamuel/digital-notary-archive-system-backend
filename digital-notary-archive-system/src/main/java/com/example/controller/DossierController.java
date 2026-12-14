package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.digital_notary_archive_system.Dossier;
import com.example.digital_notary_archive_system.DossierStatus;
import com.example.service.DossierService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/dossiers")
@CrossOrigin(origins = "http://localhost:5173")
public class DossierController {

    @Autowired
    private DossierService dossierService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Dossier dossier) {
        String msg = dossierService.saveDossier(dossier);
        if (msg.equals("Dossier date cannot be in the past")) {
            return new ResponseEntity<>(msg, HttpStatus.BAD_REQUEST);
        }
        if (msg.equals("Notary already has a dossier opened on that date")) {
            return new ResponseEntity<>(msg, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Dossier>> getAll() {
        List<Dossier> list = dossierService.getAllDossiers();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Dossier> dossier = dossierService.getDossierById(id);
        if (dossier.isPresent()) {
            return new ResponseEntity<>(dossier.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("The dossier with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Dossier dossier) {
        String msg = dossierService.updateDossier(id, dossier);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable UUID id, @RequestParam DossierStatus status) {
        String msg = dossierService.updateDossierStatus(id, status);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        if (msg.startsWith("Cannot change status")) {
            return new ResponseEntity<>(msg, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = dossierService.deleteDossier(id);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        if (msg.equals("That dossier has archived documents, delete them first")) {
            return new ResponseEntity<>(msg, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<Dossier>> getByStatus(@RequestParam DossierStatus status) {
        List<Dossier> list = dossierService.getDossiersByStatus(status);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/between")
    public ResponseEntity<List<Dossier>> getBetweenDates(@RequestParam LocalDate start, @RequestParam LocalDate end) {
        List<Dossier> list = dossierService.getDossiersBetweenDates(start, end);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/by-notary/{notaryId}")
    public ResponseEntity<List<Dossier>> getByNotaryId(@PathVariable UUID notaryId) {
        List<Dossier> list = dossierService.getDossiersByNotaryId(notaryId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/by-bureau/{bureauId}")
    public ResponseEntity<List<Dossier>> getByBureauId(@PathVariable UUID bureauId) {
        List<Dossier> list = dossierService.getDossiersByBureauId(bureauId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/by-applicant-national-id/{nationalId}")
    public ResponseEntity<List<Dossier>> getByApplicantNationalId(@PathVariable String nationalId) {
        List<Dossier> list = dossierService.getDossiersByApplicantNationalId(nationalId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/by-deed-type/{deedTypeId}")
    public ResponseEntity<List<Dossier>> getByDeedTypeId(@PathVariable UUID deedTypeId) {
        List<Dossier> list = dossierService.getDossiersByDeedTypeId(deedTypeId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}