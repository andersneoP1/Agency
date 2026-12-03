package com.nativetravel.repository;

import com.nativetravel.entity.PromoCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Репозиторий управления промокодами.
 */
@Repository
public interface PromoCodeRepository extends JpaRepository<PromoCode, Long> {
    @org.springframework.data.jpa.repository.Query("SELECT p FROM PromoCode p WHERE p.active = true AND p.currentUses < p.maxUses AND (p.validUntil IS NULL OR p.validUntil > CURRENT_TIMESTAMP) AND EXISTS (SELECT r.id FROM Referral r WHERE r.referrer.email = :email AND r.rewardCode = p.code)")
    java.util.List<PromoCode> findAvailableReferralCodes(@org.springframework.data.repository.query.Param("email") String email);

    /**
     * Поиск промокода по его кодовому слову (без учета регистра).
     */
    Optional<PromoCode> findByCodeIgnoreCase(String code);

    /**
     * Поиск активного промокода.
     */
    Optional<PromoCode> findByCodeIgnoreCaseAndActiveTrue(String code);
}

