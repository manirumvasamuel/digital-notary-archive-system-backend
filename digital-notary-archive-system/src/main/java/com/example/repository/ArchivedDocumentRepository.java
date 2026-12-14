package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface ArchivedDocumentRepository extends JpaRepository<ArchivedDocument, UUID> {
    
    @Query("SELECT ad FROM ArchivedDocument ad WHERE ad.dossier.applicant.nationalId = :nationalId ORDER BY ad.archivedDate DESC")
    List<ArchivedDocument> findArchivedDocumentsByApplicantNationalId(@Param("nationalId") String nationalId);

    boolean existsByDossierId(UUID dossierId);
}