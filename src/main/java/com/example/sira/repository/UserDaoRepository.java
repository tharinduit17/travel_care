package com.example.sira.repository;

import com.example.sira.entity.DAOUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDaoRepository extends JpaRepository<DAOUser, Integer> {
    @Query(value = "SELECT * from user where (username = :userName)", nativeQuery = true)
    DAOUser findByUserName(String userName);
}

