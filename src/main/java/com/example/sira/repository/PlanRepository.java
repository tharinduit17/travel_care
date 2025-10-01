package com.example.sira.repository;

import com.example.sira.entity.Agent;
import com.example.sira.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer> {

}

