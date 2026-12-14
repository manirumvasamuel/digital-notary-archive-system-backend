package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DossierService {

    @Autowired
    private DossierRepository dossierRepository;

    @Autowired
    private ArchivedDocumentRepository archivedDocumentRepository;

    public String saveDossier(Dossier dossier) {
        if (dossier.getOpenedDate() != null && dossier.getOpenedDate().isBefore(LocalDate.now())) {
            return "Dossier date cannot be in the past";
        }
        if (dossier.getNotary() != null && dossier.getOpenedDate() != null) {
            boolean exists = dossierRepository.existsByNotaryAndOpenedDateAndStatusNot(
                dossier.getNotary(), dossier.getOpenedDate(), DossierStatus.REJECTED
            );
            if (exists) {
                return "Notary already has a dossier opened on that date";
            }
        }
        dossier.setStatus(DossierStatus.OPENED);
        dossierRepository.save(dossier);
        return "Dossier saved successfully";
    }

    public List<Dossier> getAllDossiers() {
        return dossierRepository.findAll();
    }

    public Optional<Dossier> getDossierById(UUID id) {
        return dossierRepository.findById(id);
    }

    public String updateDossier(UUID id, Dossier updatedDossier) {
        Optional<Dossier> existing = dossierRepository.findById(id);
        if (existing.isPresent()) {
            Dossier dossier = existing.get();
            dossier.setOpenedDate(updatedDossier.getOpenedDate());
            dossier.setSubject(updatedDossier.getSubject());
            dossier.setApplicant(updatedDossier.getApplicant());
            dossier.setNotary(updatedDossier.getNotary());
            dossierRepository.save(dossier);
            return "Dossier updated successfully";
        }
        return "The dossier with that id does not exist";
    }

    public String updateDossierStatus(UUID id, DossierStatus newStatus) {
        Optional<Dossier> existing = dossierRepository.findById(id);
        if (!existing.isPresent()) {
            return "The dossier with that id does not exist";
        }
        Dossier dossier = existing.get();
        DossierStatus currentStatus = dossier.getStatus();

        boolean valid = false;
        if (currentStatus == DossierStatus.OPENED) {
            if (newStatus == DossierStatus.UNDER_REVIEW || newStatus == DossierStatus.REJECTED) {
                valid = true;
            }
        } else if (currentStatus == DossierStatus.UNDER_REVIEW) {
            if (newStatus == DossierStatus.NOTARIZED || newStatus == DossierStatus.REJECTED) {
                valid = true;
            }
        }

        if (!valid) {
            return "Cannot change status from " + currentStatus + " to " + newStatus;
        }

        dossier.setStatus(newStatus);
        dossierRepository.save(dossier);
        return "Dossier status updated successfully";
    }

    public String deleteDossier(UUID id) {
        if (!dossierRepository.existsById(id)) {
            return "The dossier with that id does not exist";
        }
        boolean hasDocs = archivedDocumentRepository.existsByDossierId(id);
        if (hasDocs) {
            return "That dossier has archived documents, delete them first";
        }
        dossierRepository.deleteById(id);
        return "Dossier deleted successfully";
    }

    public List<Dossier> getDossiersByStatus(DossierStatus status) {
        return dossierRepository.findByStatusOrderByOpenedDateAsc(status);
    }

    public List<Dossier> getDossiersBetweenDates(LocalDate start, LocalDate end) {
        return dossierRepository.findByOpenedDateBetweenOrderByOpenedDateAsc(start, end);
    }

    public List<Dossier> getDossiersByNotaryId(UUID notaryId) {
        return dossierRepository.findDossiersByNotaryId(notaryId);
    }

    public List<Dossier> getDossiersByBureauId(UUID bureauId) {
        return dossierRepository.findDossiersByBureauId(bureauId);
    }

    public List<Dossier> getDossiersByApplicantNationalId(String nationalId) {
        return dossierRepository.findDossiersByApplicantNationalId(nationalId);
    }

    public List<Dossier> getDossiersByDeedTypeId(UUID deedTypeId) {
        return dossierRepository.findDossiersByDeedTypeId(deedTypeId);
    }

    public List<Object[]> getDossierStatsByStatus() {
        return dossierRepository.getDossierStatsByStatus();
    }

    @Transactional
    public String cancelDayForNotary(UUID notaryId, LocalDate date) {
        int count = dossierRepository.cancelDayForNotary(notaryId, date);
        return count + " dossiers cancelled";
    }

    public Page<Dossier> getDossiersPaginated(Pageable pageable) {
        return dossierRepository.findAll(pageable);
    }
}