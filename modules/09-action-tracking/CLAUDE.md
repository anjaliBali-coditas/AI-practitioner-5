# CLAUDE.md: Module 09, Action Tracking

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Know what is being done, by whom, and what is still open, separating urgent incident work from later follow-ups.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 06 (Incident Page & People)

## Hard rules for this module
- Incident action = needed now. Follow-up = needed later to prevent a repeat. The distinction drives the Resolve warning (Module 11) and the Write-up.
- Owner is picked from the user list; Viewers cannot own actions.
- Actions can be edited or withdrawn, never deleted.
- Reassigning keeps the old owner visible in the timeline (E13).

## Edge cases that must work
- E13 Owner not available

## Do not
- Do not build: Notifications to owners
- Do not build: Recurring or dependent tasks
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Karan creates an incident action and a follow-up, each with owner, priority and due time.
- Actions group by Type then status; overdue is clearly marked; counts are correct.
- Commander reassigns an action; timeline shows who and to whom.
- Viewer cannot add or change actions.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
