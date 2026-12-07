# Task list: Module 07, What's Broken

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 61 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M07-01** Confirm Module 01 is done: six systems with owner team and on-call name and contact, plus sample incidents with their systems, impact and notes. _Refs: Module 01._ _Done when: Payments and Database/Storage have an owner team and on-call contact in the sample data._
- [ ] **M07-02** Confirm Module 02 is done: the "may this person do this?" check. _Refs: Module 02._ _Done when: Arjun, Meera and Neha give different answers._
- [ ] **M07-03** Confirm Module 03 is done: timeline entries and the edit, withdraw and "Show original" display. _Refs: Module 03, FR-50, FR-51._ _Done when: a test edit and a test withdraw both display correctly._
- [ ] **M07-04** Confirm Module 06 is done: the incident page has a place for this section and the Resolved state. _Refs: Module 06._ _Done when: an empty "What's broken" frame shows on the page._
- [ ] **M07-05** Confirm Module 05 is available: it supplies the first systems and impact from the declare form. _Refs: Module 05, A4._ _Done when: a newly declared incident arrives with its systems and impact filled in._
- [ ] **M07-06** Confirm Module 13 is available or stubbed: "Not sent" handling, double-click protection and live refresh. _Refs: Module 13._ _Done when: the team knows which of these exist and which are stand-ins._
- [ ] **M07-07** Confirm D5 (who edits or withdraws notes). Default: any Commander or Responder. _Refs: D5, E15._ _Done when: the default is accepted or another answer is written down._
- [ ] **M07-08** Confirm D1 (Resolved). Default: existing notes may still be edited and withdrawn after resolving; systems and the add-note box stay locked. _Refs: D1, A7._ _Done when: the choice is written down and applied in one place._
- [ ] **M07-09** Confirm D2 (withdrawn notes with sensitive text). Default: the original is viewable by Commanders only; others see "withdrawn". _Refs: D2, FR-50._ _Done when: the default is accepted or another answer is written down._
- [ ] **M07-10** Raise question: under D1, do customer impact and the add-note box stay locked after resolving? Default: both locked, because D1 lists only notes, updates and actions as editable. _Refs: D1, A7, SPEC rule 13._ _Done when: the user's answer is recorded under Open points._
- [ ] **M07-11** Raise question: confirm SPEC open points 2 to 4 (blocking removal of the last system, newest-first notes, 300 and 2000 character limits). _Refs: SPEC Open points 2-4._ _Done when: each answer is recorded under Open points._

## B. Build tasks

### Step 1: Read-only section with sample data

- [ ] **M07-12** Show each affected system with "Owner: [team]" and "On call: [name], [contact]". _Refs: FR-21, SPEC Flow A._ _Done when: Payments and Database/Storage show owner and on-call on Checkout._
- [ ] **M07-13** Show customer impact text, or "No customer impact recorded yet." _Refs: FR-23, M07-7._ _Done when: both states display._
- [ ] **M07-14** Show internal notes newest first, each with author, how long ago (exact time on hover) and the empty state "No notes yet. Add what you find as you investigate." _Refs: FR-24, SPEC rule 7._ _Done when: sample notes list correctly._
- [ ] **M07-15** Give the notes area its own heading, the sub-line "For the response team. Notes are not updates and are not sent anywhere.", and a distinct look from Updates. _Refs: FR-26._ _Done when: a reviewer can tell notes from updates at a glance._

### Step 2: Add a note

- [ ] **M07-16** Show the note box to Commander and Responder only, with the placeholder, a character counter and "Don't paste passwords or customer personal data" directly beneath it. _Refs: FR-24, E40._ _Done when: the reminder is visible under the box and Viewers see no box._
- [ ] **M07-17** Make "Add note" put the note at the top with name and time and write a timeline entry; empty or whitespace-only text shows "Please write something first." _Refs: FR-24, SPEC rules 7-8._ _Done when: a note appears and an empty one is blocked._

### Step 3: Add and remove affected systems

