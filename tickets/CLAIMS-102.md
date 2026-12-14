# CLAIMS-102: Filtering the claim list by status returns a server error

- **Type:** Bug
- **Priority:** Medium
- **Reporter:** Jordan Pike, Agent Portal team
- **Estimate:** 2 hours

## Description

The agent portal calls `GET /api/claims?status=open` and gets a 500 with a stack trace in
our logs. Upper case works. We also get a 500 when someone mistypes a status. A 500 pages
the on-call engineer, so a typo should not cause one.

## Steps to reproduce

1. Start the service and file at least one claim.
2. `curl -i 'localhost:8080/api/claims?status=open'`
3. `curl -i 'localhost:8080/api/claims?status=banana'`

## Actual

Both return HTTP 500.

## Expected

- `status=open`, `status=Open`, and `status=OPEN` all return the open claims with HTTP 200.
- An unknown status returns HTTP 400 with the usual error body. `error` is `INVALID_STATUS`
  and `message` names the bad value and lists the valid ones.

## Acceptance criteria

- Status filtering ignores letter case.
- Unknown status values return 400, not 500, in the same JSON shape as other errors.
- The parsing logic has unit tests.
- `GET /api/claims` with no status still returns every claim.
