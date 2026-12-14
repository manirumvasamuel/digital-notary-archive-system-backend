package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface ApplicantRepository extends JpaRepository<Applicant, UUID> {
    List<Applicant> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    @Query("SELECT DISTINCT d.applicant FROM Dossier d WHERE d.notary.id = :notaryId")
    List<Applicant> findApplicantsByNotaryId(@Param("notaryId") UUID notaryId);
}