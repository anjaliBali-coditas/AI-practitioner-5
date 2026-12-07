# Task list: Module 08, Updates & Communication

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 69 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M08-01** Confirm Module 01 is done: sample updates on both incidents, with status and severity at posting. _Refs: Module 01._ _Done when: each sample update shows its status and severity snapshot._
- [ ] **M08-02** Confirm Module 02 is done: the "may this person do this?" check. _Refs: Module 02._ _Done when: Meera, Arjun and Neha give different answers._
- [ ] **M08-03** Confirm Module 03 is done: timeline entries and the edit, withdraw and "Show original" display. _Refs: Module 03, FR-50, FR-51._ _Done when: a test edit and withdraw both display correctly._
- [ ] **M08-04** Confirm Module 06 is done: the incident page has an Updates place, a header slot for the latest update and a banner area. _Refs: Module 06._ _Done when: an empty Updates frame and header slot show on the page._
- [ ] **M08-05** Confirm Module 07 is available for affected systems (used in copied text) and Module 06 for the current Commander. _Refs: Module 07, Module 06._ _Done when: both values can be read for Checkout._
- [ ] **M08-06** Confirm Module 13 is available or stubbed: "Not sent", double-click protection and live refresh. _Refs: Module 13._ _Done when: the team knows which exist and which are stand-ins._
- [ ] **M08-07** Confirm D5 (who edits or withdraws updates). Default: any Commander or Responder. _Refs: D5, E15._ _Done when: the default is accepted or another answer is written down._
- [ ] **M08-08** Confirm D1 (Resolved). Default: existing updates may still be edited and withdrawn after resolving; new updates stay locked; copying always works. _Refs: D1, A7._ _Done when: the choice is written down and applied in one place._
- [ ] **M08-09** Confirm D2 (withdrawn text). Default: the original is viewable by Commanders only; others see "withdrawn". _Refs: D2, FR-50._ _Done when: the default is accepted or another answer is written down._
- [ ] **M08-10** Confirm D9 (customer-facing drafts). Default: copy-only, may also be posted as an update. This module only needs to accept the "assistant-drafted" tag. _Refs: D9, SK09._ _Done when: the default is accepted or another answer is written down._
- [ ] **M08-11** Confirm D12 (update reminder window). It is used by the reminder skill in Module 18 only; no work here. _Refs: D12, SK12._ _Done when: the team knows no value is needed in this module._
- [ ] **M08-12** Raise question: how does the final announcement on a Resolved incident work? Default: it is posted as the final update while resolving, and afterwards it can only be copied. _Refs: SPEC Open point 1, A7._ _Done when: the user's answer is recorded under Open points._
- [ ] **M08-13** Raise question: confirm SPEC open points 3 to 5 (colour dots for SEV2 to SEV4 in copied text, current values for Affected and Commander in copied text, Responders may set the next-update time). _Refs: SPEC Open points 3-5._ _Done when: each answer is recorded under Open points._

## B. Build tasks

### Step 1: Updates list, read-only

- [ ] **M08-14** Show updates newest first, each with author, how long ago (exact time and zone on hover), the status and severity chip as at posting, the text, and "No updates yet." when empty. _Refs: FR-25, SPEC rules 2-3._ _Done when: sample updates list in the right order with chips._
- [ ] **M08-15** Give the section its heading and sub-line so it is clearly separate from internal notes, and make the header "latest update" use the newest update that is not withdrawn. _Refs: FR-26, SPEC rule 3._ _Done when: Updates and notes look different and the header shows the right update._

### Step 2: Post an update

- [ ] **M08-16** Show the update box to Commander and Responder only, with placeholder, counter and "Don't paste passwords or customer personal data". _Refs: E40, SPEC rule 12._ _Done when: the reminder shows by the box and Viewers see no box._
- [ ] **M08-17** Make "Post update" store author, time, status and severity at posting (never changed later) and write a timeline entry; empty text shows "Please write something first." _Refs: FR-25, SPEC rules 2, 8._ _Done when: Meera's update shows her name, time and "SEV1 · Critical · Identified"._
- [ ] **M08-18** Accept an optional "assistant-drafted" tag and show it on the update and in the timeline entry. _Refs: D9, SPEC Information used._ _Done when: a tagged update shows the tag and the author is still the person._
- [ ] **M08-19** Hide the box from Viewers and refuse a forced post with "Only a Commander or Responder can post updates." _Refs: FR-4, M08-1._ _Done when: a forced post by Neha is refused._

### Step 3: Copy update

- [ ] **M08-20** Build the ready-to-paste message: severity marker plus [SEVn] text, title and status at posting, update line with time, next-update line or "Next update time not set.", then Affected and Commander. _Refs: FR-27, E16, SPEC Flow B._ _Done when: the message matches the SPEC layout for a Checkout update._
- [ ] **M08-21** Add "Copy update" to every non-withdrawn update for every role, show "Copied. Ready to paste.", and if copying is not possible show a select-and-copy box. _Refs: FR-27, E16, SPEC rules 4-5, 7._ _Done when: Neha can copy and a withdrawn update has no Copy._
- [ ] **M08-22** Show times in the viewer's local time with the zone, "Commander: none yet" when vacant, and build the text only from updates, systems and Commander (never notes). _Refs: E19, M08-4, M08-5._ _Done when: a vacant-Commander copy and a different-zone copy both read correctly._

