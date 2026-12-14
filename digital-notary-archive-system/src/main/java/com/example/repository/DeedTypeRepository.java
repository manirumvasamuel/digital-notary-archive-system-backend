package com.example.repository;


import com.example.digital_notary_archive_system.*;
import com.example.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.UUID;

public interface DeedTypeRepository extends JpaRepository<DeedType, UUID> {
    @Query("SELECT dt FROM DeedType dt WHERE dt.notaries IS EMPTY")
    List<DeedType> findUnusedDeedTypes();
}