# CLAUDE.md: Module 03, Timeline & Audit Trail

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
The automatic, permanent record of everything that happens to an incident. Every other module writes into it. Nothing is ever deleted; every change is traceable to a person and a time.

## Needs first
- Module 01 (Foundation & Sample Data)
- Module 02 (Sign-in & Access)

## Hard rules for this module
- Append-only. There is no delete anywhere in the app (A8).
- Other modules call this one to add entries; they never edit past entries.
- Times are shown in each viewer's local time with a clear indication of the zone; the order of events is always correct (A10, E19).
- Assistant-drafted content that is accepted is recorded as authored by the person, with an 'assistant-drafted' tag.
- When two people edit the same thing at once, both changes are logged (E8).

## Edge cases that must work
- E8 Two people edit the same thing at once
- E15 A note/update has a mistake

## Do not
- Do not build: Deleting anything
- Do not build: Exporting the timeline to files (Section 11)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Declaring, changing severity/status, assigning a role, adding an update/note/action, completing an action, resolving, reopening and saving a write-up each add an entry.
- A withdrawn note shows struck through with who/when and its original text can still be read.
- Edited items show 'edited by ... at ...'.
- Order toggle works; filters work; times show 'x min ago' and exact time.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
