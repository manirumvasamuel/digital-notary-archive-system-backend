package com.example.controller;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import com.example.service.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/applicants")
@CrossOrigin(origins = "http://localhost:5173")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @Autowired
    private NotaryRepository notaryRepository;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Applicant applicant) {
        String message = applicantService.saveApplicant(applicant);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Applicant>> getAll() {
        List<Applicant> applicants = applicantService.getAllApplicants();
        return ResponseEntity.ok(applicants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Applicant> applicant = applicantService.getApplicantById(id);
        if (applicant.isPresent()) {
            return ResponseEntity.ok(applicant.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Applicant with ID " + id + " was not found.");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Applicant applicant) {
        String result = applicantService.updateApplicant(id, applicant);
        if ("The dossier with that id does not exist".equalsIgnoreCase(result)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Applicant with ID " + id + " was not found.");
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String result = applicantService.deleteApplicant(id);
        if ("The dossier with that id does not exist".equalsIgnoreCase(result)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Applicant with ID " + id + " was not found.");
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/by-last-name")
    public ResponseEntity<List<Applicant>> getByLastName(@RequestParam String lastName) {
        List<Applicant> applicants = applicantService.getApplicantsByLastName(lastName);
        return ResponseEntity.ok(applicants);
    }

    @GetMapping("/of-notary/{notaryId}")
    public ResponseEntity<?> getApplicantsOfNotary(@PathVariable UUID notaryId) {
        if (!notaryRepository.existsById(notaryId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Notary with ID " + notaryId + " was not found.");
        }
        List<Applicant> applicants = applicantService.getApplicantsByNotaryId(notaryId);
        return ResponseEntity.ok(applicants);
    }
}