- [ ] **M07-18** Add "Add system" for Commanders listing only systems not yet affected; when none are left show "All systems are already listed."; log each add. _Refs: FR-22, A4._ _Done when: Notifications can be added and shows on the timeline._
- [ ] **M07-19** Add "Remove" with no confirmation and log each removal. _Refs: FR-22._ _Done when: Notifications can be removed and shows on the timeline._
- [ ] **M07-20** Block removing the last system: disable "Remove" with "An incident needs at least one affected system." and refuse a forced attempt. Keep the message easy to change. _Refs: A4, M07-1._ _Done when: the last system cannot be removed by any route._
- [ ] **M07-21** Hide Add and Remove from non-Commanders and refuse forced attempts with "Only a Commander can add or remove affected systems." _Refs: FR-4, M07-3._ _Done when: a forced attempt by Meera is refused._

### Step 4: Edit customer impact

- [ ] **M07-22** Add "Edit impact" and "Save impact" for Commander and Responder, with counter and placeholder; the text may be emptied. _Refs: FR-23, M07-7._ _Done when: Meera can edit and can clear the text._
- [ ] **M07-23** Show "edited by [name] at [time]" and record old and new wording on the timeline. _Refs: FR-23, SPEC rule 5._ _Done when: the timeline shows the change with earlier wording viewable._

### Step 5: Correct a note

- [ ] **M07-24** Add "Edit" on any note (per D5) with "Save", showing "edited by [name] at [time]" and "Show original" / "Hide original"; timeline names editor and original author. _Refs: E15, FR-51._ _Done when: a typo fix shows the marker and the original is readable._

### Step 6: Withdraw a note

- [ ] **M07-25** Add "Withdraw" with the confirmation "Withdraw this note? It will stay visible, struck through." and an optional reason; the note shows struck through with "withdrawn by [name] at [time]" and a timeline entry. _Refs: E15, FR-50._ _Done when: a withdrawn note stays visible, struck through._
- [ ] **M07-26** Keep "Show original" working on withdrawn notes per D2 (Commanders only by default) and block editing of withdrawn notes. _Refs: D2, SPEC rule 10._ _Done when: a Commander can read the original and a Responder sees "withdrawn" only._

### Step 7: Reliable saving and live refresh

- [ ] **M07-27** Show "Not sent. Your text is still here." for a failed note and "Not saved. Your text is still here." for a failed impact save, keeping the typed text. _Refs: E21, M07-4._ _Done when: both messages show and nothing typed is lost._
- [ ] **M07-28** Make a double-click on "Add note" create one note. _Refs: E4, M07-6._ _Done when: exactly one note exists._
- [ ] **M07-29** Show changes by others without refresh, and never leave Add or Remove offered when no longer valid. _Refs: E9, SPEC rule 14._ _Done when: a second window updates by itself._
- [ ] **M07-30** Make simultaneous impact edits follow last save wins, with both logged. _Refs: E8, M07-2._ _Done when: both edits are on the timeline._

### Step 8: Resolved and forced-attempt behaviour

- [ ] **M07-31** While Resolved, show "This incident is resolved. Reopen it to add or change information." and remove edit controls as set by D1. _Refs: A7, D1, SPEC rule 13._ _Done when: the resolved sample matches the confirmed D1 choice._
- [ ] **M07-32** Refuse forced attempts by Viewers and Responders with friendly messages. _Refs: FR-4, E32._ _Done when: no forced attempt changes anything._

### Step 9: Reserved assistant buttons and phone layout

- [ ] **M07-33** Reserve places for "Seen this before?", "Need ideas?", "Suggest wording" and "Tidy note" for Commander and Responder only; absent when Module 17 is absent. _Refs: SK05, SK06, SK07, SK08._ _Done when: the page works with no skills present._
- [ ] **M07-34** Build the phone layout: one column, stacked system cards, full-width note box with a large "Add note", tappable contacts. _Refs: E39._ _Done when: nothing scrolls sideways on a phone-size window._

## C. Test tasks

**After Step 1**
- [ ] **M07-35** Run T1: open What's broken on Checkout as anyone. _Refs: T1, FR-21._ _Done when: Payments and Database/Storage show owner team and on-call contact._
- [ ] **M07-36** Run T10 (view part): sign in as Neha. _Refs: T10, FR-4, E32._ _Done when: she sees systems, impact and notes with no edit controls._

**After Step 2**
- [ ] **M07-37** Run T6: Karan adds a note. _Refs: T6, FR-24._ _Done when: it shows his name and time and is separate from Updates._
- [ ] **M07-38** Run T9: look under the note box. _Refs: T9, E40._ _Done when: "Don't paste passwords or customer personal data" is visible._

