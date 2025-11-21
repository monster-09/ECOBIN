package com.ecobin.repository;

import com.ecobin.entity.EWasteRequest;
import com.ecobin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EWasteRequestRepository extends JpaRepository<EWasteRequest, Long> {

    List<EWasteRequest> findByUser(User user);

    List<EWasteRequest> findByUserId(Long userId);

    Optional<EWasteRequest> findByRequestNumber(String requestNumber);

    List<EWasteRequest> findByStatus(String status);

    List<EWasteRequest> findByUserOrderByCreatedAtDesc(User user);

    List<EWasteRequest> findByUserIdOrderByCreatedAtDesc(Long userId);
}