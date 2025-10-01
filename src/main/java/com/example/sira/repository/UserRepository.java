package com.example.sira.repository;

import com.example.sira.entity.CtcUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<CtcUser, Integer> {
    @Query(value = "SELECT * from user_login where (userName = :userName)", nativeQuery = true)
    CtcUser findByUserName(String userName);
}

