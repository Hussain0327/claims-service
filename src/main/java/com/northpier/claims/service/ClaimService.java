package com.northpier.claims.service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.ClaimStatus;
import com.northpier.claims.domain.LossType;
import com.northpier.claims.domain.Policy;
import com.northpier.claims.exception.ClaimNotFoundException;
import com.northpier.claims.exception.PolicyNotFoundException;
import com.northpier.claims.repository.ClaimRepository;
import com.northpier.claims.repository.PolicyRepository;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;
    private final ClaimValidator validator;
    private final PayoutCalculator payoutCalculator;
    private final Clock clock;

    public ClaimService(ClaimRepository claimRepository, PolicyRepository policyRepository,
                        ClaimValidator validator, PayoutCalculator payoutCalculator, Clock clock) {
        this.claimRepository = claimRepository;
        this.policyRepository = policyRepository;
        this.validator = validator;
        this.payoutCalculator = payoutCalculator;
        this.clock = clock;
    }

    public Claim fileClaim(String policyNumber, String claimantName, LossType lossType,
                           LocalDate lossDate, BigDecimal lossAmount) {
        Policy policy = findPolicy(policyNumber);
        validator.validate(claimantName, lossDate, lossAmount, policy);

        Claim claim = new Claim(claimRepository.nextId(), policyNumber, claimantName, lossType,
                lossDate, LocalDate.now(clock), Instant.now(clock), lossAmount);
        return claimRepository.save(claim);
    }

    public Claim getClaim(String id) {
        return claimRepository.findById(id).orElseThrow(() -> new ClaimNotFoundException(id));
    }

    /** Lists claims, optionally only those in the given status. Pass null for all claims. */
    public List<Claim> listClaims(ClaimStatus status) {
        return claimRepository.findAll().stream()
                .filter(claim -> status == null || claim.getStatus() == status)
                .toList();
    }

    public Claim updateStatus(String id, ClaimStatus newStatus) {
        Claim claim = getClaim(id);

        // TODO: only allow the moves listed in docs/business-rules.md
        claim.setStatus(newStatus);

        if (newStatus == ClaimStatus.APPROVED) {
            Policy policy = findPolicy(claim.getPolicyNumber());
            claim.setPayoutAmount(payoutCalculator.calculate(claim, policy));
        }
        return claimRepository.save(claim);
    }

    private Policy findPolicy(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new PolicyNotFoundException(policyNumber));
    }
}
