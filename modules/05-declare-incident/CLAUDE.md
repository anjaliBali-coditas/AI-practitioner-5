# CLAUDE.md: Module 05, Declare Incident

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Raise the alarm fast. Someone must be able to declare an incident in under 30 seconds, even when stressed and unsure.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)

## Hard rules for this module
- The duplicate warning is a warning, never a block.
- Severity definitions use the single source in Module 01.
- Merging duplicates is deferred (E30).

## Edge cases that must work
- E1 Required field missing
- E2 Similar active incident exists for same system
- E3 Responder declares; no Commander
- E4 Double-click on submit
- E6 Viewer tries to declare
- E7 Unsure about severity

## Do not
- Do not build: Auto-creating incidents from alerts (Section 11)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Declare takes well under 30 seconds with only the required fields.
- Missing required fields are called out by name.
- Choosing Payments while the SEV1 Payments incident is active shows the warning; continuing still works.
- Responder-declared incident shows '⚠ Commander needed'; Commander-declared offers 'Take command now'.
- First timeline entry exists; double-click creates only one incident.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
