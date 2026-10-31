package com.example.digital_notary_archive_system;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "bureau")
public class Bureau {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private int bureauNumber;
    private String name;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getBureauNumber() {
        return bureauNumber;
    }

    public void setBureauNumber(int bureauNumber) {
        this.bureauNumber = bureauNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}