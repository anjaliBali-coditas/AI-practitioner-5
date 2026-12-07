# CLAUDE.md: Module 12, Post-Incident Write-up

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Document what happened: auto-built facts plus a short form, so the team learns from it without reconstructing the story from memory.

## Needs first
- Module 03 (Timeline & Audit Trail)
- Module 09 (Action Tracking)
- Module 11 (Resolve & Reopen)

## Hard rules for this module
- Auto facts come from the incident record and are not typed by hand.
- Open Incident actions at resolve time are flagged in the write-up (E22).
- Root cause is never invented by anyone or anything; blank is acceptable in a Draft.
- Viewers can read but not edit.

## Edge cases that must work
- See the table in SPEC.md.

## Do not
- Do not build: PDF/Word export (Section 11)
- Do not build: Cross-incident reports
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Resolved sample incident shows all auto facts correctly.
- A Responder saves a Draft, then marks Final; editing afterwards is logged.
- Open follow-ups appear in the Follow-up section; open incident actions at resolve are flagged.
- Viewer can read but not edit.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