### Step 4: Next update due and overdue marker

- [ ] **M08-23** Add the "next update due" line with "Set next update time" (quick choices as listed in the SPEC, or a chosen time), "Clear", and timeline entries for set and clear. _Refs: FR-28, SPEC Flow D._ _Done when: setting and clearing both show on the timeline._
- [ ] **M08-24** Apply the time rules: the post form accepts future times only ("Please pick a time in the future."), the stand-alone setter allows past times, and posting clears the due time unless a new one is set. _Refs: SPEC rule 9._ _Done when: each rule behaves as written._
- [ ] **M08-25** Show "Update overdue" with an icon, text and how long it is overdue; end it when an update is posted, the time moves to the future or is cleared, or the incident is Resolved. Keep one rule for it. _Refs: FR-28, E17, SPEC rule 10._ _Done when: each ending condition removes the marker._
- [ ] **M08-26** Expose the marker and the due time for the incident header and the Dashboard card. _Refs: E17, Modules 04 and 06._ _Done when: both places show the marker for an overdue incident._

### Step 5: Edit and withdraw an update

- [ ] **M08-27** Add "Edit" with "Save", showing "edited by [name] at [time]" and "Show original"; the status and severity chips stay as at posting; write a timeline entry. _Refs: FR-51, E15, M08-2._ _Done when: an edited update keeps its original chips and text viewable._
- [ ] **M08-28** Add "Withdraw" with the confirmation "Withdraw this update? It will stay visible, struck through." and optional reason; struck through with who and when; Copy and Edit disabled; write a timeline entry. _Refs: FR-50, E15._ _Done when: a withdrawn update stays visible and cannot be copied or edited._
- [ ] **M08-29** Keep the original of a withdrawn update readable per D2. _Refs: D2._ _Done when: a Commander can read it and others see "withdrawn"._

### Step 6: Prompt after a status or severity change

- [ ] **M08-30** Build the reusable prompt "Status is now [status]. Add a short update?" (and the severity version) with a text box, "Post update" and "Skip"; posting makes a normal update with the new snapshot; skipping changes nothing and the prompt does not return. _Refs: FR-29, A9, M08-7._ _Done when: post and skip each work._
- [ ] **M08-31** Add a temporary test control that triggers the prompt until Module 10 exists. _Refs: PLAN Step 6._ _Done when: the prompt can be opened from the control._
- [ ] **M08-32** Remove the temporary test control once Module 10 calls the prompt. _Refs: PLAN risks._ _Done when: no test control remains._ _Blocked by: Module 10._

### Step 7: Reliable posting

- [ ] **M08-33** Show "Not sent. Your text is still here." when a post fails and keep the text in the box. _Refs: E21._ _Done when: the message shows and the text remains._
- [ ] **M08-34** Make a double-click on "Post update" create one update. _Refs: E4._ _Done when: exactly one update exists._
- [ ] **M08-35** Keep two updates posted at the same moment in correct time order, and refresh the list live. _Refs: M08-3, Module 13._ _Done when: both show in order and a second window updates without reload._

### Step 8: Resolved behaviour

- [ ] **M08-36** On a Resolved incident replace the box with "This incident is resolved. Updates are closed. You can still copy any update." Copying works; existing updates stay editable and withdrawable under the D1 default. _Refs: A7, D1._ _Done when: the resolved sample shows the line and Copy still works._
- [ ] **M08-37** Leave a place for Module 11 to open the box for a final update before resolving. _Refs: M08-6, SPEC Open point 1._ _Done when: the place exists and Module 11 can use it._

### Step 9: Reserved buttons and phone layout

- [ ] **M08-38** Reserve "Draft update" and "Check update" places, hidden if skills are absent. _Refs: SK09, SK10._ _Done when: the page works with no skills present._
- [ ] **M08-39** Build the phone layout: one column, full-width box and "Post update", full-width "Copy update", chips that wrap. _Refs: E39._ _Done when: posting and copying work on a phone-size window with no sideways scrolling._

## C. Test tasks

**After Step 1**
- [ ] **M08-40** Run T2: view three updates and several notes. _Refs: T2, FR-26._ _Done when: updates list newest first and notes sit in a separate area._

**After Step 2**
- [ ] **M08-41** Run T1: Meera posts an update. _Refs: T1, FR-25._ _Done when: it shows her name, time, and status and severity at that moment, and the timeline logs it._
- [ ] **M08-42** Run T4: as Neha look for the box and Post button, then force a post. _Refs: T4, FR-27, G6._ _Done when: no box shows and the forced post is refused (Copy is checked after Step 3)._
- [ ] **M08-43** Run T12: look at the update box. _Refs: T12, E40._ _Done when: the password reminder is visible._

