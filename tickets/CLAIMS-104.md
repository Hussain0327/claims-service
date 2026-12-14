# CLAIMS-104: Hail and wind claims are being overpaid

- **Type:** Bug
- **Priority:** Critical
- **Reporter:** Samir Haddad, Underwriting
- **Estimate:** 3 hours

## Description

I pulled last month's approved hail claims and the payouts are too high on every one.
Here is one I checked by hand:

- Policy `HO-100234`. Coverage A is $400,000. Wind/hail deductible is 2%.
- Hail claim, $15,000 of roof damage.
- The system paid **$14,700**.
- It should have paid **$7,000**.

The wind/hail deductible on that policy is $8,000. That is what the customer agreed to
when they bought it. I do not know where $300 came from. Flat-deductible claims look fine.

Please also check whether the automated tests agree with the system or with the rules.

## Expected

See section 2 of `docs/business-rules.md`.

## Acceptance criteria

- The example above pays `7000.00`.
- A wind or hail loss smaller than the wind/hail deductible pays `0.00`.
- Water, fire, and theft payouts do not change.
- Any existing test that encodes the wrong rule is corrected, and the PR description says so.
- Reply to Samir in two or three sentences, in plain language, explaining what was wrong.
  Put the reply in the PR description.
