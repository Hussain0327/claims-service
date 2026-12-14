# CLAIMS-105: Enforce the claim lifecycle

- **Type:** Feature
- **Priority:** High
- **Reporter:** Dana Okafor, Engineering
- **Estimate:** 4 hours

## Description

`PATCH /api/claims/{id}/status` accepts any status. Last week a PAID claim was moved back
to OPEN by a script, and a claim went from OPEN straight to APPROVED with no review.
Section 4 of `docs/business-rules.md` lists the only moves that are allowed. Enforce it.

## Requirements

- An allowed move works as it does today.
- A move that is not allowed returns HTTP 409 in the usual error shape. `error` is
  `INVALID_STATUS_CHANGE` and `message` names the current and requested status.
- A rejected move leaves the claim exactly as it was, including `payoutAmount`.
- Setting a claim to the status it already has is rejected.

## Acceptance criteria

- Every allowed move in the table has a test.
- At least four disallowed moves have tests, including PAID to OPEN and OPEN to APPROVED.
- The rule for which moves are allowed lives in one place.
- Existing tests that relied on the old behavior are updated.
- The `TODO` in `ClaimService` is gone.