**After Step 3**
- [ ] **M07-39** Run T2: Arjun adds Notifications then removes it. _Refs: T2, FR-22, A4._ _Done when: both steps show on the timeline._
- [ ] **M07-40** Run T3: with only Payments left, Arjun tries to remove it. _Refs: T3, FR-22, A4._ _Done when: it is blocked with "An incident needs at least one affected system."_
- [ ] **M07-41** Run T4: as Meera look for Add system and Remove, then force them. _Refs: T4, FR-22, FR-4._ _Done when: no controls show and the forced attempt is refused._

**After Step 4**
- [ ] **M07-42** Run T5: Meera edits customer impact. _Refs: T5, FR-23._ _Done when: the new text shows "edited by Meera at [time]" and the timeline logs it._

**After Step 5**
- [ ] **M07-43** Run T8: Meera corrects a typo in a note. _Refs: T8, E15, FR-51._ _Done when: "edited by Meera at [time]" shows and the original is viewable._

**After Step 6**
- [ ] **M07-44** Run T7: Karan withdraws a wrong note and confirms. _Refs: T7, E15, FR-50._ _Done when: it stays visible, struck through with who and when, and "Show original" reveals the text._

**After Step 7**
- [ ] **M07-45** Run T11: Meera and Karan edit impact at the same time. _Refs: T11, E8._ _Done when: last save wins and both edits are logged._
- [ ] **M07-46** Run T12: drop the connection while adding a note. _Refs: T12, E21._ _Done when: "Not sent. Your text is still here." shows and the text remains._

**After Step 8**
- [ ] **M07-47** Run T13: open the resolved incident and try to change notes, impact and systems (and repeat T10 and T4 forced attempts). Pass follows the confirmed D1 choice; the SPEC wording of T13 is to be reworded by the caller. _Refs: T13, A7, D1._ _Done when: results match the confirmed D1 choice and forced attempts are refused._

**After Step 9**
- [ ] **M07-48** Run T14: use a phone-size window. _Refs: T14, E39._ _Done when: the section is one column and readable without sideways scrolling._

## D. Wrap-up tasks

- [ ] **M07-49** Tick: Payments and Database show owner team and on-call contact. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-50** Tick: Commander adds Notifications then removes it; timeline logs both. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-51** Tick: Responder edits customer impact; edit is logged. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-52** Tick: A note shows author and time; a withdrawn note stays visible, struck through. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-53** Tick: Removing the last affected system is blocked with a plain explanation. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-54** Tick: The reminder "Don't paste passwords or customer personal data" shows near the note box. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-55** Tick: Notes and Updates are visibly separate. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M07-56** Hand-off check: the current affected systems (with owner team and on-call) are readable by Updates and "Copy update", Dashboard cards, write-up pre-fill and skills. _Refs: PLAN section 4._ _Done when: Module 08 can list them in copied text._
- [ ] **M07-57** Hand-off check: customer impact and notes (with edited and withdrawn states) are readable by the write-up and skills, and notes never reach "Copy update" text. _Refs: PLAN section 4._ _Done when: a copied update contains no note text._
- [ ] **M07-58** Hand-off check: assistant button places are reserved for Module 17. _Refs: PLAN section 4._ _Done when: the four places exist and nothing breaks without them._
- [ ] **M07-59** Hand-off check: every change in this section writes a timeline entry. _Refs: PLAN section 4._ _Done when: system add, remove, impact edit, note add, edit and withdraw all appear on the timeline._
- [ ] **M07-60** Record any new questions under "Open points" in SPEC.md. _Refs: CLAUDE.md._ _Done when: every new question is written down or "none" is confirmed._
- [ ] **M07-61** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: CLAUDE.md._ _Done when: all three show Done and the PLAN progress tracker is ticked._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 11 |
| B. Build tasks | 23 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 13 |
| **Total** | **61** |

**Blocked / waiting:** none at the start. Step 8 follows the D1 answer (default applies if the user does not decide otherwise).

**Notes:** The PLAN has no "needs technology decision" step. The task count is above the usual range because every test, done-when item and hand-off has its own task. Cut line if short of effort: M07-34 beyond one column, M07-27 lost-connection message for notes, then extra reminder wording.
