package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.digital_notary_archive_system.Notary;
import com.example.service.NotaryService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/notaries")
@CrossOrigin(origins = "http://localhost:5173")
public class NotaryController {

    @Autowired
    private NotaryService notaryService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Notary notary) {
        String msg = notaryService.saveNotary(notary);
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Notary>> getAll() {
        List<Notary> list = notaryService.getAllNotaries();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Notary> notary = notaryService.getNotaryById(id);
        if (notary.isPresent()) {
            return new ResponseEntity<>(notary.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("The dossier with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Notary notary) {
        String msg = notaryService.updateNotary(id, notary);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = notaryService.deleteNotary(id);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/by-deed-type")
    public ResponseEntity<List<Notary>> getByDeedTypeName(@RequestParam String name) {
        List<Notary> list = notaryService.getNotariesByDeedTypeName(name);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PutMapping("/{notaryId}/deed-types/{deedTypeId}")
    public ResponseEntity<String> addDeedTypeToNotary(@PathVariable UUID notaryId, @PathVariable UUID deedTypeId) {
        String msg = notaryService.addDeedTypeToNotary(notaryId, deedTypeId);
        if (msg.equals("The notary with that id does not exist") || msg.equals("That deed type does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        if (msg.equals("The notary already has that deed type")) {
            return new ResponseEntity<>(msg, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PatchMapping("/{notaryId}/bureau")
    public ResponseEntity<String> moveNotaryToBureau(@PathVariable UUID notaryId, @RequestParam int bureauNumber) {
        String msg = notaryService.moveNotaryToBureau(notaryId, bureauNumber);
        if (msg.equals("The notary with that id does not exist") || msg.equals("The bureau with that bureauNumber does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        if (msg.equals("That bureau is taken by another notary")) {
            return new ResponseEntity<>(msg, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}