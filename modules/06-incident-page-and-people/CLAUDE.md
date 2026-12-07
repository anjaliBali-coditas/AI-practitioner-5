# CLAUDE.md: Module 06, Incident Page & People

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
The heart of the app: one page per incident with an at-a-glance header and the 'Who's involved' section. Hosts the sections owned by Modules 07-09 and 12.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 05 (Declare Incident)

## Hard rules for this module
- Only users with the Commander account role can hold the incident Commander role (A2). Other incident roles can be held by Commanders or Responders. Viewers hold none.
- An unassigned Scribe or Comms lead is shown as 'Unassigned', not as an error (E33).
- One person may hold several incident roles (E34).
- The three most important things (what's wrong, how bad, who's in charge) are visible without scrolling.

## Edge cases that must work
- E3 No Commander exists
- E12 Commander unreachable / shift change
- E13 Assigned person not available
- E33 No Scribe / Comms lead
- E34 Same person holds several roles

## Do not
- Do not build: Formal commander handover with acknowledgement (Section 11)
- Do not build: Adding/removing users
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Header shows all at-a-glance items without scrolling on a laptop.
- Commander assigns Karan as Scribe and Meera as Comms lead; timeline records both.
- Responder cannot assign roles.
- A Commander takes command of a Commander-less incident; timeline records it.
- Unassigned roles display 'Unassigned'.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
