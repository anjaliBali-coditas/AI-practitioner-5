# Plan: Module 08, Updates & Communication

| | |
|---|---|
| **Phase** | 4 |
| **Effort** | L |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Commanders and Responders post timestamped updates that keep the status and severity true at that moment, and anyone, including Viewers, can copy any update as a ready-to-paste message. The app shows when the next update is due and marks it overdue; it offers a skippable "add a short update?" prompt after status or severity changes. Nothing is ever sent by the app.

## 2. Before you start
- [ ] Module 01 done: sample updates on both incidents (with status and severity at posting).
- [ ] Module 02 done: role check.
- [ ] Module 03 done: timeline entries, edit and withdraw display.
- [ ] Module 06 done: incident page with an Updates place, header latest-update slot and banner area.
- [ ] Module 07 available: affected systems (used in copied text). Module 06: current Commander.
- [ ] Module 13 available (or stubbed): "Not sent", double-click protection, live refresh.
- Open decisions:
  - D5 (who edits or withdraws updates): default any Commander or Responder. Applies to Step 5.
  - D1 (Resolved): default allows editing and withdrawing existing updates after resolving; posting new updates stays locked and copying always works. Changes Step 8 and test T13 (to be reworded by the caller). See Risks on the final update.
  - D2 (withdrawn sensitive text): default original viewable to Commanders only after withdrawal; others see "withdrawn". Changes Step 5.
  - D9 (customer-facing drafts): default copy-only, may also be posted in-app as an update. This module only needs to accept the "assistant-drafted" tag (Step 2).
  - D12 (update reminder window): used by the reminder skill in Module 18, not here.
- Needed wording: SPEC section 7, the copy layout in SPEC 5 Flow B, sample update text.

## 3. Build steps

**Step 1: Updates list, read-only** (S)
Do: show updates newest first with author, "x min ago" (exact time and zone on hover), chip for status and severity at posting, text, and "No updates yet." empty state. Section heading and sub-line make it clearly separate from internal notes. Header "latest update" uses the newest non-withdrawn update.
Uses: SPEC 6, 8 rules 2-3; FR-26.
Check: T2 (newest first, notes separate).

**Step 2: Post an update** (M)
Do: box for Commander and Responder only, counter, sensitive reminder, "Post update". Store author, time, status and severity at posting (never changed later). Empty text gives "Please write something first." Timeline entry written. Accept an optional "assistant-drafted" tag. Refuse Viewers even if forced.
Uses: SPEC 5 Flow A, 8 rules 1-2, 12; FR-25; E40.
Check: T1, T4 (post refused for Viewer), T12.

**Step 3: Copy update** (M)
Do: "Copy update" on each non-withdrawn update, for every role. Build the message in the SPEC layout: severity marker plus [SEVn] text, title and status at posting, update time in the viewer's local time with zone, next-update line or "Next update time not set.", Affected systems, Commander or "Commander: none yet". Show "Copied. Ready to paste."; if copying is not possible, show a select-and-copy box.
Uses: SPEC 5 Flow B, 8 rules 4-6; FR-27; E16, E19; M08-4, M08-5.
Check: T3, T4 (Copy works for Viewer), T15.

**Step 4: Next update due and overdue marker** (M)
Do: "Set next update time" with quick choices and a chosen time; "Clear"; post form accepts future times only, the stand-alone setter allows past times; posting clears the due time unless a new one is set. "Update overdue by N min" with icon and text. Expose the marker for the header and Dashboard card; it ends on a new update, a future/cleared time, or Resolved. Timeline logs set and clear.
Uses: SPEC 5 Flow D, 8 rules 9-10; FR-28; E17.
Check: T5, T6.

**Step 5: Edit and withdraw an update** (M)
Do: "Edit" shows "edited by [name] at [time]" and "Show original"; status and severity chips stay as at posting. "Withdraw" with confirmation and optional reason, struck through with who and when; Copy and Edit disabled on withdrawn updates; original readable per D2. Timeline entries.
Uses: SPEC 5 Flows E, F, 8 rule 7; FR-50, FR-51; E15; M08-2.
Check: T10, T11.

