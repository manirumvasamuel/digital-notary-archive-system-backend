package com.example.digital_notary_archive_system;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "notary")
public class Notary {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String firstName;
    private String lastName;
    private String licenseNumber;

    @ManyToOne
    @JoinColumn(name = "bureau_id")
    private Bureau bureau;

    @ManyToMany
    @JoinTable(
        name = "notary_deed_type",
        joinColumns = @JoinColumn(name = "notary_id"),
        inverseJoinColumns = @JoinColumn(name = "deed_type_id")
    )
    private List<DeedType> deedTypes;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public Bureau getBureau() {
        return bureau;
    }

    public void setBureau(Bureau bureau) {
        this.bureau = bureau;
    }

    public List<DeedType> getDeedTypes() {
        return deedTypes;
    }

    public void setDeedTypes(List<DeedType> deedTypes) {
        this.deedTypes = deedTypes;
    }
}