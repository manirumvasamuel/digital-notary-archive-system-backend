package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.digital_notary_archive_system.Bureau;
import com.example.service.BureauService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/bureaus")
@CrossOrigin(origins = "http://localhost:5173")
public class BureauController {

    @Autowired
    private BureauService bureauService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Bureau bureau) {
        String msg = bureauService.saveBureau(bureau);
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Bureau>> getAll() {
        List<Bureau> list = bureauService.getAllBureaus();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Bureau> bureau = bureauService.getBureauById(id);
        if (bureau.isPresent()) {
            return new ResponseEntity<>(bureau.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("The dossier with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Bureau bureau) {
        String msg = bureauService.updateBureau(id, bureau);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = bureauService.deleteBureau(id);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/free")
    public ResponseEntity<List<Bureau>> getFreeBureaus() {
        List<Bureau> list = bureauService.getFreeBureaus();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}