package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NotaryRepository extends JpaRepository<Notary, UUID> {
    @Query("SELECT DISTINCT n FROM Notary n JOIN n.deedTypes dt WHERE LOWER(dt.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Notary> findNotariesByDeedTypeName(@Param("name") String name);

    Optional<Notary> findByBureau(Bureau bureau);
}