package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DeedTypeService {

    @Autowired
    private DeedTypeRepository deedTypeRepository;

    public String saveDeedType(DeedType deedType) {
        deedTypeRepository.save(deedType);
        return "Deed type saved successfully";
    }

    public List<DeedType> getAllDeedTypes() {
        return deedTypeRepository.findAll();
    }

    public Optional<DeedType> getDeedTypeById(UUID id) {
        return deedTypeRepository.findById(id);
    }

    public String updateDeedType(UUID id, DeedType updatedDeedType) {
        Optional<DeedType> existing = deedTypeRepository.findById(id);
        if (existing.isPresent()) {
            DeedType deedType = existing.get();
            deedType.setName(updatedDeedType.getName());
            deedTypeRepository.save(deedType);
            return "Deed type updated successfully";
        }
        return "The dossier with that id does not exist";
    }

    public String deleteDeedType(UUID id) {
        if (deedTypeRepository.existsById(id)) {
            deedTypeRepository.deleteById(id);
            return "Deed type deleted successfully";
        }
        return "The dossier with that id does not exist";
    }

    public List<DeedType> getUnusedDeedTypes() {
        return deedTypeRepository.findUnusedDeedTypes();
    }
}