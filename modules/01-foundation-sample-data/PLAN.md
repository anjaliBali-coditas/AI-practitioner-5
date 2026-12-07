# Plan: Module 01, Foundation & Sample Data

| | |
|---|---|
| **Phase** | 1 (setup) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
The shared vocabulary (roles, severities, statuses, action choices) lives in exactly one place, and the app opens already holding five people, six systems and two complete incidents (one live SEV1, one resolved SEV3). Everything saved stays after a refresh. Every other module reads from here instead of inventing its own wording or data.

## 2. Before you start
- [ ] Modules that must be done first: none. This is the first module built.
- [ ] Technology decision: how data is kept so it survives a refresh and is shared between windows. Needs technology decision (root CLAUDE.md "Technology decisions" is empty). Do not start Step 3 until it is recorded there.
- [ ] Open decisions that affect this module:
  - D7 (demo conflict on root cause). Default: the finished sample write-up has a team-written root cause; no sample note or update states a cause. Changes Step 6.
  - D11 (demo sign-in). Default: lowercase first name, shared password "demo1234". Changes Step 2.
  - D12 (numbers). Default: customer-impact limit 500 characters; title 120 and description 2000 as in the SPEC. Changes Step 4 (the limits are stored with the incident definition).
- [ ] Wording needed: severity definitions and colours (SPEC 4.2), status labels, "Unassigned" (SPEC 7). Copy them exactly.
- [ ] Sample content needed: SPEC 4.4 (people, systems with contacts, both incidents) and SPEC 10 (both timelines). All fictional.

## 3. Build steps

**Step 1: The fixed lists in one place** (S)
Do: Define account roles, incident roles, status order, action status, priority, type, write-up status, and the four severity labels with colour and definition. One source only.
Uses: SPEC 4.1, 4.2, 7; rules 4, 5, 6.
Check: Scenario 7 (same severity wording), read from this one place. No second copy of the wording exists anywhere.

**Step 2: Five people and six systems** (S)
Do: Load the five people with account role and sign-in name, and the six systems with owning team and on-call contact. Add the shared demo password per D11. No way to add, edit or remove any of them.
Uses: SPEC 4.3, 4.4, rules 1, 2, 7.
Check: Scenarios 1, 2 (people and systems list correctly) and 10 (no user management).

**Step 3: Keeping data across refresh** (M)
Do: Set up the way records are kept so that anything saved is still there after a refresh or on a second window. Add the "load the starting data once, on first open only" rule so reopening never resets or duplicates data.
Uses: Flow B; E41; rule 10; N1.
Check: Scenario 8 (add something, refresh, still there) using a temporary test record. Needs technology decision.

**Step 4: The live incident, core record** (M)
Do: Create "Checkout payments failing": SEV1, status Identified, Payments and Database/Storage, description and customer impact as given, reported by Meera, Priya as Commander, Meera Communications lead, Karan Scribe, Responders Meera and Karan, next update due set relative to first open.
Uses: SPEC 4.3, 4.4 (Incident 1); rule 3.
Check: Scenario 5 (next update due exists, ahead of now). Header facts match SPEC 4.4.

**Step 5: The live incident, updates, notes and actions** (M)
Do: Add three updates (latest ends with a next update due time), two notes, and the five actions with the exact owners, priorities, types, statuses and due times (one overdue, one with no due time). Check the header count reads "2 open · 2 in progress · 1 done".
Uses: SPEC 4.4; FR-30, FR-31, FR-34.
Check: Scenarios 3 and 4.

**Step 6: The resolved incident and its write-up** (M)
Do: Create "Search results slow for some users": SEV3, Search, reported by Karan, Arjun as Commander, roles as given, declared three days before first open, resolved shortly after, never reopened. Add three updates, two notes, one open follow-up, and a Final write-up. Per D7, write the root cause as team-written text, and keep every sample note and update free of any stated cause.
Uses: SPEC 4.4 (Incident 2); open point 1; rule 3.
Check: Scenario 6.

