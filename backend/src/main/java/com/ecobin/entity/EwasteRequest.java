package com.ecobin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ewaste_requests")
public class EwasteRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "request_number", unique = true, nullable = false)
    private String requestNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column
    private String customCategory;

    @Column
    private String brand;

    @Column
    private String model;

    @Column(name = "year_manufactured")
    private Integer yearManufactured;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Condition condition;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkingStatus workingStatus;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "estimated_weight_kg")
    private Double estimatedWeightKg;

    @Column(nullable = false)
    private Integer quantity = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "pickup_preference", nullable = false)
    private PickupPreference pickupPreference;

    @Column(name = "pickup_address", columnDefinition = "TEXT")
    private String pickupAddress;

    @Column(name = "pickup_city")
    private String pickupCity;

    @Column(name = "pickup_state")
    private String pickupState;

    @Column(name = "pickup_postal_code")
    private String pickupPostalCode;

    @Column(name = "pickup_date_requested")
    private LocalDateTime pickupDateRequested;

    @Column(name = "pickup_time_preference")
    private String pickupTimePreference;

    @Column(name = "contact_phone")
    private String contactPhone;

    @Column(name = "special_instructions", columnDefinition = "TEXT")
    private String specialInstructions;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.SUBMITTED;

    @Column(name = "admin_notes", columnDefinition = "TEXT")
    private String adminNotes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "completed_date")
    private LocalDateTime completedDate;

    public enum Category {
        SMARTPHONE, LAPTOP, DESKTOP, TV, MONITOR, PRINTER,
        TABLET, CAMERA, GAMING_CONSOLE, APPLIANCE, BATTERY,
        CABLE_CHARGER, OTHER
    }

    public enum Condition {
        EXCELLENT, GOOD, FAIR, POOR, BROKEN
    }

    public enum WorkingStatus {
        FULLY_WORKING, PARTIALLY_WORKING, NOT_WORKING
    }

    public enum PickupPreference {
        HOME_PICKUP, DROP_OFF
    }

    public enum Status {
        SUBMITTED, UNDER_REVIEW, APPROVED, SCHEDULED, PICKED_UP,
        PROCESSING, COMPLETED, CANCELLED, REJECTED
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getRequestNumber() { return requestNumber; }
    public void setRequestNumber(String requestNumber) { this.requestNumber = requestNumber; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public String getCustomCategory() { return customCategory; }
    public void setCustomCategory(String customCategory) { this.customCategory = customCategory; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getYearManufactured() { return yearManufactured; }
    public void setYearManufactured(Integer yearManufactured) { this.yearManufactured = yearManufactured; }

    public Condition getCondition() { return condition; }
    public void setCondition(Condition condition) { this.condition = condition; }

    public WorkingStatus getWorkingStatus() { return workingStatus; }
    public void setWorkingStatus(WorkingStatus workingStatus) { this.workingStatus = workingStatus; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getEstimatedWeightKg() { return estimatedWeightKg; }
    public void setEstimatedWeightKg(Double estimatedWeightKg) { this.estimatedWeightKg = estimatedWeightKg; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public PickupPreference getPickupPreference() { return pickupPreference; }
    public void setPickupPreference(PickupPreference pickupPreference) { this.pickupPreference = pickupPreference; }

    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }

    public String getPickupCity() { return pickupCity; }
    public void setPickupCity(String pickupCity) { this.pickupCity = pickupCity; }

    public String getPickupState() { return pickupState; }
    public void setPickupState(String pickupState) { this.pickupState = pickupState; }

    public String getPickupPostalCode() { return pickupPostalCode; }
    public void setPickupPostalCode(String pickupPostalCode) { this.pickupPostalCode = pickupPostalCode; }

    public LocalDateTime getPickupDateRequested() { return pickupDateRequested; }
    public void setPickupDateRequested(LocalDateTime pickupDateRequested) { this.pickupDateRequested = pickupDateRequested; }

    public String getPickupTimePreference() { return pickupTimePreference; }
    public void setPickupTimePreference(String pickupTimePreference) { this.pickupTimePreference = pickupTimePreference; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getAdminNotes() { return adminNotes; }
    public void setAdminNotes(String adminNotes) { this.adminNotes = adminNotes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocalDateTime getCompletedDate() { return completedDate; }
    public void setCompletedDate(LocalDateTime completedDate) { this.completedDate = completedDate; }
}