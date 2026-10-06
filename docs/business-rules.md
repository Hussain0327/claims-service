# Claims business rules

Owned by Claims Operations and Underwriting. Engineering implements these as written.

## 1. Accepting a claim

A new claim is accepted only when all of these hold:

- The policy number exists.
- The claimant name is present.
- The loss amount is greater than zero.
- The loss date falls inside the policy period. The effective date and the expiration
  date are both covered days.
- The loss date is not in the future.

## 2. Deductible

- Water, fire, and theft losses use the policy's flat deductible.
- Wind and hail losses use the wind/hail deductible, which is a percentage of the
  policy's coverage limit. Example: a 2% wind/hail deductible on a $400,000 policy
  is $8,000, whatever the size of the loss.

## 3. Payout

- Payout = loss amount minus deductible.
- A payout is never below $0.00. If the loss is smaller than the deductible, the payout is $0.00.
- A payout is never above the policy's coverage limit.
- The payout is calculated at the moment the claim is approved.

## 4. Claim lifecycle

A claim starts as OPEN. Only these moves are allowed:

| From         | To                  |
|--------------|---------------------|
| OPEN         | UNDER_REVIEW        |
| UNDER_REVIEW | APPROVED or DENIED  |
| APPROVED     | PAID                |
| DENIED       | CLOSED              |
| PAID         | CLOSED              |

CLOSED is final. Any other move is rejected and the claim is left unchanged.

## 5. Listing claims

Lists show the most recently filed claim first.
