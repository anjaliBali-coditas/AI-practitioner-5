# CLAUDE.md: Module 07, What's Broken

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Help the team understand what is affected: which systems, who owns them, what customers feel, and what responders have found.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)
- Module 06 (Incident Page & People)

## Hard rules for this module
- Notes are internal observations and are kept visibly separate from Updates (Module 08).
- At least one affected system must remain on an incident (A4), so removing the last one is blocked with a plain explanation (derived from FR-12; confirm).
- Notes can be edited or withdrawn, never deleted (Module 03).
- A gentle reminder near the note box: 'Don't paste passwords or customer personal data' (E40).

## Edge cases that must work
- E15 Mistake in a note

## Do not
- Do not build: Editing the systems directory itself (owner teams / contacts are fixed sample data)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Payments and Database show owner team and on-call contact.
- Commander adds Notifications then removes it; timeline logs both.
- Responder edits customer impact; edit is logged.
- A note shows author and time; a withdrawn note stays visible, struck through.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
