package com.northpier.claims.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.ClaimStatus;
import com.northpier.claims.domain.LossType;
import com.northpier.claims.exception.ClaimNotFoundException;
import com.northpier.claims.exception.PolicyNotFoundException;
import com.northpier.claims.repository.InMemoryClaimRepository;
import com.northpier.claims.repository.InMemoryPolicyRepository;

class ClaimServiceTest {

    private static final String POLICY = "HO-100234";

    private ClaimService service;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-11-15T15:00:00Z"), ZoneOffset.UTC);
        service = new ClaimService(new InMemoryClaimRepository(), new InMemoryPolicyRepository(),
                new ClaimValidator(), new PayoutCalculator(), clock);
    }

    @Test
    void newClaimStartsOpenWithNoPayout() {
        Claim claim = fileWaterClaim("5000");

        assertEquals("CLM-000001", claim.getId());
        assertEquals(ClaimStatus.OPEN, claim.getStatus());
        assertEquals(LocalDate.of(2026, 11, 15), claim.getReportedDate());
        assertNull(claim.getPayoutAmount());
    }

    @Test
    void rejectsClaimForUnknownPolicy() {
        assertThrows(PolicyNotFoundException.class,
                () -> service.fileClaim("HO-999999", "Nobody", LossType.FIRE,
                        LocalDate.of(2026, 10, 5), new BigDecimal("5000")));
    }

    @Test
    void getClaimThrowsWhenClaimDoesNotExist() {
        assertThrows(ClaimNotFoundException.class, () -> service.getClaim("CLM-123456"));
    }

    @Test
    void approvingClaimSetsPayout() {
        Claim claim = fileWaterClaim("5000");

        Claim approved = service.updateStatus(claim.getId(), ClaimStatus.APPROVED);

        assertEquals(ClaimStatus.APPROVED, approved.getStatus());
        assertEquals(new BigDecimal("4000.00"), approved.getPayoutAmount());
    }

    @Test
    void listClaimsFiltersByStatus() {
        Claim first = fileWaterClaim("5000");
        fileWaterClaim("7000");
        service.updateStatus(first.getId(), ClaimStatus.UNDER_REVIEW);

        assertEquals(2, service.listClaims(null).size());
        assertEquals(1, service.listClaims(ClaimStatus.UNDER_REVIEW).size());
        assertEquals(1, service.listClaims(ClaimStatus.OPEN).size());
    }

    private Claim fileWaterClaim(String lossAmount) {
        return service.fileClaim(POLICY, "Elena Marsh", LossType.WATER,
                LocalDate.of(2026, 10, 5), new BigDecimal(lossAmount));
    }
}
