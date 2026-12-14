package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NotaryService {

    @Autowired
    private NotaryRepository notaryRepository;

    @Autowired
    private DeedTypeRepository deedTypeRepository;

    @Autowired
    private BureauRepository bureauRepository;

    public String saveNotary(Notary notary) {
        notaryRepository.save(notary);
        return "Notary saved successfully";
    }

    public List<Notary> getAllNotaries() {
        return notaryRepository.findAll();
    }

    public Optional<Notary> getNotaryById(UUID id) {
        return notaryRepository.findById(id);
    }

    public String updateNotary(UUID id, Notary updatedNotary) {
        Optional<Notary> existing = notaryRepository.findById(id);
        if (existing.isPresent()) {
            Notary notary = existing.get();
            notary.setFirstName(updatedNotary.getFirstName());
            notary.setLastName(updatedNotary.getLastName());
            notary.setLicenseNumber(updatedNotary.getLicenseNumber());
            notary.setBureau(updatedNotary.getBureau());
            notary.setDeedTypes(updatedNotary.getDeedTypes());
            notaryRepository.save(notary);
            return "Notary updated successfully";
        }
        return "The dossier with that id does not exist";
    }

    public String deleteNotary(UUID id) {
        if (notaryRepository.existsById(id)) {
            notaryRepository.deleteById(id);
            return "Notary deleted successfully";
        }
        return "The dossier with that id does not exist";
    }

    public List<Notary> getNotariesByDeedTypeName(String name) {
        return notaryRepository.findNotariesByDeedTypeName(name);
    }

    public String addDeedTypeToNotary(UUID notaryId, UUID deedTypeId) {
        Optional<Notary> notaryOpt = notaryRepository.findById(notaryId);
        if (!notaryOpt.isPresent()) {
            return "The notary with that id does not exist";
        }
        Optional<DeedType> deedTypeOpt = deedTypeRepository.findById(deedTypeId);
        if (!deedTypeOpt.isPresent()) {
            return "That deed type does not exist";
        }
        Notary notary = notaryOpt.get();
        DeedType deedType = deedTypeOpt.get();

        if (notary.getDeedTypes() == null) {
            notary.setDeedTypes(new java.util.ArrayList<>());
        }
        if (notary.getDeedTypes().contains(deedType)) {
            return "The notary already has that deed type";
        }
        notary.getDeedTypes().add(deedType);
        notaryRepository.save(notary);
        return "Deed type added to the notary";
    }

    public String moveNotaryToBureau(UUID notaryId, int bureauNumber) {
        Optional<Notary> notaryOpt = notaryRepository.findById(notaryId);
        if (!notaryOpt.isPresent()) {
            return "The notary with that id does not exist";
        }
        Optional<Bureau> bureauOpt = bureauRepository.findByBureauNumber(bureauNumber);
        if (!bureauOpt.isPresent()) {
            return "The bureau with that bureauNumber does not exist";
        }
        Bureau newBureau = bureauOpt.get();

        Optional<Notary> currentOwner = notaryRepository.findByBureau(newBureau);
        if (currentOwner.isPresent() && !currentOwner.get().getId().equals(notaryId)) {
            return "That bureau is taken by another notary";
        }

        Notary notary = notaryOpt.get();
        notary.setBureau(newBureau);
        notaryRepository.save(notary);
        return "Bureau changed successfully";
    }
}