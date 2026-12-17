package com.northpier.claims.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.LossType;
import com.northpier.claims.domain.Policy;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class PayoutCalculatorTest {

  private final PayoutCalculator calculator = new PayoutCalculator();

  private final Policy policy =
      new Policy(
          "HO-TEST-1",
          "Test Holder",
          "FL",
          LocalDate.of(2026, 1, 1),
          LocalDate.of(2027, 1, 1),
          new BigDecimal("300000"),
          new BigDecimal("1000"),
          new BigDecimal("2"));

  @Test
  void subtractsFlatDeductibleForWaterLoss() {
    Claim claim = claim(LossType.WATER, "5000");

    assertEquals(new BigDecimal("4000.00"), calculator.calculate(claim, policy));
  }

  @Test
  void capsPayoutAtCoverageLimit() {
    Claim claim = claim(LossType.FIRE, "450000");

    assertEquals(new BigDecimal("300000.00"), calculator.calculate(claim, policy));
  }

  @Test
  void appliesPercentDeductibleForWindLoss() {
    Claim claim = claim(LossType.WIND, "20000");

    assertEquals(new BigDecimal("19600.00"), calculator.calculate(claim, policy));
  }

  @Test
  void paysZeroWhenLossIsBelowDeductible() {
    Claim claim = claim(LossType.WATER, "800");

    assertEquals(new BigDecimal("0.00"), calculator.calculate(claim, policy));
  }

  @Test
  void paysZeroWhenLossEqualsDeductible() {
    Claim claim = claim(LossType.WATER, "1000");

    assertEquals(new BigDecimal("0.00"), calculator.calculate(claim, policy));
  }

  private Claim claim(LossType lossType, String lossAmount) {
    return new Claim(
        "CLM-000001",
        policy.policyNumber(),
        "Test Holder",
        lossType,
        LocalDate.of(2026, 6, 1),
        LocalDate.of(2026, 6, 2),
        Instant.parse("2026-06-02T14:00:00Z"),
        new BigDecimal(lossAmount));
  }
}
