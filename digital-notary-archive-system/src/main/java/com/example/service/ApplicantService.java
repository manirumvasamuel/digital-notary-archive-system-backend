package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantRepository applicantRepository;

    public String saveApplicant(Applicant applicant) {
        applicantRepository.save(applicant);
        return "Applicant saved successfully";
    }

    public List<Applicant> getAllApplicants() {
        return applicantRepository.findAll();
    }

    public Optional<Applicant> getApplicantById(UUID id) {
        return applicantRepository.findById(id);
    }

    public String updateApplicant(UUID id, Applicant updatedApplicant) {
        Optional<Applicant> existing = applicantRepository.findById(id);
        if (existing.isPresent()) {
            Applicant app = existing.get();
            app.setFirstName(updatedApplicant.getFirstName());
            app.setLastName(updatedApplicant.getLastName());
            app.setNationalId(updatedApplicant.getNationalId());
            app.setPhone(updatedApplicant.getPhone());
            app.setAddress(updatedApplicant.getAddress());
            applicantRepository.save(app);
            return "Applicant updated successfully";
        }
        return "The dossier with that id does not exist";
    }

    public String deleteApplicant(UUID id) {
        if (applicantRepository.existsById(id)) {
            applicantRepository.deleteById(id);
            return "Applicant deleted successfully";
        }
        return "The dossier with that id does not exist";
    }

    public List<Applicant> getApplicantsByLastName(String lastName) {
        return applicantRepository.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    public List<Applicant> getApplicantsByNotaryId(UUID notaryId) {
        return applicantRepository.findApplicantsByNotaryId(notaryId);
    }
}