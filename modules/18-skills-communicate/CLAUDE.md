# CLAUDE.md: Module 18, Skills: Communicate Updates

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Helpers that make clear, safe, timely updates fast to write.

## Needs first
- Module 08 (Updates & Communication)
- Module 10 (Status & Severity Changes)
- Module 11 (Resolve & Reopen)
- Module 15 (Skills Framework & Safety)

## Hard rules for this module
- Follows G1-G12 in Module 15.
- Customer-facing drafts are copy-only and never leave the app (SE9).
- If nothing changed since the last update, say 'No change since last update' and offer a short 'still investigating' message (SE12).
- On a Resolved incident, only the resolution announcement is offered among update skills (SE16).
- Unrecorded promises such as 'fixed by 3 pm' are flagged as unverified (SE17, Could).

This is a skill module: every skill here must obey rules G1-G12 in [../15-skills-framework-and-safety/SPEC.md](../15-skills-framework-and-safety/SPEC.md). Skills only suggest; a person confirms.

## Edge cases that must work
- SE9 Customer-facing draft

## Do not
- Do not build: Sending messages anywhere outside the app
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Draft update (Leadership) is short, has the five-part order and ends with a next-update time; it is tagged 'Drafted by assistant'.
- Editing a line then posting shows Meera as author with an 'assistant-drafted' tag on the timeline.
- Customer-facing style has no internal jargon or blame.
- Update check flags a post that has no next-update time.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
