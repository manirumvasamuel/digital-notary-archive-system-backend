package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;

import com.example.digital_notary_archive_system.ArchivedDocument;
import com.example.digital_notary_archive_system.Dossier;
import com.example.digital_notary_archive_system.DossierStatus;
import com.example.repository.ArchivedDocumentRepository;
import com.example.repository.DossierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ArchivedDocumentService {

    @Autowired
    private ArchivedDocumentRepository archivedDocumentRepository;

    @Autowired
    private DossierRepository dossierRepository;

    public String saveArchivedDocument(UUID dossierId, ArchivedDocument document) {
        Optional<Dossier> dossierOpt = dossierRepository.findById(dossierId);
        if (!dossierOpt.isPresent()) {
            return "The dossier with that id does not exist";
        }
        Dossier dossier = dossierOpt.get();
        if (dossier.getStatus() != DossierStatus.NOTARIZED) {
            return "Archived documents are only for NOTARIZED dossiers";
        }

        document.setDossier(dossier);
        document.setArchivedDate(LocalDate.now());
        archivedDocumentRepository.save(document);
        return "Archived document saved successfully";
    }

    public List<ArchivedDocument> getDocumentsByApplicantNationalId(String nationalId) {
        return archivedDocumentRepository.findArchivedDocumentsByApplicantNationalId(nationalId);
    }

    public String deleteArchivedDocument(UUID id) {
        if (!archivedDocumentRepository.existsById(id)) {
            return "The archived document with that id does not exist";
        }
        archivedDocumentRepository.deleteById(id);
        return "Archived document deleted successfully";
    }
}