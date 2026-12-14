package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.digital_notary_archive_system.DeedType;
import com.example.service.DeedTypeService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/deed-types")
@CrossOrigin(origins = "http://localhost:5173")
public class DeedTypeController {

    @Autowired
    private DeedTypeService deedTypeService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody DeedType deedType) {
        String msg = deedTypeService.saveDeedType(deedType);
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DeedType>> getAll() {
        List<DeedType> list = deedTypeService.getAllDeedTypes();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<DeedType> deedType = deedTypeService.getDeedTypeById(id);
        if (deedType.isPresent()) {
            return new ResponseEntity<>(deedType.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("The dossier with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody DeedType deedType) {
        String msg = deedTypeService.updateDeedType(id, deedType);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = deedTypeService.deleteDeedType(id);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/unused")
    public ResponseEntity<List<DeedType>> getUnusedDeedTypes() {
        List<DeedType> list = deedTypeService.getUnusedDeedTypes();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}