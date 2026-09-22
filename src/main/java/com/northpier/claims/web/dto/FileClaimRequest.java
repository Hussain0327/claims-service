package com.northpier.claims.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.northpier.claims.domain.LossType;

public record FileClaimRequest(
        String policyNumber,
        String claimantName,
        LossType lossType,
        LocalDate lossDate,
        BigDecimal lossAmount) {
}
