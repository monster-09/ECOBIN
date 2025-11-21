package com.ecobin.controller;

import com.ecobin.entity.EWasteRequest;
import com.ecobin.entity.User;
import com.ecobin.service.AuthService;
import com.ecobin.service.EWasteService;
import com.ecobin.config.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ewaste")
@CrossOrigin(origins = "http://localhost:5173")
public class EWasteController {

    @Autowired
    private EWasteService ewasteService;

    @Autowired
    private JwtUtil jwtUtil;

    private User getCurrentUser(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            String email = jwtUtil.extractUsername(token);
            return authService.getUserByEmail(email);
        }
        return null;
    }

    @Autowired
    private AuthService authService;

    @PostMapping("/request")
    public ResponseEntity<EWasteRequest> createRequest(@RequestBody EWasteRequest request, HttpServletRequest httpRequest) {
        try {
            User currentUser = getCurrentUser(httpRequest);
            if (currentUser == null) {
                return ResponseEntity.status(401).build();
            }
            EWasteRequest createdRequest = ewasteService.createRequest(request, currentUser);
            return ResponseEntity.ok(createdRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/my-requests")
    public ResponseEntity<List<EWasteRequest>> getMyRequests(HttpServletRequest request) {
        try {
            User currentUser = getCurrentUser(request);
            if (currentUser == null) {
                return ResponseEntity.status(401).build();
            }
            List<EWasteRequest> requests = ewasteService.getUserRequests(currentUser);
            return ResponseEntity.ok(requests);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/request/{id}")
    public ResponseEntity<EWasteRequest> getRequest(@PathVariable Long id, HttpServletRequest httpRequest) {
        try {
            User currentUser = getCurrentUser(httpRequest);
            if (currentUser == null) {
                return ResponseEntity.status(401).build();
            }
            Optional<EWasteRequest> request = ewasteService.getRequestById(id);
            if (request.isPresent() && request.get().getUser().getId().equals(currentUser.getId())) {
                return ResponseEntity.ok(request.get());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<EWasteRequest>> getAllRequests() {
        try {
            List<EWasteRequest> requests = ewasteService.getAllRequests();
            return ResponseEntity.ok(requests);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}