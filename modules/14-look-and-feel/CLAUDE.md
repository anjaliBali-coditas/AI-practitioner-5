# CLAUDE.md: Module 14, Look & Feel and Ease of Use

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
Make the app calm, clear and usable under stress, on a laptop and on a phone.

## Needs first
- Module 01 (Foundation & Sample Data)

## Hard rules for this module
- Never rely on colour alone.
- No jargon in labels or messages.
- Skill outputs carry a visible 'Drafted by assistant' tag (Module 15).

## Edge cases that must work
- E39 Phone-size screen

## Do not
- Do not build: Branding beyond the calm severity-coded look (Coditas branding was not chosen)
- Do not build: Decorative animation
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Every severity badge shows both colour and text.
- Phone-size window: all five sections are usable without sideways scrolling.
- A new user can declare an incident without instructions.
- Status step indicator highlights the current stage.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
