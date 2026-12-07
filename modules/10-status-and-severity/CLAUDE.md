# CLAUDE.md: Module 10, Status & Severity Changes

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Let the Commander move the incident through its stages and raise or lower severity, with every change recorded.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 06 (Incident Page & People)
- Module 13 (Live Shared Record & Reliability)

## Hard rules for this module
- Moving to Resolved is handled by Module 11 (it adds the open-action check).
- Controls reflect the current state live, so nobody sees a stale 'you can still do X' button (E9).
- Status is shown as a step indicator with the current step highlighted.

## Edge cases that must work
- E9 Someone is viewing while another changes status/severity
- E10 Severity raised/lowered repeatedly
- E11 Status moved backwards

## Do not
- Do not build: Auto-changing severity or status (skills never act by themselves)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Arjun changes SEV3 -> SEV2 and the timeline shows it with his name.
- Status can go forward and backward; each is logged, with optional reason.
- Meera (Responder) cannot change either.
- Neha's screen updates without refresh when Arjun changes status.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
