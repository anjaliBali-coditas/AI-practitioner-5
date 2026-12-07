# CLAUDE.md: Module 02, Sign-in & Access

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Who you are and what you are allowed to do. Gives each person a role and makes sure the permissions table is obeyed everywhere, both in what is shown and in what is allowed.

## Needs first
- Module 01 (Foundation & Sample Data)

## Hard rules for this module
- The permissions table in Section 3.3 is the source of truth. Any module that offers an action must check it.
- Commander = any user with the Commander account role (A1).
- Viewers can see everything and change nothing, except use read-only helpers (Copy update, Catch me up, Timeline narrative, Leadership summary).
- Wrong sign-in details give a plain error that does not reveal which part was wrong (E31).
- Demo credentials are displayed on the sign-in screen, marked as demo.

## Edge cases that must work
- E6 Viewer tries to declare (e.g., via a direct link)
- E31 Wrong sign-in details
- E32 Viewer sees edit controls

## Do not
- Do not build: Single sign-on, self-registration, password reset, user management (Section 11)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Each of the five sample users can sign in and lands on the Dashboard.
- Header always shows name and role; sign-out works in one click.
- A Viewer never sees Declare, Post update, Add note, Add action, or status/severity controls, and forbidden actions are refused if attempted another way.
- A Responder cannot change severity or status.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
