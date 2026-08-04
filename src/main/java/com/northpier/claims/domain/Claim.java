package com.northpier.claims.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/** A claim filed against a policy. */
public class Claim {

    private final String id;
    private final String policyNumber;
    private final String claimantName;
    private final LossType lossType;
    private final LocalDate lossDate;
    private final LocalDate reportedDate;
    private final Instant filedAt;
    private final BigDecimal lossAmount;
    private ClaimStatus status;
    private BigDecimal payoutAmount;

    public Claim(String id, String policyNumber, String claimantName, LossType lossType,
                 LocalDate lossDate, LocalDate reportedDate, Instant filedAt, BigDecimal lossAmount) {
        this.id = id;
        this.policyNumber = policyNumber;
        this.claimantName = claimantName;
        this.lossType = lossType;
        this.lossDate = lossDate;
        this.reportedDate = reportedDate;
        this.filedAt = filedAt;
        this.lossAmount = lossAmount;
        this.status = ClaimStatus.OPEN;
    }

    public String getId() {
        return id;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getClaimantName() {
        return claimantName;
    }

    public LossType getLossType() {
        return lossType;
    }

    public LocalDate getLossDate() {
        return lossDate;
    }

    public LocalDate getReportedDate() {
        return reportedDate;
    }

    public Instant getFiledAt() {
        return filedAt;
    }

    public BigDecimal getLossAmount() {
        return lossAmount;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }

    /** Null until the claim is approved. */
    public BigDecimal getPayoutAmount() {
        return payoutAmount;
    }

    public void setPayoutAmount(BigDecimal payoutAmount) {
        this.payoutAmount = payoutAmount;
    }
}
