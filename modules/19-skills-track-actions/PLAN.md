# Plan: Module 19, Skills: Track Actions

| | |
|---|---|
| **Phase** | 7 (skills; build after Module 15) |
| **Effort** | M overall (Action extractor M; Follow-up suggester M; Action chaser S) |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
When this module is done, a Commander or Responder can paste rough notes and accept proposed actions one at a time, ask for preventive follow-ups once a cause is recorded, and see which actions are overdue, unowned or stuck. Nothing is created, assigned or changed until a person accepts that specific proposal, owners are never guessed, and Viewers see none of it.

## 2. Before you start
- [ ] **Module 15 finished:** review panel with per-row choices, tag, role gating, fallback, changed-incident notice, use record, sensitive-information check.
- [ ] **Module 09 finished:** Actions section, the normal create-action step, action types (Incident action / Follow-up), priority, due time, overdue marking, counts, user list as owners.
- [ ] **Modules 11 and 12 finished enough:** the after-resolve offer and the write-up follow-up list (SK14 sits in both); the open-action warning at resolve must stay untouched.
- [ ] **Module 04 available:** dashboard incident card, for the "needs chasing" count (SPEC Open point 5, a small addition to Module 04; confirm).
- [ ] **Sample data (Module 01):** the five sample actions on "Checkout payments failing" with owners, priorities, due 14:40 on the overdue one, the 14:32 update recording the cause; five users including Neha as a Viewer; the resolved Search incident with no recorded cause and one follow-up. Also a test paste with three tasks, one naming Karan, one urgent and unowned, one "later" item, plus a text naming "Sam" (not a user) and one containing a password-like string.
- [ ] **Decisions open, with defaults:**
  - D12: "stuck" threshold per D12 (Step 6); slow and unavailable messages per D12.
  - D1 (edits on Resolved): default allows actions to be edited, but SPEC rule 19 says only follow-ups can be created after Resolved. Use the SPEC (follow-ups only) and note the gap in Risks.
  - D5 (who may edit actions): default any Commander or Responder; applies to editing a proposal row only before accepting.
  - D8: Action chaser is information-only; default Copy text, Try again, Discard. The extractor and suggester keep Use this, Edit, Discard per row.
  - D10 (demo switch): default yes; used in Step 7.

## 3. Build steps
One skill at a time. The extractor is the most visible; finish it before the next.

**Step 1: Action extractor, first slice** (M)
Do: Add "Paste notes to find actions" in the Actions header. A box takes pasted text and "Find actions". The panel lists proposals in the order found, each row with Title (verb first, at most 12 words), Owner, Priority, Type, optional Due, tag "Drafted by assistant". Each row has its own Use this (creates that one action through the normal create step), Edit and Discard. No accept-all.
Uses: SK13 card, Flow A, rules 1, 9, 17.
Check: T1 (three proposals, each accepted separately), T5 (timeline reads "created an action ... drafted with Action extractor").

**Step 2: Action extractor, owners and markers** (M)
Do: Fill Owner only when a real user is clearly named; otherwise "Unassigned". Viewers, non-users ("Sam is not a user in this app.") and teams ("Owner must be a person.") become Unassigned. Priority and Type follow the wording of the text; when not stated, Medium and Incident action marked "Needs your confirmation". A stated due time is kept; a past time leads to Overdue by the normal rule.
Uses: SE14, SA1, SA3, rules 13, 18.
Check: T2, T6.

**Step 3: Action extractor, duplicates, none-found and failure** (S)
Do: Flag rows matching an existing action ("Possible duplicate of: title, owner, status"); they can still be accepted. "No actions found in this text.", "Paste some notes first.", very long text capped at 10 with the "paste in parts" line, pasted text kept when unavailable. Discard all creates nothing.
Uses: SE13, SA2, SE7, rule 14.
Check: T3, T4.

**Step 4: Quality check, extractor (Should; run before moving on)** (S)
Do: Run the three-task paste and the "Sam" paste. Compare to Good/Bad lists: one row per task, owners matched to real users, nobody named as owner just because of their role, no invented due times, a theory ("maybe the cache") never becomes an action, no blame wording in titles.
Check: T1, T2, T3, T6; every Bad item absent. No Must skills here; the check still gates the demo.

