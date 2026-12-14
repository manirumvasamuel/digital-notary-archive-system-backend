package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BureauRepository extends JpaRepository<Bureau, UUID> {
    @Query("SELECT b FROM Bureau b WHERE NOT EXISTS (SELECT n FROM Notary n WHERE n.bureau = b) ORDER BY b.bureauNumber ASC")
    List<Bureau> findFreeBureaus();

    Optional<Bureau> findByBureauNumber(int bureauNumber);
}