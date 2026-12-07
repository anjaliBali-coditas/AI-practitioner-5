# CLAUDE.md: Module 13, Live Shared Record & Reliability

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Make the app behave as one shared, trustworthy record: everyone sees the same thing, changes appear live, and nothing typed is silently lost.

## Needs first
- Module 01 (Foundation & Sample Data)

## Hard rules for this module
- Controls must never offer an action that is no longer valid because someone else just changed the incident.
- Order of events is always correct even when entered at nearly the same time.
- Applies to every module; module-level specs must call out where they depend on it.

## Edge cases that must work
- E4 Double-click on submit
- E8 Simultaneous edits
- E9 Viewing while someone else changes status/severity
- E41 Page refreshed

## Do not
- Do not build: Offline mode
- Do not build: Conflict-resolution dialogs
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Two windows side by side: a status change in one shows in the other without refresh.
- Refresh keeps all data.
- Double-clicking Declare or Post update creates one item.
- A forced failure while posting shows 'Not sent' and keeps the text.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