**Step 6: Prompt after a status or severity change** (S)
Do: build a reusable "add a short update?" prompt (text box, "Post update", "Skip") that Module 10 calls with the new value. Posting creates a normal update with the new snapshot; skip changes nothing and does not return. Until Module 10 exists, trigger it from a temporary test control.
Uses: SPEC 5 Flow C, 8 rules 8, 14; FR-29; A9; M08-7.
Check: T7 fully once Module 10 exists; before that, prompt, post and skip each work from the test control.

**Step 7: Reliable posting** (S)
Do: failed post shows "Not sent. Your text is still here." and keeps the text; double-click posts once; two updates at the same moment both kept in time order; list refreshes live.
Uses: SPEC 8 rule 11; E4, E21; M08-3.
Check: T8, T9.

**Step 8: Resolved behaviour** (S)
Do: replace the box by the "Updates are closed. You can still copy any update." line (D1 default: existing updates stay editable and withdrawable); copying works; leave a place for Module 11 to open the box for a final update before resolving (M08-6).
Uses: SPEC 6 Resolved, 8 rule 13; A7.
Check: T13.

**Step 9: Reserved buttons and phone layout** (S)
Do: reserve "Draft update" and "Check update" places (hidden if skills absent; nothing breaks). Single column, full-width Post and Copy buttons, chips wrap.
Uses: SPEC 6 Phone-size screen; E39.
Check: T14.

## 4. What this module must expose to others
- Latest non-withdrawn update (text, author, time) for the header (06) and Dashboard card (04).
- "Update overdue" marker and next-update-due time for 04, 06 and the reminder skill.
- The "offer a short update" prompt for Module 10 to call, and the update box for Module 11's final-update step.
- Ready-to-paste copy text builder, for the skills.
- All updates with status and severity snapshots, edits and withdrawals for write-up (12) and skills.

## 5. Test plan

| After step | Run | Pass means |
|---|---|---|
| 1 | T2 | Updates newest first, notes separate |
| 2 | T1, T4, T12 | Snapshot correct; Viewer refused; reminder visible |
| 3 | T3, T4, T15 | Copy layout correct for every role; local time with zone |
| 4 | T5, T6 | Overdue shows on header and card, clears on new update |
| 5 | T10, T11 | Struck through with original readable; snapshot unchanged after edit |
| 6 | T7 (full after Module 10) | Prompt shows, skip changes nothing |
| 7 | T8, T9 | Text kept on failure; one update per double-click |
| 8 | T13 | Posting locked; copy still works |
| 9 | T14 | One column, usable |
| End | All T1-T15 | Every SPEC "Done when" box can be ticked |

## 6. Risks and watch-outs
- Copied text must never include notes or sensitive internal detail; build it only from updates plus systems and Commander.
- SPEC open point 1: a final announcement on a Resolved incident conflicts with the lock. Confirm the proposal (post as final update while resolving) before Step 8.
- Overdue logic crosses modules (card, header, skills). Keep a single rule for it and test each place.
- Time zones: copied times use the viewer's local time with zone; test with a different zone.
- Colour-dot markers for SEV2 to SEV4 are proposed; keep the [SEVn] text so copying never relies on the dot.
- The Module 10 prompt can only be fully tested after Module 10; keep a temporary trigger and remove it afterwards.

## 7. Cut line
Drop first: 1) assistant buttons places (Module 18 reserve, can wait); 2) "Update overdue" marker and next-update setter (Should, FR-28/E17); 3) select-and-copy fallback box; 4) lost-connection message polish (E21, Should). Never drop: posting with snapshots, Copy update for every role, edit and withdraw with originals, the skippable prompt after changes (FR-29), separation from notes, role refusal.

## 8. Progress tracker
- [ ] Step 1: Updates list, read-only
- [ ] Step 2: Post an update
- [ ] Step 3: Copy update
- [ ] Step 4: Next update due and overdue marker
- [ ] Step 5: Edit and withdraw an update
- [ ] Step 6: Prompt after status or severity change
- [ ] Step 7: Reliable posting
- [ ] Step 8: Resolved behaviour
- [ ] Step 9: Reserved buttons and phone layout
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
