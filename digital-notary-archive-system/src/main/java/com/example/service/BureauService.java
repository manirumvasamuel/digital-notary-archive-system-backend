package com.example.service;
import com.example.digital_notary_archive_system.*;
import com.example.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BureauService {

    @Autowired
    private BureauRepository bureauRepository;

    public String saveBureau(Bureau bureau) {
        bureauRepository.save(bureau);
        return "Bureau saved successfully";
    }

    public List<Bureau> getAllBureaus() {
        return bureauRepository.findAll();
    }

    public Optional<Bureau> getBureauById(UUID id) {
        return bureauRepository.findById(id);
    }

    public String updateBureau(UUID id, Bureau updatedBureau) {
        Optional<Bureau> existing = bureauRepository.findById(id);
        if (existing.isPresent()) {
            Bureau bureau = existing.get();
            bureau.setBureauNumber(updatedBureau.getBureauNumber());
            bureau.setName(updatedBureau.getName());
            bureauRepository.save(bureau);
            return "Bureau updated successfully";
        }
        return "The dossier with that id does not exist";
    }

    public String deleteBureau(UUID id) {
        if (bureauRepository.existsById(id)) {
            bureauRepository.deleteById(id);
            return "Bureau deleted successfully";
        }
        return "The dossier with that id does not exist";
    }

    public List<Bureau> getFreeBureaus() {
        return bureauRepository.findFreeBureaus();
    }
}