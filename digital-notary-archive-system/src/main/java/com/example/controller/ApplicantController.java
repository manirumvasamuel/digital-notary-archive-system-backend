package com.example.digital_notary_archive_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @Autowired
    private NotaryRepository notaryRepository; // Kugenzura niba Notary abaho muri C4

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Applicant applicant) {
        String msg = applicantService.saveApplicant(applicant);
        return new ResponseEntity<>(msg, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Applicant>> getAll() {
        List<Applicant> list = applicantService.getAllApplicants();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Applicant> applicant = applicantService.getApplicantById(id);
        if (applicant.isPresent()) {
            return new ResponseEntity<>(applicant.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("The dossier with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Applicant applicant) {
        String msg = applicantService.updateApplicant(id, applicant);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String msg = applicantService.deleteApplicant(id);
        if (msg.equals("The dossier with that id does not exist")) {
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/by-last-name")
    public ResponseEntity<List<Applicant>> getByLastName(@RequestParam String lastName) {
        List<Applicant> list = applicantService.getApplicantsByLastName(lastName);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/of-notary/{notaryId}")
    public ResponseEntity<?> getApplicantsOfNotary(@PathVariable UUID notaryId) {
        if (!notaryRepository.existsById(notaryId)) {
            return new ResponseEntity<>("The notary with that id does not exist", HttpStatus.NOT_FOUND);
        }
        List<Applicant> list = applicantService.getApplicantsByNotaryId(notaryId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}