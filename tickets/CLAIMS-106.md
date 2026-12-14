# CLAIMS-106: Claim list should show newest first

- **Type:** Improvement
- **Priority:** Medium
- **Reporter:** Jordan Pike, Agent Portal team
- **Estimate:** 2 hours

## Description

Adjusters open the claim list to find what came in most recently. Today the order looks
right in testing when there are a handful of claims, but in production it comes back
jumbled, and it is never newest first.

## Steps to reproduce

1. Start the service and file 12 or more claims.
2. `curl -s localhost:8080/api/claims` and read the ids in order.

## Expected

Newest first, by the time the claim was filed. When two claims were filed at the same
instant, the higher claim id comes first. The status filter keeps the same order.

## Acceptance criteria

- The list is ordered newest first with the tie-break above.
- The order is guaranteed by the code, not by accident of the storage.
- A test files at least 12 claims and checks the full order.
- Explain in the PR description why the order was jumbled.
