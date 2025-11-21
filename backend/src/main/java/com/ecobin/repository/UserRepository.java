package com.ecobin.repository;

import com.ecobin.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for User entity.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by email.
     */
    Optional<User> findByEmail(String email);

    /**
     * Find user by OAuth provider and OAuth ID.
     */
    Optional<User> findByAuthProviderAndOauthId(User.AuthProvider authProvider, String oauthId);

    /**
     * Check if user exists by email.
     */
    boolean existsByEmail(String email);

    /**
     * Check if user exists by OAuth provider and OAuth ID.
     */
    boolean existsByAuthProviderAndOauthId(User.AuthProvider authProvider, String oauthId);

    /**
     * Find all users by role.
     */
    List<User> findByRole(User.Role role);

    /**
     * Find all active users by role.
     */
    List<User> findByRoleAndIsActive(User.Role role, boolean isActive);

    /**
     * Find users by email containing keyword (case-insensitive).
     */
    Page<User> findByEmailContainingIgnoreCase(String email, Pageable pageable);

    /**
     * Find users by first name and/or last name containing keyword.
     */
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
           "LOWER(CONCAT(u.firstName, ' ', u.lastName)) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<User> findByNameContaining(@Param("name") String name, Pageable pageable);

    /**
     * Find users with certificate eligibility.
     */
    List<User> findByCertificateEligibleTrue();

    /**
     * Find users with minimum number of submitted requests.
     */
    @Query("SELECT u FROM User u WHERE u.totalRequestsSubmitted >= :minRequests")
    List<User> findUsersWithMinimumRequests(@Param("minRequests") int minRequests);

    /**
     * Count users by role.
     */
    long countByRole(User.Role role);

    /**
     * Count active users.
     */
    long countByIsActiveTrue();

    /**
     * Count users registered after a specific date.
     */
    long countByCreatedAtAfter(LocalDateTime date);

    /**
     * Find users who have not logged in since a specific date.
     */
    @Query("SELECT u FROM User u WHERE u.lastLogin < :date OR u.lastLogin IS NULL")
    List<User> findInactiveUsersSince(@Param("date") LocalDateTime date);

    /**
     * Find recently registered users.
     */
    @Query("SELECT u FROM User u ORDER BY u.createdAt DESC")
    Page<User> findRecentlyRegistered(Pageable pageable);

    /**
     * Search users by multiple criteria.
     */
    @Query("SELECT u FROM User u WHERE " +
           "(:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:firstName IS NULL OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))) AND " +
           "(:lastName IS NULL OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))) AND " +
           "(:role IS NULL OR u.role = :role) AND " +
           "(:isActive IS NULL OR u.isActive = :isActive)")
    Page<User> searchUsers(
            @Param("email") String email,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("role") User.Role role,
            @Param("isActive") Boolean isActive,
            Pageable pageable);

    /**
     * Update user's total requests submitted.
     */
    @Query("UPDATE User u SET u.totalRequestsSubmitted = u.totalRequestsSubmitted + 1 WHERE u.id = :userId")
    void incrementTotalRequests(@Param("userId") Long userId);

    /**
     * Update user certificate eligibility status.
     */
    @Query("UPDATE User u SET u.certificateEligible = :eligible WHERE u.id = :userId")
    void updateCertificateEligibility(@Param("userId") Long userId, @Param("eligible") boolean eligible);

    /**
     * Update user last login timestamp.
     */
    @Query("UPDATE User u SET u.lastLogin = :loginTime WHERE u.id = :userId")
    void updateLastLogin(@Param("userId") Long userId, @Param("loginTime") LocalDateTime loginTime);
}