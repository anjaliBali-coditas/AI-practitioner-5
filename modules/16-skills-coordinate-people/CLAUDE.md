# CLAUDE.md: Module 16, Skills: Coordinate People

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Helpers that get the right people in the right roles and bring newcomers up to speed.

## Needs first
- Module 06 (Incident Page & People)
- Module 15 (Skills Framework & Safety)

## Hard rules for this module
- Everything follows G1-G12 in Module 15.
- Advice only: the Commander's severity choice stands, with no repeated nagging (SE11).
- SK03 is the only skill usable by Viewers in this module.

This is a skill module: every skill here must obey rules G1-G12 in [../15-skills-framework-and-safety/SPEC.md](../15-skills-framework-and-safety/SPEC.md). Skills only suggest; a person confirms.

## Edge cases that must work
- SE1 Not enough information (just declared)
- SE11 Advisor disagrees with the Commander

## Do not
- Do not build: Auto-assigning roles or changing severity
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Catch me up on the live SEV1 incident shows status, who's doing what, open actions and last update; Neha (Viewer) can use it.
- Suggest severity gives a level and a one-line reason; the form value changes only if the person accepts.
- Suggest people names the Payments/Platform owners.
- Catch me up on a brand-new, empty incident says what is not known yet.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
