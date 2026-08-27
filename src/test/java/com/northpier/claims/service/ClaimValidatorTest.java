package com.northpier.claims.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.northpier.claims.domain.Policy;
import com.northpier.claims.exception.InvalidClaimException;

class ClaimValidatorTest {

    private final ClaimValidator validator = new ClaimValidator();

    private final Policy policy = new Policy("HO-TEST-1", "Test Holder", "FL",
            LocalDate.of(2026, 1, 1), LocalDate.of(2027, 1, 1),
            new BigDecimal("300000"), new BigDecimal("1000"), new BigDecimal("2"));

    private final BigDecimal amount = new BigDecimal("5000");

    @Test
    void acceptsLossInsidePolicyPeriod() {
        assertDoesNotThrow(() -> validator.validate("Test Holder", LocalDate.of(2026, 6, 1), amount, policy));
    }

    @Test
    void rejectsLossBeforeEffectiveDate() {
        assertThrows(InvalidClaimException.class,
                () -> validator.validate("Test Holder", LocalDate.of(2025, 12, 15), amount, policy));
    }

    @Test
    void rejectsLossAfterExpirationDate() {
        assertThrows(InvalidClaimException.class,
                () -> validator.validate("Test Holder", LocalDate.of(2027, 2, 1), amount, policy));
    }

    @Test
    void rejectsZeroLossAmount() {
        assertThrows(InvalidClaimException.class,
                () -> validator.validate("Test Holder", LocalDate.of(2026, 6, 1), BigDecimal.ZERO, policy));
    }

    @Test
    void rejectsBlankClaimantName() {
        assertThrows(InvalidClaimException.class,
                () -> validator.validate("  ", LocalDate.of(2026, 6, 1), amount, policy));
    }
}
