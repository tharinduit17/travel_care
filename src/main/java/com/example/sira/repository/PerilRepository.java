package com.example.sira.repository;

import com.example.sira.entity.Peril;
import com.example.sira.entity.Zone;
import com.example.sira.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PerilRepository extends JpaRepository<Peril, Integer> {
    boolean existsByPerilName(String name);

    @Query("SELECT u FROM Peril u WHERE u.status = :status")
    Page<Zone> findByActiveStatusAndIsDeleted(@Param("status") Status active, Pageable pageable);
}

