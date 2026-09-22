package com.northpier.claims.web.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.ClaimStatus;
import com.northpier.claims.domain.LossType;

public record ClaimResponse(
        String id,
        String policyNumber,
        String claimantName,
        LossType lossType,
        LocalDate lossDate,
        LocalDate reportedDate,
        Instant filedAt,
        BigDecimal lossAmount,
        ClaimStatus status,
        BigDecimal payoutAmount) {

    public static ClaimResponse from(Claim claim) {
        return new ClaimResponse(claim.getId(), claim.getPolicyNumber(), claim.getClaimantName(),
                claim.getLossType(), claim.getLossDate(), claim.getReportedDate(), claim.getFiledAt(),
                claim.getLossAmount(), claim.getStatus(), claim.getPayoutAmount());
    }
}
