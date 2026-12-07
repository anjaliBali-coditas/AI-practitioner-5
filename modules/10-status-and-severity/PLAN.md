# Plan: Module 10, Status & Severity Changes

| | |
|---|---|
| **Phase** | 5 |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
The incident header shows severity (colour and text) and a four-step status indicator, and Commanders can change status (forward, skipping, or backward) and severity with an optional reason. Every change is logged, reaches everyone's screen live, and offers a skippable "add a short update?" prompt. The highest severity ever reached is recorded for the write-up.

## 2. Before you start
- [ ] Module 01 done: severity names, definitions and colours; status list; sample incidents (including a SEV3 one for the demo change).
- [ ] Module 02 done: who is a Commander.
- [ ] Module 03 done: timeline entries.
- [ ] Module 06 done: header with places for the badge, step indicator and Commander-only buttons.
- [ ] Module 13 done or stubbed for live updating and no stale buttons (essential for Step 7).
- [ ] Module 08 prompt available (or a stand-in) for Step 6. Module 11 needed to finish Step 8.
- Open decisions:
  - D4 (skip forward steps): default yes, Commander only, logged. Changes Step 3 (without it, forward changes allow only the next step).
  - D1 (Resolved): default keeps status and severity locked while resolved, as the SPEC says. No change here.
  - D6 (reopen reason, duration): belongs to Module 11; this module only shows the locked state and the "Reopen incident" button place.
- Needed wording: SPEC sections 4 (severity definitions) and 7.

## 3. Build steps

**Step 1: Show severity and status** (S)
Do: severity badge with colour and text label everywhere it appears; status step indicator with passed steps marked, current step highlighted and named in text; "Highest so far: SEV1 · Critical" when current is lower than the highest reached. Read from stored data; no controls yet. Highest reached starts at the declared level.
Uses: SPEC 6 header, 8 rules 7, 15; Section 9 (colour never alone).
Check: T6 (Viewer sees both, no controls), T14 (label with colour).

**Step 2: Change severity** (M)
Do: "Change severity" button (Commander only) opens a panel showing four levels with colour, label and definition, current marked, optional reason with counter. Saving updates the badge, writes the timeline entry "Severity: SEV3 → SEV2 by Arjun" (plus reason), and updates the highest reached. Same level chosen changes nothing and writes nothing.
Uses: SPEC 5 Flow C, 8 rules 4-7; FR-40; E10.
Check: T1, T4.

