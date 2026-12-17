package com.northpier.claims.service;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.LossType;
import com.northpier.claims.domain.Policy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

/**
 * Works out how much an approved claim pays. The rules are written up in docs/business-rules.md.
 */
@Component
public class PayoutCalculator {

  private static final BigDecimal ONE_HUNDRED = new BigDecimal("100");

  public BigDecimal calculate(Claim claim, Policy policy) {
    BigDecimal deductible = deductibleFor(claim, policy);
    BigDecimal payout = claim.getLossAmount().subtract(deductible);
    if (payout.compareTo(BigDecimal.ZERO) < 0) {
      payout = BigDecimal.ZERO;
    }
    if (payout.compareTo(policy.coverageLimit()) > 0) {
      payout = policy.coverageLimit();
    }
    return payout.setScale(2, RoundingMode.HALF_UP);
  }

  BigDecimal deductibleFor(Claim claim, Policy policy) {
    if (claim.getLossType() == LossType.WIND || claim.getLossType() == LossType.HAIL) {
      return claim
          .getLossAmount()
          .multiply(policy.windHailDeductiblePercent())
          .divide(ONE_HUNDRED, 2, RoundingMode.HALF_UP);
    }
    return policy.deductible();
  }
}
