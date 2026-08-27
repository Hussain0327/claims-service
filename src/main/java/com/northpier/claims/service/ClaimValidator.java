package com.northpier.claims.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.northpier.claims.domain.Policy;
import com.northpier.claims.exception.InvalidClaimException;

/** Checks a new claim against the policy before it is accepted. */
@Component
public class ClaimValidator {

    public void validate(String claimantName, LocalDate lossDate, BigDecimal lossAmount, Policy policy) {
        if (claimantName == null || claimantName.isBlank()) {
            throw new InvalidClaimException("Claimant name is required");
        }
        if (lossAmount == null || lossAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidClaimException("Loss amount must be greater than zero");
        }
        if (lossDate == null) {
            throw new InvalidClaimException("Loss date is required");
        }
        if (!lossDate.isAfter(policy.effectiveDate())) {
            throw new InvalidClaimException("Loss date is before the policy effective date");
        }
        if (lossDate.isAfter(policy.expirationDate())) {
            throw new InvalidClaimException("Loss date is after the policy expiration date");
        }
    }
}
