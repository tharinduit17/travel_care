package com.example.sira.repository;

import com.example.sira.entity.Agent;
import com.example.sira.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Integer> {


    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Agent a WHERE LOWER(a.agentName) = LOWER(:agentName) or LOWER(a.agentCode) = LOWER(:agentCode)")
    boolean existsByAgentIgnoreCase(@Param("agentCode") String agentCode,@Param("agentName") String agentName);

    @Query("SELECT u FROM Agent u WHERE u.status = :status")
    Page<Agent> findByActiveStatus(@Param("status") Status status, Pageable pageable);

//    @Query("SELECT u FROM Agent u WHERE u.status = :status")
//    List<Agent> findByActiveStatus(@Param("status") Status status);
//    Page<Agent> findAllProjectedBy(Pageable pageable);
}

