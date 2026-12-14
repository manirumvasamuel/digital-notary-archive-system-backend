package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface DossierRepository extends JpaRepository<Dossier, UUID> {
    List<Dossier> findByStatusOrderByOpenedDateAsc(DossierStatus status);
    List<Dossier> findByOpenedDateBetweenOrderByOpenedDateAsc(LocalDate start, LocalDate end);

    @Query("SELECT d FROM Dossier d JOIN d.notary n WHERE n.id = :notaryId")
    List<Dossier> findDossiersByNotaryId(@Param("notaryId") UUID notaryId);

    @Query("SELECT d FROM Dossier d JOIN d.notary n JOIN n.bureau b WHERE b.id = :bureauId")
    List<Dossier> findDossiersByBureauId(@Param("bureauId") UUID bureauId);

    @Query("SELECT d FROM Dossier d JOIN d.applicant a WHERE a.nationalId = :nationalId")
    List<Dossier> findDossiersByApplicantNationalId(@Param("nationalId") String nationalId);

    @Query("SELECT d FROM Dossier d JOIN d.notary n JOIN n.deedTypes dt WHERE dt.id = :deedTypeId")
    List<Dossier> findDossiersByDeedTypeId(@Param("deedTypeId") UUID deedTypeId);

    boolean existsByNotaryAndOpenedDateAndStatusNot(Notary notary, LocalDate openedDate, DossierStatus status);

    @Query("SELECT d.status, COUNT(d) FROM Dossier d GROUP BY d.status")
    List<Object[]> getDossierStatsByStatus();

    @Modifying
    @Transactional
    @Query("UPDATE Dossier d SET d.status = 'REJECTED' WHERE d.notary.id = :notaryId AND d.openedDate = :date AND d.status <> 'NOTARIZED'")
    int cancelDayForNotary(@Param("notaryId") UUID notaryId, @Param("date") LocalDate date);

    Page<Dossier> findAll(Pageable pageable);
}