# CLAUDE.md: Module 17, Skills: Understand What's Broken

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Helpers that sharpen the picture of what is wrong and surface what the team already knows.

## Needs first
- Module 05 (Declare Incident)
- Module 07 (What's Broken)
- Module 15 (Skills Framework & Safety)

## Hard rules for this module
- Follows G1-G12 in Module 15.
- If notes contain conflicting theories, list both; do not choose one (SE4).
- Never claim a cause that nobody recorded (G2).

This is a skill module: every skill here must obey rules G1-G12 in [../15-skills-framework-and-safety/SPEC.md](../15-skills-framework-and-safety/SPEC.md). Skills only suggest; a person confirms.

## Edge cases that must work
- SE1 Not enough information
- SE4 Conflicting theories

## Do not
- Do not build: Patterns across incidents (SK19, Later)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Impact writer turns 'payments erroring' into a clear customer-impact sentence for review.
- Seen this before? on a search-related incident points to the resolved 'Search results slow' incident and its lessons.
- Note tidy-up keeps the original viewable.
- Nothing changes on the incident until the person accepts.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
