# CLAIMS-103: Loss date check is wrong at the edges

- **Type:** Bug
- **Priority:** High
- **Reporter:** Renee Alvarez, Claims Operations
- **Estimate:** 3 hours

## Description

Two complaints came in this month and they look related.

1. A customer's roof was damaged on the very first day of their policy. The system rejected
   the claim and said the loss was before the policy started. The policy was in force that day.
2. An agent fat-fingered the year on a claim and entered a loss date two months from now.
   The system accepted it. A loss cannot happen in the future.

## Steps to reproduce

Case 1: file a WATER claim on `HO-100234` (effective 2026-03-01) with loss date `2026-03-01`.

Case 2: file a WATER claim on `HO-100234` with a loss date that is after today and on or
before 2027-03-01.

## Actual

Case 1 is rejected with "Loss date is before the policy effective date".
Case 2 is accepted.

## Expected

Case 1 is accepted. Case 2 is rejected with HTTP 400 and the message
"Loss date cannot be in the future". See section 1 of `docs/business-rules.md`.

## Acceptance criteria

- A loss on the effective date is accepted.
- A loss on the expiration date is accepted.
- A loss one day before the effective date or one day after the expiration date is rejected.
- A loss dated after today is rejected. A loss dated today is accepted.
- Tests cover every case above and do not depend on the real calendar date.
