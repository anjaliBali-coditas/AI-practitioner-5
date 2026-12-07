# Plan: Module 16, Skills: Coordinate People

| | |
|---|---|
| **Phase** | 7 (skills; build after Module 15) |
| **Effort** | M overall (Catch me up M; Suggest severity M; Suggest people S; Staffing check S) |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
When this module is done, anyone (including a Viewer) can press "Catch me up" on any incident and get the same short seven-line briefing, with severity always shown and "No commander" called out. Commanders and Responders can also ask for a severity suggestion and a who-to-involve suggestion, and see a gentle staffing nudge. Every skill only suggests: a person confirms, and the Commander's own choice always stands.

## 2. Before you start
- [ ] **Module 15 finished:** review panel with the four choices and tag, skill card and register, role gating (Viewers see only SK03, SK16, SK18), "unavailable" fallback, changed-incident notice, skill use record, sensitive-information check.
- [ ] **Module 06 finished:** incident page header, People section, role assignment (needs the "who holds each role" facts and the normal role picker to pre-select into).
- [ ] **Module 05 finished:** Declare form with a severity choice (SK01 attaches here).
- [ ] **Modules 07, 08, 09, 03, 10 finished enough to read:** impact, systems, notes, updates, actions, timeline, and the normal severity change step.
- [ ] **Sample data (Module 01):** the live incident "Checkout payments failing" with the roles, note, update, actions and follow-up used in the SPEC examples; the resolved "Search results slow for some users"; system owning teams and on-call contacts. SPEC Open point 1: confirm these details exist before testing.
- [ ] **Decisions open, with defaults:**
  - D3 (take command when someone holds it): default yes, Commander only, logged. Needed for the automatic briefing after taking command (Step 3).
  - D8 (information-only panels): default Copy text, Try again, Discard. Applies to SK03 and SK02 (Steps 1, 7).
  - D10 (demo switch to turn skills off): default yes. Used in Step 9.
  - D11 (demo sign-in): default lowercase first name, password "demo1234". Used to sign in as Meera, Priya, Karan, Arjun, Neha for tests.
  - D12 (numbers): staffing gap, slow and unavailable messages per D12. Used in Steps 8, 9.

## 3. Build steps
Build one skill at a time. Finish and demonstrate Catch me up before starting the next.

**Step 1: Catch me up, first slice** (M)
Do: Add the prominent button at the top of the incident page. Pressing it opens the shared review panel with the seven labelled lines in the fixed order, filled from the live sample incident. Show the "Drafted by assistant" tag and the help hint. Use Copy text, Try again, Discard (D8).
Uses: SK03 card, SPEC sections 4, 5 Flow A, 6, 7; Module 15 panel.
Check: T1 (seven lines, SEV1 shown in the first two lines, overdue action named, last update shown).

**Step 2: Catch me up, missing information and edge cases** (S)
Do: Make every line appear even when empty ("No findings recorded yet", "No update posted yet", "Unassigned", "Not known yet"). Add "No commander" wording, the 130-word limit, and the Resolved version (resolved time and duration).
Uses: SK03 "when information is missing", SC1, SC2, SC4, SE1.
Check: T3 on a brand-new incident; SC1, SC2 by hand on both samples.

**Step 3: Catch me up, roles, record and taking command** (S)
Do: Show it to Viewers; write nothing to the incident or timeline; add the use record entry. After "Take command" opens the briefing once, closing it changes nothing.
Uses: SPEC 5 Flow A, section 10, rule 5 and 6; Module 06 take-command.
Check: T2 (Neha sees it; the other three buttons and the banner are absent), T4.

**Step 4: Quality check, Catch me up (Must)** (S)
Do: Run the briefing on the live incident, the resolved incident, a brand-new empty incident, and one with every role held by one person. Compare each against the "Good output looks like" and "Bad output (must never happen)" lists: severity present, no-commander shown, no invented cause or customer count, nobody named as the reason, at most 130 words, same structure every run (run it several times).
Check: T1, T3, SC4; every Bad item confirmed absent. Fix before moving on.

**Step 5: Suggest severity on the Declare form** (M)
Do: Add the button beside the severity choice. Output: Suggested level, Why, Based on, Not known yet. Use this sets only the form's severity field; Edit, Try again, Discard work. Title-only input leans lower and says so.
Uses: SK01 card, Flow B, SC6, Module 05.
Check: T6 (no incident exists until submit). Also the extra timeline line only when Use this was chosen.

