# Plan: Module 11, Resolve & Reopen

| | |
|---|---|
| **Phase** | 5 (status, severity, resolve) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
A Commander can close an incident with one clear action, is warned (never blocked) about urgent work still open, and can bring the same incident back if it recurs. After resolving, the record is protected, the write-up is prompted, and the incident moves from Active to Past for everyone. Duration, reopen count and the frozen list of open actions are ready for Modules 04 and 12.

## 2. Before you start
**Modules that must be done first**
- [ ] Module 03: a way to add timeline entries in set wording, and edited/withdrawn display.
- [ ] Module 08: the count of posted updates (withdrawn ones excluded) and the update box to move focus to.
- [ ] Module 09: Incident action vs Follow-up types, and the statuses To do / In progress / Done, plus withdrawn.
- [ ] Module 10: the status control and step indicator, which hands "Resolved" to this module; the backward-move rule.
- [ ] Module 13 basics (double-submit protection, "Not sent", live refresh) are in place from the early slice.

**Open decisions (use the default unless the user decides)**
- [ ] D1 Edit or withdraw on a Resolved incident. Default: allowed for notes, updates and actions; status, severity, roles, title and systems stay locked. This changes Step 5 and means SPEC rule 9, Flow E, A7 and E26 need rewording (the caller does that).
- [ ] D4 Skipping forward steps. Default: allowed for a Commander, so Resolve can be chosen from any earlier status. Affects Step 1.
- [ ] D6 Reopen reason required; duration counts from first declared to latest resolved. Affects Steps 1 and 7.
- [ ] Quick-resolve threshold for the false-alarm hint: use the figure in the SPEC (not a D-number).

**Sample data / wording needed:** the live "Checkout payments failing" incident with one Incident action In progress and one follow-up; the resolved "Search results slow for some users" incident; Priya, Arjun (Commanders), Meera (Responder), Neha (Viewer). All wording is in SPEC section 7.

## 3. Build steps

**Step 1: Resolve a clean incident (thin slice)** (M)
Do: When a Commander chooses Resolved and presses "Resolve incident", the status becomes Resolved, resolved time and duration are recorded, a timeline entry is written, and the card moves from Active to Past on the dashboard. Optional reason line included.
Uses: Sections 5 (Flow A), 8 rules 1, 7; FR-41; D4, D6.
Check: Scenario 12 (card moves live); Scenario 2 (no warning with only a follow-up open).

**Step 2: Commander-only, on every route** (S)
Do: Hide Resolve and Reopen for Responders and Viewers, and refuse the action if reached any other way with "Only a Commander can do this."; any Commander account may resolve.
Uses: Section 3, rule 1, N11-4; FR-38.
Check: Scenarios 5 and 6.

**Step 3: Open-action warning** (M)
Do: At confirm, count Incident actions that are To do or In progress (ignore follow-ups, Done, withdrawn). If one or more, show the warning with the list and "Resolve anyway" / "Go back". Re-count at the moment of confirming. On confirm, freeze the list of open actions and write the timeline entry that names them.
Uses: Flow B, rules 2 to 5, 12; E22, E23, N11-2; section 10 wording.
Check: Scenarios 1 and 2; N11-2 (add an action while the panel is open).

**Step 4: No-update prompt and quick-resolve hint** (S)
Do: Show "No update has been posted. Add a final update?" with "Add final update" (closes panel, focuses the update box) while still allowing "Resolve anyway". Show the false-alarm hint for very quick resolves; no special status.
Uses: Flow B2, rules 6, 8; E24, E29.
Check: Scenarios 3 and 10.

**Step 5: Locked resolved state** (M)
Do: Resolved header (all steps passed, resolved time, duration, lock line). Hide status, severity, role and systems controls; refuse them by any route with "This incident is resolved. Ask a Commander to reopen it." Keep write-up and follow-up controls available. Under D1 default, notes, updates and actions remain editable and withdrawable; if the user chooses "locked", hide and refuse those too.
Uses: Sections 3, 6, 8 rule 9, Flow E; E26, A7; D1.
Check: Scenarios 4 and 11; Responder sees no status or severity controls.

**Step 6: Write-up prompt and hand-off facts** (S)
Do: After resolving, show "Incident resolved. Next step: complete the write-up." with "Start write-up" and "Later" (only to people who can edit the write-up). Keep the quiet line "Write-up not yet completed" for everyone until Final. Mark open actions "Open when resolved". Publish resolved time, duration, reopen count and the frozen list for Module 12.
Uses: Flow C, rule 14; FR-43, E22.
Check: Scenario 12 (prompt appears); Neha sees only the quiet line.

