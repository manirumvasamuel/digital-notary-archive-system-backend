package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.digital_notary_archive_system.ArchivedDocument;
import com.example.service.ArchivedDocumentService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/archived-documents")
@CrossOrigin(origins = "http://localhost:5173")
public class ArchivedDocumentController {

    @Autowired
    private ArchivedDocumentService archivedDocumentService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestParam UUID dossierId, @RequestBody ArchivedDocument document) {
        String msg = archivedDocumentService.saveArchivedDocument(dossierId, document);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        if (msg.equals("Archived documents are only for NOTARIZED dossiers")) {
            return new ResponseEntity<>(msg, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/applicant/{nationalId}")
    public ResponseEntity<List<ArchivedDocument>> getByApplicantNationalId(@PathVariable String nationalId) {
        List<ArchivedDocument> list = archivedDocumentService.getDocumentsByApplicantNationalId(nationalId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = archivedDocumentService.deleteArchivedDocument(id);
        if (msg.equals("The archived document with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}