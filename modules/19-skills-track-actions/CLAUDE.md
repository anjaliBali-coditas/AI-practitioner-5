# CLAUDE.md: Module 19, Skills: Track Actions

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Helpers that turn messy information into clear actions and keep loose ends visible.

## Needs first
- Module 09 (Action Tracking)
- Module 15 (Skills Framework & Safety)

## Hard rules for this module
- Follows G1-G12 in Module 15.
- Nothing is created until the person accepts each proposed action.
- Never guess an owner: leave Unassigned (SE14).
- Possible duplicates of existing actions are flagged for the person to decide (SE13).

This is a skill module: every skill here must obey rules G1-G12 in [../15-skills-framework-and-safety/SPEC.md](../15-skills-framework-and-safety/SPEC.md). Skills only suggest; a person confirms.

## Edge cases that must work
- SE14 Owner cannot be identified

## Do not
- Do not build: Auto-creating or auto-assigning actions
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Pasting notes with three tasks proposes three actions the person can accept individually.
- A task with no named person is proposed as Unassigned.
- A task matching an existing action is flagged as a possible duplicate.
- Follow-up suggestions are typed Follow-up, not Incident action.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
