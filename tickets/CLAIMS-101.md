# CLAIMS-101: Approved claim shows a negative payout

- **Type:** Bug
- **Priority:** High
- **Reporter:** Renee Alvarez, Claims Operations
- **Estimate:** 1 hour

## Description

An adjuster approved a small water claim and the system showed a payout of -$200.00.
Finance caught it before a payment file went out. We cannot owe a customer a negative amount.

## Steps to reproduce

1. Start the service.
2. File a WATER claim on policy `HO-100234` with a loss amount of 800 and loss date 2026-10-05.
3. Set the claim's status to APPROVED.
4. Look at `payoutAmount` in the response.

## Actual

`payoutAmount` is `-200.00`.

## Expected

`payoutAmount` is `0.00`. See section 3 of `docs/business-rules.md`.

## Acceptance criteria

- A loss smaller than the deductible pays `0.00`.
- A loss equal to the deductible pays `0.00`.
- Existing payout behavior for larger losses does not change.
- There is a test for each of the first two cases.
