# CLAUDE.md: Module 01, Foundation & Sample Data

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
The single source of the shared vocabulary (roles, severities, statuses, action fields) and the starting data (people, systems, demo incidents) that every other module relies on. The app must open already populated.

## Needs first
- Nothing.

## Hard rules for this module
- Definitions live here only. Other modules must reuse this wording, never re-invent it.
- Sample data is fictional and must exercise every state the demo script needs (see Section 14 of the requirements).
- A first-time open must never show an empty app (the empty-state screen is a separate edge case handled in the Dashboard module).

## Edge cases that must work
- E41 Page refreshed mid-way

## Do not
- Do not build: Adding/removing users or systems in the app (Section 11)
- Do not build: Real company data
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Five sample people exist, one of each role plus a second Commander.
- Six sample systems each show owner team and on-call contact.
- The live SEV1 incident and the resolved SEV3 incident both open and look complete.
- Severity names, definitions and colours appear identically wherever shown.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
