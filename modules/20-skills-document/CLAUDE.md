# CLAUDE.md: Module 20, Skills: Document What Happened

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Helpers that turn the incident record into readable stories and a pre-filled write-up.

## Needs first
- Module 03 (Timeline & Audit Trail)
- Module 12 (Post-Incident Write-up)
- Module 15 (Skills Framework & Safety)

## Hard rules for this module
- Follows G1-G12 in Module 15.
- Read-only skills (SK16, SK18) are available to Viewers; SK17 is not.
- Root cause is never guessed (G2).
- On a Resolved incident the write-up and summary skills remain available (SE16).

This is a skill module: every skill here must obey rules G1-G12 in [../15-skills-framework-and-safety/SPEC.md](../15-skills-framework-and-safety/SPEC.md). Skills only suggest; a person confirms.

## Edge cases that must work
- SE1 Not enough information
- SE4 Conflicting theories about cause

## Do not
- Do not build: Patterns across incidents (SK19)
- Do not build: Auto-saving or auto-finalising a write-up
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- On the resolved sample incident, Draft write-up pre-fills sections; Root cause says 'Not stated: please complete' if none was recorded; judgement fields say 'Needs your confirmation'.
- Neha (Viewer) can use Timeline narrative and Leadership summary but not Draft write-up.
- Nothing is saved until the person accepts.
- Timeline narrative reads as a short story in time order.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