**Step 7: Pre-loaded timelines** (M)
Do: Load both timelines using the entry wording from SPEC 10 and Module 03's standard patterns. Each entry names the person who caused it and sits at its relative time. Entries for the other live actions follow SPEC 4.4. If Module 03 is not built yet, store the entries now and re-check the wording once it exists.
Uses: SPEC 10; rule 9.
Check: Every sample update, note, action and status change has a matching entry; order matches SPEC 10.

**Step 8: Times relative to first open** (S)
Do: Store the sample times as offsets from the moment of first open, fixed once at first open (not recalculated on every refresh).
Uses: Rule 8; N3.
Check: Open, wait, refresh: the "declared ... ago" display keeps moving forward naturally and does not reset. Next update due is ahead of first open.

**Step 9: Safety net and no-empty-first-screen check** (S)
Do: Confirm that if starting data were missing the app shows the empty Dashboard state (Module 04), never a broken screen. Confirm a normal first open is never empty.
Uses: Flow A, alternative path; N2.
Check: Scenario 9. Resolve the live sample (once Module 11 exists) and confirm no error (N2).

**Step 10: Hand-over walk-through** (S)
Do: Walk the "Done when" list against what Modules 02, 03 and 04 will read. Confirm each of those modules can get what SPEC 11 promises.
Uses: SPEC 11, 13.
Check: All scenarios 1 to 10 pass. Open points 1 to 3 are answered or marked as defaults.

## 4. What this module must expose to others
- A way to read the five people with role and sign-in details (Module 02).
- A way to read the severity, status, action and role lists, with severity colours (Modules 03 to 14).
- A way to read the six systems with owning team and on-call contact (Modules 05, 07).
- Both sample incidents, with their updates, notes, actions, roles and write-up (Modules 04, 06 to 12).
- The pre-loaded timelines in standard wording (Module 03).
- The stored limits for title, description and customer impact (Module 05).
- The promise that saved data survives a refresh (Modules 13, 14).

## 5. Test plan
| After step | SPEC scenarios | Pass means |
|---|---|---|
| 2 | 1, 2, 10 | Five people and six systems show correctly; nothing can add or remove them |
| 3 | 8 | A saved test record survives a refresh; starting data loads once only |
| 5 | 3, 4, 5 | Live incident complete: roles, 3 updates, 2 notes, 5 actions with the right mix |
| 6 | 6 | Resolved incident complete with a Final write-up |
| 7 | 3, 6 | Timelines present and in standard wording |
| 8 | 5, 8 | Times stay stable across refreshes |
| 10 | 1 to 10 | Everything passes; "Done when" ticked |

## 6. Risks and watch-outs
- Data kept only in one window would break E41 and the two-window demo. Reduce: decide the technology first, test refresh and second window right after Step 3.
- Sample timeline wording drifting from Module 03's patterns. Reduce: copy the patterns from Module 03 SPEC section 10, and re-check when Module 03 is built.
- Demo conflict on root cause (D7) surprising the demo. Reduce: apply the default now and note it in SPEC open points.
- Sample times recalculating on every open, making the data look wrong. Reduce: fix them once at first open (Step 8).
- Gap: the SPEC has no way to restore sample data between demos (open point 3). Not built; raise with the user if demos need a reset.

## 7. Cut line
Nothing here is Should or Could except the proposed details of sample content. If effort must drop, simplify the exact wording of notes and updates, and the later timeline entries for non-key actions (the "Later" row). Never drop: five people, six systems, both incidents complete, single-source severity wording, survive-a-refresh.

## 8. Progress tracker
- [ ] Step 1: The fixed lists in one place
- [ ] Step 2: Five people and six systems
- [ ] Step 3: Keeping data across refresh
- [ ] Step 4: The live incident, core record
- [ ] Step 5: The live incident, updates, notes and actions
- [ ] Step 6: The resolved incident and its write-up
- [ ] Step 7: Pre-loaded timelines
- [ ] Step 8: Times relative to first open
- [ ] Step 9: Safety net and no-empty-first-screen check
- [ ] Step 10: Hand-over walk-through
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