**Step 3: Change status forward** (M)
Do: "Change status" panel (Commander only) with the other steps as large choices, optional reason. Forward moves may skip steps (D4 default). Timeline: "Status: Investigating → Identified by Priya" plus reason. Same value shows "That is already the current status."
Uses: SPEC 5 Flow A, 8 rules 2, 5-6; FR-39; M10-6.
Check: T2, T9 (a Commander who is not this incident's Commander can do it).

**Step 4: Move status backward** (S)
Do: allow any earlier step, logged as "Status moved back: ... Reason: ...". Indicator moves back for everyone.
Uses: SPEC 5 Flow B; FR-39; A6; E11.
Check: T3.

**Step 5: Permissions and refusal** (S)
Do: hide controls for Responders and Viewers; refuse any other route with "Only an Incident Commander can change status or severity." Works the same on an incident with no Commander.
Uses: SPEC 3, 5 Flow D, 8 rule 1; FR-38; M10-1, M10-2, M10-3.
Check: T5, T6, T9.

**Step 6: Prompt for a short update** (S)
Do: after any status or severity change, call Module 08's prompt ("Status is now Monitoring. Add a short update?" or the severity version). "Skip" leaves everything as is; the prompt never returns and nothing waits on it.
Uses: SPEC 5 Flow A step 3, 8 rule 8; FR-29; A9; M10-4.
Check: T8 (post and skip both work).

**Step 7: Live updates, stale panels and failures** (M)
Do: other people's screens (header, step indicator, Dashboard order) update without refresh; an open panel refreshes to the new current value with "Status was just changed by [name]."; simultaneous changes: last save wins, both logged in true order; double-click records one change; failed save shows "Not saved. Your reason is still here. Please try again." and keeps the old value and reason.
Uses: SPEC 5 Flows E, F, 8 rules 10-12; E8, E9; M10-5, M10-8.
Check: T7, T12.

**Step 8: Resolved hand-off and locked state** (S)
Do: choosing Resolved changes the button to "Continue to resolve" and passes control to Module 11 (this module never resolves by itself). While Resolved, controls are replaced by the Resolved step, "Status and severity are locked while resolved. Reopen to change them.", and the Commander-only "Reopen incident" button owned by Module 11.
Uses: SPEC 5 Flows A5, G, 8 rules 3, 13; E26.
Check: T10, T11 (complete once Module 11 exists).

**Step 9: Reserved severity advice button and phone layout** (S)
Do: leave a "Suggest severity" place in the severity panel (Commander and Responder per SPEC 3; hidden if skills absent). Choice always stands; no repeated prompting. Phone: one column, step indicator may show "Step 2 of 4", panels as full-width sheets with large choices.
Uses: SPEC 6 phone, 8 rule 9; M10-7, M10-9, E39.
Check: T13 (once Module 16 exists), T15.

## 4. What this module must expose to others
- Current status, current severity and highest severity reached, for the Dashboard order and cards (04), header (06), write-up (12) and skills (16-20).
- A trigger to the update prompt in Module 08 after every change.
- The hand-off to Module 11 when Resolved is chosen, and a way for Module 11 to set status on resolve and reopen.
- Severity labels and colours shown in one consistent way wherever they appear.
- A reserved place for "Suggest severity".

## 5. Test plan

| After step | Run | Pass means |
|---|---|---|
| 1 | T6, T14 | Viewer sees colour plus label and step indicator |
| 2 | T1, T4 | SEV3 to SEV2 logged with name; three entries and "Highest so far" after SEV3 to SEV1 to SEV2 |
| 3 | T2, T9 | Forward change logged with reason; non-incident Commander allowed |
| 4 | T3 | Backward move allowed and logged as moved back |
| 5 | T5, T6 | Responder and Viewer cannot change, forced attempts refused |
| 6 | T8 | Prompt appears, Skip leaves nothing required |
| 7 | T7, T12 | Other screen updates live; last save wins, both logged |
| 8 | T10, T11 | Locked on Resolved; Resolved goes through Module 11 check |
| 9 | T13, T15 | Advisor's suggestion never overrides; phone panels complete in one column |
| End | All T1-T15 | Every SPEC "Done when" box can be ticked |

## 6. Risks and watch-outs
- Stale buttons are the main hazard. Controls must read the live value at the moment of saving, not when the panel opened.
- The "Reopen" and "Resolve" flows live in Module 11; keep this module from duplicating their checks.
- Skipping steps and reasons on severity are proposals (SPEC open points 1-2). Keep both simple to switch.
- Highest severity must never fall, even if a change is later corrected. Store it as its own value, tested against T4.
- Severity colour must always sit beside the text label, including in compact places such as cards and chips.
- The prompt depends on Module 08, built earlier; test with a stand-in if its prompt is missing.

## 7. Cut line
Drop first: 1) "Highest so far" display (proposed; keep recording it); 2) reason on severity changes (proposed, keep reason on status); 3) "Suggest severity" place (Module 16); 4) compact phone indicator. Never drop: status step indicator, severity with label and colour, Commander-only changes with refusal, backward moves, every change logged with names, live updates, skippable update prompt, highest severity recorded.

## 8. Progress tracker
- [ ] Step 1: Show severity and status
- [ ] Step 2: Change severity
- [ ] Step 3: Change status forward
- [ ] Step 4: Move status backward
- [ ] Step 5: Permissions and refusal
- [ ] Step 6: Prompt for a short update
- [ ] Step 7: Live updates, stale panels and failures
- [ ] Step 8: Resolved hand-off and locked state
- [ ] Step 9: Reserved severity advice button and phone layout
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
