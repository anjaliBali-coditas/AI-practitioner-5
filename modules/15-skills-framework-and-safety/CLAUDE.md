# CLAUDE.md: Module 15, Skills Framework & Safety

You are working inside one module of the Incident Response App. Stay inside it.

## Read first
1. [SPEC.md](SPEC.md) in this folder (the spec: what to build), [PLAN.md](PLAN.md) (the build order and checks), [TASKLIST.md](TASKLIST.md) (the tickable tasks) and [TESTCASES.md](TESTCASES.md) (the test cases to run).
2. [../../CLAUDE.md](../../CLAUDE.md) (project-wide rules; they always apply).
3. The requirement sections named under "Requirements covered" in [the requirements document](../../Incident-Response-App-Requirements.md).

## Your job
The shared rules, look and behaviour that every skill follows, plus the sensitive-information check that guards free-text boxes. Build this before any individual skill.

## Needs first
- Module 02 (Sign-in & Access)
- Module 03 (Timeline & Audit Trail)

## Hard rules for this module
- G1 Suggest, never act: skills never post, save, assign, change severity/status or create actions on their own.
- G2 Use only what is in the incident; never invent facts, causes, numbers or times; say 'Not known yet'.
- G3 Clearly labelled as drafted by assistant until accepted.
- G4 Always editable and discardable.
- G5 Accepted outputs recorded on the timeline.
- G6 Respect roles; Viewers only get read-only skills.
- G7 Never in the way: core steps never depend on a skill.
- G8 Calm, plain, blame-free wording; no guessing causes; no naming individuals as at fault.

## Edge cases that must work
- SE1 Not enough information
- SE2 Output wrong or misleading
- SE3 Skill slow or unavailable
- SE4 Conflicting theories in notes
- SE10 Viewer tries a restricted skill

## Do not
- Do not build: Skills that act by themselves
- Do not build: A screen for managing or creating skills inside the app
- Do not build: Skills that read company chat or monitoring tools
- Add features that are not in SPEC.md or the requirements document. Propose them in "Open points" instead.
- Choose or assume a technology unless the root CLAUDE.md has a "Technology decisions" entry for it.
- Delete anything the user entered; use edit or withdraw (Module 03 rules).

## Finished when
- Any skill output appears in the review panel with the four choices and the 'Drafted by assistant' tag.
- Accepting output adds a timeline entry naming the person and the skill.
- With skills unavailable, declaring, updating, resolving and the write-up all still work.
- A Viewer sees only the three read-only skills.
- Pasting something that looks like a password warns before posting.

## If something is unclear
Do not guess. Check the requirements document first (and its Assumptions section), then ask the user. Record the question and the answer under "Open points" in SPEC.md. Tick tasks in TASKLIST.md as you finish them (update its Progress line). When finished, record each test case result in TESTCASES.md, set Status to Done in SPEC.md, PLAN.md, TASKLIST.md and TESTCASES.md, and in the table in modules/README.md.
