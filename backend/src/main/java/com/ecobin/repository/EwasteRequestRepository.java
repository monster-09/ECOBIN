package com.ecobin.repository;

import com.ecobin.entity.EwasteRequest;
import com.ecobin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EwasteRequestRepository extends JpaRepository<EwasteRequest, Long> {

    List<EwasteRequest> findByUser(User user);

    List<EwasteRequest> findByUserOrderByCreatedAtDesc(User user);
}