**Step 5: Follow-up suggester** (M)
Do: Add "Suggest follow-ups" in the offer after resolving and in the write-up follow-up area (also usable earlier once a cause is recorded). Up to five rows, always typed Follow-up, owner Unassigned, priority Medium (Needs your confirmation), each with "Because:" quoting the recorded line with source and time; existing similar follow-ups flagged. No recorded cause: "No cause recorded yet, so no follow-ups are suggested." and existing follow-up named. Competing causes: suggestions labelled per possibility.
Uses: SK14 card, Flow B, rules 15, 16, SE4, SA4, SA5.
Check: T7, T8, T9 (open-action warning at resolve unchanged; follow-ups never trigger it).

**Step 6: Action chaser** (S)
Do: Add "Chase actions" in the Actions header and the small "N actions need chasing" count on the dashboard card (staff only). Three groups (Overdue, Unowned, Stuck), at most five lines each, "None" when empty, counts line. Stuck uses the D12 threshold. Ask: the owner, or the Commander for unowned. Neutral wording; Done actions never listed; nothing changed. Copy text, Try again, Discard.
Uses: SK15 card, Flow C, rule 20.
Check: T10.

**Step 7: Gating, fallback, sensitive text, change notice** (S)
Do: Viewers see no buttons or card count and are refused if they try. With skills off (D10), manual add-action, resolving and the write-up work. Password-like text warned about and never copied into titles. Changed-incident notice if the actions list changes while a panel is open. After Resolved, accepted proposals can only create follow-ups.
Uses: SE3, SE5, SE6, SE10, SE16, rule 19.
Check: T11, T12, T13, T14.

**Step 8: Demo rehearsal and sign-off** (S)
Do: Meera pastes notes on the live incident and accepts two of three; Priya suggests follow-ups after resolving; chaser shows the overdue action; Neha sees nothing. Tick Done-when.

## 4. What this module must expose to others
- Entry points in the Actions header, the resolve offer and the write-up follow-up list that Modules 09, 11 and 12 can host.
- Created actions carry an "assistant-drafted" marker and the timeline suffix "drafted with [skill]".
- The "needs chasing" count that the dashboard card (Module 04) can show to staff only.
- Proposed follow-ups arrive as normal Follow-up actions so the write-up list picks them up.

## 5. Test plan
| After step | Scenarios | Pass means |
|---|---|---|
| 1 | T1, T5 | Individual acceptance; timeline names the skill |
| 2 | T2, T6 | Unassigned when no user named; Sam explained |
| 3 | T3, T4 | Duplicate flagged but acceptable; nothing created on discard |
| 4 | T1, T2, T3, T6 plus Good/Bad lists | No guessed owner or time |
| 5 | T7, T8, T9 | Follow-up type only, each with a source; none without a cause |
| 6 | T10 | Overdue listed with Ask; nothing changed |
| 7 | T11, T12, T13, T14 | Viewer refused; fallback works; no secret in titles; change notice |

## 6. Risks and watch-outs
- **Guessing owners from roles.** Reduce: Step 4 includes a paste where Meera (Communications lead) is not named; owner must stay Unassigned.
- **Follow-ups that are really urgent fixes, or have no source.** Reduce: every row needs a "Because:" line or it is dropped; test T7.
- **Resolved rule gap:** D1 allows editing actions on Resolved, SPEC rule 19 restricts creation to follow-ups. Reduce: follow the SPEC and raise it with the user (SPEC Open point 3).
- **"Stuck" is not defined in the requirements** (Open point 2). Reduce: D12 default 60; confirm.
- **Dashboard count is an addition to Module 04.** Reduce: build last, drop first if not agreed.
- **Duplicate flag too eager or too quiet.** Reduce: test with exact, near and unrelated titles.

## 7. Cut line
Drop in this order: 1) Action chaser and its dashboard count (SK15, Could), 2) Follow-up suggester (SK14, Should), 3) Duplicate flagging and the very-long-text cap (keep acceptance and owner rules), 4) Action extractor (SK13, Should). **Never drop:** accept each proposal individually (no accept-all), owner never guessed, Viewer refusal, and the manual add-action fallback.

## 8. Progress tracker
- [ ] Step 1: Action extractor, first slice
- [ ] Step 2: Action extractor, owners and markers
- [ ] Step 3: Action extractor, duplicates, none-found and failure
- [ ] Step 4: Quality check, extractor
- [ ] Step 5: Follow-up suggester
- [ ] Step 6: Action chaser
- [ ] Step 7: Gating, fallback, sensitive text, change notice
- [ ] Step 8: Demo rehearsal and sign-off
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
