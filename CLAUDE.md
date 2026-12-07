# CLAUDE.md: Incident Response App

## What we are building
A single shared web app where an engineering team handles a production outage: coordinate people, understand what's broken, communicate updates, track actions, and document what happened. It also includes reusable assistant "skills" (helpers that draft, summarise, suggest or check, always with a person confirming).

## Where things are
- **Requirements (source of truth):** [Incident-Response-App-Requirements.md](Incident-Response-App-Requirements.md). Read the relevant section before building. Do not paste the whole file into context; open only what the module needs.
- **Modules:** [modules/README.md](modules/README.md) has the map, build order and status. Each module folder has a `SPEC.md` (what to build), a `PLAN.md` (the order to build it in, with checks), a `TASKLIST.md` (the tickable tasks), a `TESTCASES.md` (the test cases to run) and a `CLAUDE.md` (instructions for working in that module).
- If a module file and the requirements disagree, the requirements win. Fix the module file.
- **Skills delivered (requirements Section 12.8):** six only: catch-me-up, draft-update, draft-writeup, suggest-severity, extract-actions, check-sensitive-info. They live in `.claude/skills/`. Other skills in Modules 15-20 are documented but not built unless the user decides otherwise.

## How to work
1. Pick one module (see build order in modules/README.md). Read its `SPEC.md`, `PLAN.md`, `TASKLIST.md`, `TESTCASES.md` and `CLAUDE.md`, then follow the plan step by step, ticking tasks off in the task list and recording results in the test cases file.
2. Build only what that module lists. No extra features. Put ideas under "Open points" in the module file.
3. Check the module's "Done when" list before calling it finished; then update its Status in SPEC.md, PLAN.md and TASKLIST.md and in the table in modules/README.md.
4. When something is unclear, check the requirements and the Assumptions section (A1-A17), then ask the user. Do not guess.
5. Keep modules independent: use the other module's agreed behaviour; don't re-implement it.

## Non-negotiable rules (apply to every module)
- **Three roles:** Incident Commander, Responder, Viewer. The permissions table (requirements Section 3.3) is the source of truth. Controls are hidden **and** actions are refused for people without permission.
- **Nothing is ever deleted.** Corrections are edits or "withdrawn" entries (struck through, with who/when, original viewable). Every change is traceable to a person and a time.
- **Everything important lands on the timeline** automatically (Module 03).
- **No real outside notifications.** No email, Slack or SMS. The app produces ready-to-paste text ("Copy update"). Nothing leaves the app by itself.
- **Skills only suggest.** A skill never posts, saves, assigns, or changes anything by itself. Output is labelled "Drafted by assistant" until a person accepts it. Skills never invent facts (say "Not known yet"). The app must work fully if skills are unavailable. Full rules G1-G12 are in modules/15-skills-framework-and-safety/SPEC.md.
- **Severity:** SEV1 Critical (red), SEV2 Major (orange), SEV3 Minor (yellow), SEV4 Low (blue). Always show the text label as well as the colour.
- **Status order:** Investigating -> Identified -> Monitoring -> Resolved. Only Commanders change status and severity. A Commander may move status backwards.
- **Used under stress:** few clicks, plain language, buttons that say what they do, readable on a phone, key facts (what's wrong, how bad, who's in charge) visible without scrolling.
- **Demo-ready:** the app opens with sample data (5 people, 6 systems, 1 resolved and 1 live incident).
- **Out of scope** (do not build): real notifications, monitoring integrations, public status page, single sign-on / registration / password reset, merging duplicate incidents, formal commander handover, attachments, cross-incident analytics, PDF/Word export, multiple teams, in-app chat, autonomous skills, skill management screen.

## Writing style for anything users read
Calm, plain, blame-free. No jargon. Don't speculate about causes. Never name individuals as at fault.

## Technology decisions
**Not decided yet.** The requirements deliberately contain no technology choices. Do not assume a language, framework, database or hosting. When the user decides, record it here (one line per decision, with the date) and then module work may use it.

- _(none yet)_

## Session exports
- Every session is exported with the `/export` command only (the user runs it; never recreate transcripts by hand or from logs) into `session-exports/` as `sess1.md`, `sess2.md`, and so on. One file per session, never merged. See [session-exports/README.md](session-exports/README.md).
- Each export is committed and pushed on its own, in order, once the user has run `/export`. This is the one standing exception to "don't commit unless the user asks": commit only the new `sessN.md` file and push it. Do not include other files.

## Conventions
- Plain English in all documents and in the UI.
- Module folders are numbered (01-20) and named in `modules/`. Keep those names stable so links keep working.
- Don't commit unless the user asks.
