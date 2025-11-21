package com.ecobin.service;

import com.ecobin.entity.EWasteRequest;
import com.ecobin.entity.User;
import com.ecobin.repository.EWasteRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EWasteService {

    @Autowired
    private EWasteRequestRepository ewasteRequestRepository;

    public EWasteRequest createRequest(EWasteRequest request, User user) {
        request.setUser(user);
        return ewasteRequestRepository.save(request);
    }

    public List<EWasteRequest> getUserRequests(User user) {
        return ewasteRequestRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public List<EWasteRequest> getUserRequestsByUserId(Long userId) {
        return ewasteRequestRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Optional<EWasteRequest> getRequestById(Long id) {
        return ewasteRequestRepository.findById(id);
    }

    public Optional<EWasteRequest> getRequestByNumber(String requestNumber) {
        return ewasteRequestRepository.findByRequestNumber(requestNumber);
    }

    public EWasteRequest updateRequest(Long id, EWasteRequest requestDetails) {
        Optional<EWasteRequest> optionalRequest = ewasteRequestRepository.findById(id);
        if (optionalRequest.isPresent()) {
            EWasteRequest request = optionalRequest.get();
            request.setItemName(requestDetails.getItemName());
            request.setCategory(requestDetails.getCategory());
            request.setQuantity(requestDetails.getQuantity());
            request.setDescription(requestDetails.getDescription());
            request.setStatus(requestDetails.getStatus());
            return ewasteRequestRepository.save(request);
        }
        return null;
    }

    public void deleteRequest(Long id) {
        ewasteRequestRepository.deleteById(id);
    }

    public List<EWasteRequest> getAllRequests() {
        return ewasteRequestRepository.findAll();
    }

    public List<EWasteRequest> getRequestsByStatus(String status) {
        return ewasteRequestRepository.findByStatus(status);
    }
}