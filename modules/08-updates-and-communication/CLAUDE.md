# CLAUDE.md: Module 08, Updates & Communication

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Keep everyone informed with clear, timestamped updates, and make them trivially easy to copy into chat or email (the app sends nothing itself).

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 06 (Incident Page & People)

## Hard rules for this module
- Nothing leaves the app by itself. Copy only.
- Each update keeps a snapshot of status and severity at posting time.
- Updates can be edited or withdrawn, never deleted (Module 03).
- Poor connection: show 'Not sent' and keep the typed text (E21).

## Edge cases that must work
- E16 Update posted with nobody reading the app

## Do not
- Do not build: Real email/Slack/SMS (Section 11)
- Do not build: Public status page
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Meera posts an update; it shows her name, time, status and severity at that moment.
- Copy update produces the layout in FR-27 for every role including Viewer.
- Setting 'next update due' in the past shows the overdue marker.
- Changing status prompts for an update but can be skipped.
- Updates and notes are visibly separate.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
