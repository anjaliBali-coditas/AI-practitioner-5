# CLAUDE.md: Module 04, Incident Dashboard

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
The home screen: a quick, scannable picture of what is on fire right now, plus the history of past incidents.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 13 (Live Shared Record & Reliability)

## Hard rules for this module
- Sort: severity first (SEV1 at top), then most recently updated.
- Never rely on colour alone; show 'SEV1 · Critical' as text.
- Viewers see the same lists as everyone else, minus the Declare button.

## Edge cases that must work
- E36 No incidents at all

## Do not
- Do not build: Charts / analytics across incidents (Section 11)
- Do not build: A dashboard-wide summary skill (possible later add)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Live SEV1 incident is first; resolved SEV3 shows under Past with duration.
- Cards show every field listed in FR-7.
- Viewer has no Declare button.
- Empty state appears when there are no active incidents.
- Another person's change appears without a manual refresh.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
