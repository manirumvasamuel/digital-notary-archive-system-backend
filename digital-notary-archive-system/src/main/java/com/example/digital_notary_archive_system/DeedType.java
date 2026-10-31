package com.example.digital_notary_archive_system;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "deed_type")
public class DeedType {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @JsonIgnore
    @ManyToMany(mappedBy = "deedTypes")
    private List<Notary> notaries;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Notary> getNotaries() {
        return notaries;
    }

    public void setNotaries(List<Notary> notaries) {
        this.notaries = notaries;
    }
}