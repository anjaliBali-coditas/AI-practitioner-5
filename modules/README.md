# Modules

The Incident Response App is split into 20 modules. Each folder has five files:
- **SPEC.md**: the detailed spec for the module: who can do what, fields, step-by-step flows, screens, exact wording, rules, edge cases, timeline entries, test scenarios and a "Done when" checklist. Also holds the module Status and Open points.
- **PLAN.md**: the ordered way to build the module: build steps with checks, what it must expose to other modules, a test plan, risks, a cut line and a progress tracker.
- **TASKLIST.md**: the plan broken into small tickable tasks: decisions and prerequisites, build tasks grouped by plan step, test tasks (one per spec scenario), and wrap-up tasks. Progress is tracked here.
- **TESTCASES.md**: the test cases for the module: one per spec scenario, written as Given / When / Then, with a status to fill in and an edge-case coverage table showing which edge cases have no test yet.
- **CLAUDE.md**: instructions for Claude (or any developer) working inside that module.

Source of truth for everything: [Incident-Response-App-Requirements.md](../Incident-Response-App-Requirements.md).

> **Skills scope:** only six skills are delivered (Catch me up, Draft update, Draft write-up, Severity advisor, Action extractor, Sensitive-information check); see requirements Section 12.8 and `.claude/skills/`. In Modules 16-20, build only those skills; the rest of each skill spec is reference. Module 17 has no delivered skills.

## Module map

| # | Module | Group | Phase | Priority | Needs first | Status |
|---|---|---|---|---|---|---|
| 01 | [Foundation & Sample Data](01-foundation-sample-data/SPEC.md) | Core | 1 | Must | - | Not started |
| 02 | [Sign-in & Access](02-sign-in-and-access/SPEC.md) | Core | 2 | Must | 01 | Not started |
| 03 | [Timeline & Audit Trail](03-timeline-and-audit-trail/SPEC.md) | Core | 2-4 (build early; others write into it) | Must | 01, 02 | Not started |
| 04 | [Incident Dashboard](04-incident-dashboard/SPEC.md) | Core | 2 | Must (search is Should) | 01, 02, 03, 13 | Not started |
| 05 | [Declare Incident](05-declare-incident/SPEC.md) | Core | 3 | Must | 01, 02, 03 | Not started |
| 06 | [Incident Page & People](06-incident-page-and-people/SPEC.md) | Core | 3-4 | Must | 01, 02, 03, 05 | Not started |
| 07 | [What's Broken](07-whats-broken/SPEC.md) | Core | 4 | Must | 01, 02, 03, 06 | Not started |
| 08 | [Updates & Communication](08-updates-and-communication/SPEC.md) | Core | 4 | Must (overdue marker is Should) | 01, 02, 03, 06 | Not started |
| 09 | [Action Tracking](09-action-tracking/SPEC.md) | Core | 4 | Must (overdue marking is Should) | 01, 02, 03, 06 | Not started |
| 10 | [Status & Severity Changes](10-status-and-severity/SPEC.md) | Core | 5 | Must | 01, 02, 03, 06, 13 | Not started |
| 11 | [Resolve & Reopen](11-resolve-and-reopen/SPEC.md) | Core | 5 | Must (reopen is Should) | 03, 08, 09, 10 | Not started |
| 12 | [Post-Incident Write-up](12-post-incident-write-up/SPEC.md) | Core | 6 | Must (print view is Could) | 03, 09, 11 | Not started |
| 13 | [Live Shared Record & Reliability](13-live-shared-record-and-reliability/SPEC.md) | Cross-cutting | 2-8 | Must (some Should) | 01 | Not started |
| 14 | [Look & Feel and Ease of Use](14-look-and-feel/SPEC.md) | Cross-cutting | 2-8 | Must | 01 | Not started |
| 15 | [Skills Framework & Safety](15-skills-framework-and-safety/SPEC.md) | Skills | 7 | Must | 02, 03 | Not started |
| 16 | [Skills: Coordinate People](16-skills-coordinate-people/SPEC.md) | Skills | 7 | Catch me up Must; others Should/Could | 06, 15 | Not started |
| 17 | [Skills: Understand What's Broken](17-skills-understand/SPEC.md) | Skills | 7 | Should / Could | 05, 07, 15 | Not started |
| 18 | [Skills: Communicate Updates](18-skills-communicate/SPEC.md) | Skills | 7 | Draft update Must; others Should/Could | 08, 10, 11, 15 | Not started |
| 19 | [Skills: Track Actions](19-skills-track-actions/SPEC.md) | Skills | 7 | Should / Could | 09, 15 | Not started |
| 20 | [Skills: Document What Happened](20-skills-document/SPEC.md) | Skills | 7 | Write-up drafter Must; others Should | 03, 12, 15 | Not started |

Phases match Section 13 of the requirements: 1 setup, 2 sign-in + dashboard, 3 declare + incident page header, 4 updates/notes/actions/people/timeline, 5 status/severity/resolve, 6 write-up, 7 skills, 8 polish, 9 demo run-through.

## Groups
- **Core (Modules 01-12):** the five needs from the problem statement (coordinate people, understand what's broken, communicate updates, track actions, document what happened).
- **Cross-cutting (13-14):** behaviours that apply to every module: live shared record and reliability; look and feel.
- **Skills (15-20):** reusable assistant helpers. Build 15 first, then 16-20. Delivery order if time is tight: Draft update (SK09, Module 18), Catch me up (SK03, Module 16), Write-up drafter (SK17, Module 20).

## Suggested build order
1. 01 Foundation & Sample Data
2. 02 Sign-in & Access
3. 03 Timeline & Audit Trail (others write into it, so it comes early)
4. 13 Live Shared Record & Reliability and 14 Look & Feel (start now, apply to everything after)
5. 04 Dashboard, 05 Declare Incident, 06 Incident Page & People
6. 07 What's Broken, 08 Updates & Communication, 09 Action Tracking
7. 10 Status & Severity, 11 Resolve & Reopen
8. 12 Post-Incident Write-up
9. 15 Skills Framework & Safety, then 18, 16, 20 (the first three skills), then 17, 19
10. Polish and run the demo script (Section 14 of the requirements)

## Dependency picture
```
01 Foundation ──► 02 Sign-in ──► 03 Timeline ──► 05 Declare ──► 06 Incident Page
                                     │                              │
                                     │        ┌──────────┬─────────┼─────────┐
                                     │        ▼          ▼         ▼         ▼
                                     │      07 What's  08 Updates 09 Actions 10 Status/Severity
                                     │      Broken                    │         │
                                     │                                └────┬────┘
                                     │                                     ▼
                                     │                              11 Resolve/Reopen
                                     │                                     ▼
                                     └────────────────────────────► 12 Write-up
13 Live record and 14 Look & feel apply across all modules
15 Skills framework ──► 16, 17, 18, 19, 20 (each attaches to a core module)
```

## Working rules
- Work on one module at a time. Follow its PLAN.md step by step, tick tasks off in its TASKLIST.md, run its TESTCASES.md, and finish the "Done when" list in its SPEC.md before moving on.
- Update the Status column here, and Status in the module's SPEC.md, PLAN.md and TASKLIST.md, when you start and finish.
- Changes to requirements go in the requirements document first, then flow into the modules.
