# CLAUDE.md: Module 11, Resolve & Reopen

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Close an incident safely and reopen it if it comes back, keeping one continuous story.

## Needs first
- Module 03 (Timeline & Audit Trail)
- Module 08 (Updates & Communication)
- Module 09 (Action Tracking)
- Module 10 (Status & Severity Changes)

## Hard rules for this module
- After Resolved, status and severity are locked unless reopened. Responders can still add to the write-up and follow-ups (A7, E26).
- Open incident actions stay open after a confirmed resolve and are flagged in the write-up (E22).
- A resolved-in-minutes incident is allowed; a 'False alarm' note goes in the write-up summary (E29). No special status.
- Resolution announcement is offered via SK11 (Module 18).

## Edge cases that must work
- E22 Resolve with incident actions open
- E23 Resolve with only follow-ups open
- E26 Resolved incident changed by someone

## Do not
- Do not build: Blocking resolve until all actions are done (rejected in planning)
- Do not build: Merging duplicates (E30 deferred)
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Resolving with an open Incident action warns; confirming resolves and records duration.
- Only follow-ups open: no warning.
- After resolving, status/severity cannot be changed by a Responder.
- Commander reopens; incident is Investigating again, timeline shows reason and reopen count.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