**Step 7: Reopen** (M)
Do: "Reopen incident" for Commanders opens a panel with a required reason. On confirm: status Investigating, severity and declared time unchanged, reopen count +1, timeline entry with reason, incident back in Active, header line "Reopened by [name]". Show "Reopened N times" only when N is 1 or more.
Uses: Flow D, rules 10, 11; FR-44, E25, N11-3, N11-6; D6.
Check: Scenarios 7 and 8.

**Step 8: Simultaneous and failed attempts** (S)
Do: Two Commanders resolving or reopening together produce one change and one entry; the second sees "This incident was already resolved by [name]." Failed send shows "Not sent" and keeps the reason text.
Uses: Rule 13; N11-1, N11-7; Module 13.
Check: Scenario 9; cut the connection while resolving.

**Step 9: Past list, live view and skills-off** (S)
Do: Give Module 04 the duration and "reopened N times". Confirm others see resolve and reopen live. Leave a clear spot beside the write-up prompt for the resolution announcement helper (Module 18); no skill code here.
Uses: Sections 6, 11; G7.
Check: Scenarios 12 and 13.

**Step 10: Full pass and hand-off check** (S)
Do: Run all 13 scenarios, with Viewer, Responder and two Commanders. Confirm Module 12 can read every fact it needs.
Check: Every SPEC "Done when" item.

## 4. What this module must expose to others
- Module 04: Active vs Past placement, duration, reopen count.
- Module 12: resolved time, duration, reopen count, frozen list of open actions, the write-up prompt, and a "reopened since finalised" signal.
- Module 18: a resolve-step place for the resolution announcement helper (SK11); Module 19: a post-resolve place for Suggest follow-ups.
- Modules 06, 08, 09 and 07: a single "is this incident resolved" answer used to lock their controls.
- Module 16/20: the resolved state.

## 5. Test plan
| After step | SPEC test scenarios | Pass means |
|---|---|---|
| 1 | 2, 12 | Resolve works, no warning for follow-ups, card moves live |
| 2 | 5, 6 | Non-Commanders refused and see no controls |
| 3 | 1, 2 | Warning shows right count; actions stay open |
| 4 | 3, 10 | Prompt bypassable; hint shows |
| 5 | 4, 11 | Status locked for Responder; follow-up accepted |
| 6, 7 | 7, 8, 12 | Prompt shows; reopen with reason works; empty reason refused |
| 8 | 9 | One resolve, one entry |
| 9, 10 | 12, 13 | Live moves; works with skills off; all 13 pass |

## 6. Risks and watch-outs
- **SPEC rule 9 vs D1.** The SPEC says everything is locked but the demo withdraws a note after resolving. Follow D1 default and ask the caller to reword the SPEC; do not guess silently.
- **Stale count on confirm.** The open-action count must be re-read at confirm, not at panel open. Reduce by testing N11-2 early.
- **Duration meaning.** After reopen, resolved-time gaps could confuse. Use first declared to latest resolved (D6) and show it the same everywhere.
- **Open actions after D1.** If actions can be marked Done after resolve, the "Open when resolved" flag must stay (E22). Keep the frozen list separate from the live status.
- **Gap:** the SPEC does not say what the warning says when only withdrawn or Done actions exist; treat as no warning.

## 7. Cut line
Drop first, in order: (1) quick-resolve hint (E29); (2) final-update prompt (E24); (3) "reopened since finalised" note support (N11-3); (4) reopen reason required becomes optional only if the user decides. Reopen itself is Should but is in the demo story, so drop it last of these.
Never drop: Commander-only enforcement, open-action warning that can be confirmed, frozen open-action list, locked status and severity, duration recording, write-up prompt.

## 8. Progress tracker
- [ ] Step 1: Resolve a clean incident
- [ ] Step 2: Commander-only, on every route
- [ ] Step 3: Open-action warning
- [ ] Step 4: No-update prompt and quick-resolve hint
- [ ] Step 5: Locked resolved state
- [ ] Step 6: Write-up prompt and hand-off facts
- [ ] Step 7: Reopen
- [ ] Step 8: Simultaneous and failed attempts
- [ ] Step 9: Past list, live view and skills-off
- [ ] Step 10: Full pass and hand-off check
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