**After Step 3**
- [ ] **M08-44** Run T3: anyone presses "Copy update" on a Checkout update, and Neha does the same. _Refs: T3, FR-27, E16._ _Done when: the pasted text holds the headline with severity, the update line with times, and the Affected and Commander line; Copy works for Viewer._
- [ ] **M08-45** Run T15: copy as a viewer in another time zone. _Refs: T15, FR-27, E19._ _Done when: the time is in their local time with the zone shown._

**After Step 4**
- [ ] **M08-46** Run T5: Meera sets next update due in the past. _Refs: T5, FR-28, E17._ _Done when: "Update overdue" shows on the incident header and on the Dashboard card._
- [ ] **M08-47** Run T6: post an update on the overdue incident. _Refs: T6, E17._ _Done when: the marker disappears._

**After Step 5**
- [ ] **M08-48** Run T10: Meera withdraws a wrong update. _Refs: T10, E15, FR-50._ _Done when: it stays visible, struck through with who and when, and the original is readable._
- [ ] **M08-49** Run T11: edit an update. _Refs: T11, FR-51._ _Done when: "edited by [name] at [time]" shows and the status and severity snapshot is unchanged._

**After Step 6**
- [ ] **M08-50** Run T7 using the temporary test control: open the prompt, post once and skip once. _Refs: T7, FR-29, A9._ _Done when: prompt, post and skip each work and skip forces nothing._
- [ ] **M08-51** Re-run T7 with a real status change by Arjun. _Refs: T7, FR-29, A9._ _Done when: the prompt appears after the change and "Skip" leaves the change standing._ _Blocked by: Module 10 (stand-in: M08-50 with the test control)._

**After Step 7**
- [ ] **M08-52** Run T8: drop the connection, then press "Post update". _Refs: T8, E21._ _Done when: "Not sent. Your text is still here." shows and the text remains._
- [ ] **M08-53** Run T9: double-click "Post update". _Refs: T9, E4._ _Done when: exactly one update exists._

**After Step 8**
- [ ] **M08-54** Run T13: open the resolved incident. Pass follows the confirmed D1 choice; the SPEC wording of T13 is to be reworded by the caller. _Refs: T13, A7, D1._ _Done when: posting is locked and copying still works._

**After Step 9**
- [ ] **M08-55** Run T14: use a phone-size window. _Refs: T14, E39._ _Done when: posting and copying work in one column without sideways scrolling._

## D. Wrap-up tasks

- [ ] **M08-56** Tick: Meera posts an update; it shows her name, time, status and severity at that moment. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-57** Tick: Copy update produces the layout in FR-27 for every role including Viewer. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-58** Tick: Setting "next update due" in the past shows the overdue marker. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-59** Tick: Changing status prompts for an update but can be skipped. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._ _Blocked by: M08-51._
- [ ] **M08-60** Tick: Updates and notes are visibly separate. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-61** Tick: A failed post shows "Not sent" and keeps the text. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-62** Tick: Withdrawn and edited updates keep their original text viewable. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M08-63** Hand-off check: the latest non-withdrawn update (text, author, time) is readable by the header and the Dashboard card. _Refs: PLAN section 4._ _Done when: both show the same update._
- [ ] **M08-64** Hand-off check: the "Update overdue" marker and next-update-due time are readable by Modules 04 and 06 and the reminder skill. _Refs: PLAN section 4._ _Done when: each place reads one shared rule._
- [ ] **M08-65** Hand-off check: the "add a short update?" prompt can be called by Module 10, and the update box can be opened by Module 11 for a final update. _Refs: PLAN section 4._ _Done when: both entry points are documented for those modules._
- [ ] **M08-66** Hand-off check: the ready-to-paste text builder can be used by the skills. _Refs: PLAN section 4._ _Done when: another module can ask for the copy text of an update._
- [ ] **M08-67** Hand-off check: all updates with status and severity snapshots, edits and withdrawals are readable by the write-up and skills. _Refs: PLAN section 4._ _Done when: the write-up can read each part._
- [ ] **M08-68** Record any new questions under "Open points" in SPEC.md. _Refs: CLAUDE.md._ _Done when: every new question is written down or "none" is confirmed._
- [ ] **M08-69** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: CLAUDE.md._ _Done when: all three show Done and the PLAN progress tracker is ticked._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 13 |
| B. Build tasks | 26 |
| C. Test tasks | 16 |
| D. Wrap-up tasks | 14 |
| **Total** | **69** |

**Blocked / waiting:**
- M08-32 waits for Module 10 (remove the temporary test control).
- M08-51 waits for Module 10 (stand-in: M08-50 using the temporary test control).
- M08-59 waits for M08-51.

**Notes:** The PLAN has no "needs technology decision" step. The task count is above the usual range because every test, done-when item and hand-off has its own task. Cut line if short of effort: assistant button places (M08-38), then overdue marker and setter (M08-23 to M08-26), then the select-and-copy box and lost-connection polish.