**Step 6: Suggest severity on the incident page** (M)
Do: Add the button and the quiet "Impact changed: Suggest severity?" hint after impact edits. Commander: Use this opens the normal severity change pre-selected, and the Commander confirms. Responder: advice shown with "Only a Commander can change severity.", Copy text only. When the advice differs from the current level, show "This is advice only; your choice stands." and do not re-offer after Discard until the impact text changes again.
Uses: SK01 rules, SE11, SC3, rule 15; Module 10.
Check: T5, T7, T8.

**Step 7: Suggest people** (S)
Do: Add the button in People. Output: teams to involve (owning team, on-call person, contact as stored), open roles with up to two names each plus "Availability is not known.", and the Commander line only when none. Only people allowed to hold each role. Commander: Use this opens the normal role picker pre-selected; Responder sees "Ask a Commander to assign". Copy text, Try again, Discard (D8).
Uses: SK02 card, Flow C, rule 16, A2.
Check: T9 (Payments Team and Platform Team named with stored contacts), T10 (no Viewer named, nobody assigned).

**Step 8: Staffing check banner** (S)
Do: Add the dismissible banner for Commanders and Responders on active incidents. Gap length per D12 (default stated in section 2); unknown gap start counts from declaration. Never repeats "Commander needed"; never returns for the same gap after Dismiss; no banner on Resolved or for Viewers.
Uses: SK04 card, Flow D, rule 17.
Check: T11.

**Step 9: Cross-cutting behaviour** (S)
Do: Confirm in each skill here: friendly unavailable message with the manual route still working (use the D10 switch); changed-incident notice; sensitive text left out and a warning shown; Viewer direct attempts refused.
Uses: SE3, SE6, SE10, SC5; Module 15.
Check: T12, T13, T14.

**Step 10: Demo rehearsal and sign-off** (S)
Do: Walk Meera, Priya, Arjun and Neha through the live and resolved samples; tick the Done-when list.
Check: Whole SPEC section 13.

## 4. What this module must expose to others
- Catch me up button and result that the incident page header and the take-command moment can open (Module 06).
- A "severity suggestion" that can pre-select a level on the Declare form and the severity change step, without applying it (Modules 05, 10).
- A "people suggestion" that can pre-select a person in the role picker (Module 06).
- The staffing banner slot under the header.
- Timeline wording suffixes for accepted suggestions ("using Severity advisor", "suggested by Suggest people").

## 5. Test plan
| After step | Scenarios | Pass means |
|---|---|---|
| 1 | T1 | Seven lines, severity near the top, tagged |
| 2 | T3 | Empty incident: honest, nothing invented |
| 3 | T2, T4 | Viewer can use it; opening it changes nothing |
| 4 | T1, T3 plus Good/Bad lists | No Bad item appears on any sample |
| 5 | T6 | Only the form field changes |
| 6 | T5, T7, T8 | Choice stands, no nagging, Responder cannot apply |
| 7 | T9, T10 | Correct owners, valid people only |
| 8 | T11 | Nudge shows once, stays dismissed |
| 9 | T12, T13, T14 | Fallback, change notice, sensitive warning |

## 6. Risks and watch-outs
- **Sample details not fixed in Module 01** (SPEC Open point 1). Reduce: confirm the live incident's roles, actions and times before Step 1.
- **Information-only panels differ from the shared four buttons** (SPEC Open point 3). Reduce: use D8 default and record it in the skill card.
- **Severity advice nagging or sounding like a correction.** Reduce: Step 6 tests the "advice only" line and the no re-offer rule together.
- **Briefing grows past the word limit on busy incidents.** Reduce: test on the sample with the most activity and on one with many actions.
- **Responders see advice they cannot apply.** Reduce: check Use this is absent, not just disabled (T8, T17 in Module 15).
- **Staffing gap start time unknown for sample incidents.** Reduce: the declared-time fallback in Step 8.

## 7. Cut line
Drop in this order: 1) Staffing check (SK04, Could), 2) Suggest people (SK02, Should), 3) Suggest severity on the incident page (keep the Declare form version), 4) Suggest severity on the Declare form (SK01). **Never drop:** Catch me up (Must), with severity always shown, "No commander" shown, Viewer access, and the unavailable fallback.

## 8. Progress tracker
- [ ] Step 1: Catch me up, first slice
- [ ] Step 2: Catch me up, missing information and edge cases
- [ ] Step 3: Catch me up, roles, record and taking command
- [ ] Step 4: Quality check, Catch me up
- [ ] Step 5: Suggest severity on the Declare form
- [ ] Step 6: Suggest severity on the incident page
- [ ] Step 7: Suggest people
- [ ] Step 8: Staffing check banner
- [ ] Step 9: Cross-cutting behaviour
- [ ] Step 10: Demo rehearsal and sign-off
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
