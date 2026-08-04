package com.northpier.claims.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A homeowners policy as the claims service sees it.
 *
 * @param policyNumber              unique policy number, for example HO-100234
 * @param holderName                name of the policyholder
 * @param state                     two-letter state code of the insured home
 * @param effectiveDate             first day of coverage
 * @param expirationDate            last day of coverage
 * @param coverageLimit             dwelling coverage limit in dollars
 * @param deductible                flat deductible in dollars for most losses
 * @param windHailDeductiblePercent wind and hail deductible as a percent, for example 2 means 2%
 */
public record Policy(
        String policyNumber,
        String holderName,
        String state,
        LocalDate effectiveDate,
        LocalDate expirationDate,
        BigDecimal coverageLimit,
        BigDecimal deductible,
        BigDecimal windHailDeductiblePercent) {
}
