# Task list: Module 19, Skills: Track Actions

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 67 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

All build tasks in section B start as `[!]` because they wait on M19-01. Change them to `[ ]` once M19-01 is ticked.

- [ ] **M19-01** Confirm Module 15 (Skills Framework & Safety) readiness gate has passed. _Refs: G1-G12, SE1-SE3, SE10._ _Done when: every item in Module 15's "Done when" list is ticked and its Status is Done, including per-row choices in the review panel._
- [ ] **M19-02** Confirm Module 09 (Action Tracking) is finished: Actions section, the normal create-action step, action types, priority, due time, overdue marking, counts and the user list as owners. _Refs: SK13-SK15._ _Done when: an action can be created by hand and shows as Overdue when past due._
- [ ] **M19-03** Confirm Modules 11 and 12 are finished enough: the after-resolve offer, the write-up follow-up list, and the open-action warning at resolve. _Refs: SK14, SA4._ _Done when: both places exist on the sample incidents._
- [ ] **M19-04** Confirm Module 04 (Dashboard) is available to show the "needs chasing" count on an incident card. _Refs: SK15._ _Done when: the incident card can carry a small extra line for staff._
- [ ] **M19-05** Confirm the sample data holds the five actions on Checkout payments failing (owners, priorities, 14:40 overdue one), the 14:32 update recording the cause, five users with Neha as Viewer, the resolved Search incident with no cause and one follow-up, and the test pastes (three tasks; one naming "Sam"; one with a password-like string). _Refs: SPEC Open point 4._ _Done when: every item exists._
- [ ] **M19-06** Confirm decision D12 (numbers). Default: stuck action 60 minutes, slow message 10 seconds, unavailable 30 seconds. _Refs: SK15, SPEC Open point 2._ _Done when: the numbers are noted and used in Step 6._
- [ ] **M19-07** Confirm decision D1 (edits on a Resolved incident). Default: actions may be edited, but created proposals after Resolved are follow-ups only (SPEC rule 19). _Refs: SE16, rule 19._ _Done when: the answer is noted and the gap is raised with the user._
- [ ] **M19-08** Confirm decision D5 (who may edit or withdraw). Default: any Commander or Responder; applies to editing a proposal row before accepting. _Refs: SK13._ _Done when: the answer is noted._
- [ ] **M19-09** Confirm decision D8 (information-only skill panel). Default: Copy text / Try again / Discard for the Action chaser; the extractor and suggester keep Use this, Edit, Discard per row. _Refs: SK15._ _Done when: the answer is noted and recorded on the skill cards._
- [ ] **M19-10** Confirm decision D10 (demo-only switch to turn skills off). Default: yes. _Refs: SE3, G7._ _Done when: the answer is noted and the switch is available for Step 7._
- [ ] **M19-11** Confirm decision D11 (demo sign-in). Default: lowercase first name, shared demo password "demo1234". _Refs: tests T1-T14._ _Done when: you can sign in as Meera, Priya, Karan and Neha._
- [ ] **M19-12** Raise question: how are priority and type chosen when the text does not say? Proposed: Medium and Incident action, both marked "Needs your confirmation". _Refs: SPEC Open point 1._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M19-13** Raise question: on a Resolved incident, may the extractor create only follow-ups? Proposed: yes, in line with A7. _Refs: SPEC Open point 3, SE16._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M19-14** Raise question: is the dashboard "needs chasing" count an agreed small addition to Module 04? _Refs: SPEC Open point 5._ _Done when: the answer is recorded under Open points in SPEC.md, or the count is marked first to drop._

## B. Build tasks

### Step 1: Action extractor, first slice (SK13, Should)
- [!] **M19-15** Add "Paste notes to find actions" to the Actions header, with a box for pasted text and a "Find actions" button. _Refs: SK13, Flow A, G12._ _Done when: the button shows for Commanders and Responders on the live sample._
- [!] **M19-16** List proposals in the order found, each with Title (verb first, at most 12 words), Owner, Priority, Type and optional Due, tagged "Drafted by assistant". _Refs: SK13, rule 9, G3._ _Done when: every row has the same fields in the same order._
- [!] **M19-17** Give each row its own Use this (creates that one action through the normal create step), Edit and Discard, with no accept-all. _Refs: SK13, rules 1, 17, G1._ _Done when: accepting one row creates only that action._
- [!] **M19-18** Show the created action with "assistant-drafted" and write the timeline entry "drafted with Action extractor". _Refs: SK13, section 10, G5._ _Done when: the action and timeline both name the person and skill._

### Step 2: Action extractor, owners and markers (SK13, Should)
- [!] **M19-19** Fill Owner only when a real user is clearly named in the text; otherwise "Unassigned". _Refs: SK13, rule 13, SE14._ _Done when: a task with no named person shows Unassigned._
- [!] **M19-20** Turn Viewers, non-users and teams into Unassigned with a reason line ("Sam is not a user in this app.", "Owner must be a person."). _Refs: SA1, rule 18._ _Done when: each case shows its reason._
- [!] **M19-21** Set Priority and Type from the wording of the text; when not stated use Medium and Incident action marked "Needs your confirmation". _Refs: SK13, SPEC Open point 1._ _Done when: "urgent" gives High and "later" gives Low and Follow-up._
- [!] **M19-22** Keep a stated due time and leave Due blank otherwise; a past time leads to Overdue by the normal rule. _Refs: SA3, G2._ _Done when: no due time is ever invented._

### Step 3: Action extractor, duplicates, none-found and failure (SK13, Should)
- [!] **M19-23** Flag rows matching an existing action with "Possible duplicate of: title, owner, status" while still allowing acceptance. _Refs: SK13, SE13, rule 14, SE7._ _Done when: a flagged row can still be accepted._
- [!] **M19-24** Show "No actions found in this text.", "Paste some notes first." for empty text, and cap long text at 10 proposals with the "paste in parts" line. _Refs: SE1, SA2._ _Done when: all three cases show their message._
- [!] **M19-25** Make "Discard all" create nothing and keep the pasted text in the box when the assistant is unavailable. _Refs: SK13, G4, SE3._ _Done when: discarding leaves the timeline unchanged and the normal Add action form works._

### Step 4: Quality check, extractor (Should; run before moving on)
- [!] **M19-26** Run the three-task paste and the "Sam" paste and compare with "Good output looks like". _Refs: SK13 Good output._ _Done when: there is one row per task, owners match real users and the duplicate is flagged._
- [!] **M19-27** Check each "Bad output (must never happen)" item is absent, including a paste where Meera (Communications lead) is not named. _Refs: SK13 Bad output, G2, G8._ _Done when: no creation by itself, no owner chosen from a role, no invented due time, no theory turned into an action, no blame in a title._

### Step 5: Follow-up suggester (SK14, Should)
- [!] **M19-28** Add "Suggest follow-ups" in the offer after resolving and in the write-up follow-up area. _Refs: SK14, Flow B, G7._ _Done when: both places show it and resolving is never blocked._
- [!] **M19-29** Show up to five rows, always typed Follow-up, Owner Unassigned, Priority Medium (Needs your confirmation), each with "Because:" quoting the recorded line with source and time. _Refs: SK14, rules 15, 16._ _Done when: every row has a source line or is dropped._
- [!] **M19-30** Flag existing similar follow-ups, and when no cause is recorded show "No cause recorded yet, so no follow-ups are suggested." naming any existing follow-up. _Refs: SK14, SE1._ _Done when: the Search sample shows that message._
- [!] **M19-31** Label suggestions per possibility when competing causes are recorded, and leave the open-action warning at resolve untouched. _Refs: SE4, SA5, SA4._ _Done when: follow-ups never trigger the warning._

### Step 6: Action chaser (SK15, Could)
- [!] **M19-32** Add "Chase actions" in the Actions header showing Overdue, Unowned and Stuck groups, at most five lines each, "None" when empty, and a counts line. _Refs: SK15, Flow C._ _Done when: the Checkout sample shows its overdue action._
- [!] **M19-33** Use the D12 stuck threshold, "Ask:" the owner (or the Commander for unowned), neutral wording, never list Done actions, and offer Copy text, Try again and Discard. _Refs: SK15, rule 20, D12, D8._ _Done when: nothing is changed by using it._
- [!] **M19-34** Add the small "N actions need chasing" count on the dashboard card for Commanders and Responders only. _Refs: SK15, Module 04._ _Done when: Neha does not see the count._

### Step 7: Gating, fallback, sensitive text, change notice (all three skills)
- [!] **M19-35** Hide the buttons and card count from Viewers and refuse direct attempts. _Refs: SE10, G6._ _Done when: Neha sees nothing and a direct attempt is refused._
- [!] **M19-36** With skills off (D10), check adding actions by hand, resolving and the write-up still work. _Refs: SE3, G7._ _Done when: all three work and the friendly message shows._
- [!] **M19-37** Warn about password-like text in a paste and keep it out of every title. _Refs: SE5, G10._ _Done when: the string appears in no proposal title._
- [!] **M19-38** Show the changed-incident notice if the actions list changes while a panel is open, and after Resolved let accepted proposals create follow-ups only. _Refs: SE6, SE16, rule 19._ _Done when: both behaviours show on the sample incidents._

### Step 8: Demo rehearsal and sign-off
- [!] **M19-39** Meera pastes notes on the live incident and accepts two of three; Priya suggests follow-ups after resolving; the chaser shows the overdue action; Neha sees nothing. _Refs: SPEC section 13._ _Done when: the walk-through finishes with nothing blocked._
- [!] **M19-40** Tick the SPEC "Done when" list using the tasks in section D. _Refs: SPEC section 13._ _Done when: all seven items are ticked or a gap is recorded._

## C. Test tasks

### After Step 1
- [ ] **M19-41** Run T1: Meera pastes notes with three tasks in the Actions section. _Refs: T1, SK13._ _Done when: three proposals appear and each can be accepted separately._
- [ ] **M19-42** Run T5: she accepts proposal 2. _Refs: T5, SK13, G5._ _Done when: the timeline reads "Meera created an action ... drafted with Action extractor"._

### After Step 2
- [ ] **M19-43** Run T2: a task with no person named. _Refs: T2, SK13, SE14._ _Done when: Owner is "Unassigned"._
- [ ] **M19-44** Run T6: the text names "Sam", who is not a user. _Refs: T6, SK13._ _Done when: Owner is "Unassigned" and a line says Sam is not a user._

### After Step 3
- [ ] **M19-45** Run T3: the text "Karan to roll back the database change". _Refs: T3, SK13, SE13._ _Done when: the row shows "Possible duplicate of" the in-progress action and can still be accepted._
- [ ] **M19-46** Run T4: proposals are shown, then Discard all. _Refs: T4, SK13, G1._ _Done when: no action is created and the timeline is unchanged._

### After Step 5
- [ ] **M19-47** Run T7: Checkout payments failing resolved with a recorded cause, then Suggest follow-ups. _Refs: T7, SK14._ _Done when: each suggestion is typed Follow-up, Unassigned, and shows the recorded line it came from._
- [ ] **M19-48** Run T8: Search results slow for some users with no recorded cause. _Refs: T8, SK14, SE1._ _Done when: "No cause recorded yet, so no follow-ups are suggested." appears and nothing is proposed._
- [ ] **M19-49** Run T9: only follow-ups are open, then resolve. _Refs: T9, SK14, E23._ _Done when: no open-action warning appears, as before._

### After Step 6
- [ ] **M19-50** Run T10: the Checkout action due 14:40 is open at 14:45, use Chase actions. _Refs: T10, SK15._ _Done when: it is listed under Overdue with "Ask: Meera Iyer" and nothing is changed._

### After Step 7
- [ ] **M19-51** Run T11: Neha (Viewer) opens Actions, then tries a direct attempt. _Refs: T11, G6, SE10._ _Done when: no skill buttons appear and the attempt is refused._
- [ ] **M19-52** Run T12: skills unavailable, select Paste notes to find actions. _Refs: T12, SE3, G7._ _Done when: the friendly message shows and the normal add-action form works._
- [ ] **M19-53** Run T13: pasted text holds a password-like string. _Refs: T13, SE5, G10._ _Done when: a warning shows and the string is in no title._
- [ ] **M19-54** Run T14: a panel is open and another action is added. _Refs: T14, SE6._ _Done when: "Incident has changed since this was drafted: refresh?" appears._

## D. Wrap-up tasks

### Done-when items
- [ ] **M19-55** Tick: Pasting notes with three tasks proposes three actions the person can accept individually. _Refs: SPEC 13._ _Done when: T1 passed._
- [ ] **M19-56** Tick: A task with no named person is proposed as Unassigned. _Refs: SPEC 13._ _Done when: T2 passed._
- [ ] **M19-57** Tick: A task matching an existing action is flagged as a possible duplicate. _Refs: SPEC 13._ _Done when: T3 passed._
- [ ] **M19-58** Tick: Follow-up suggestions are typed Follow-up, not Incident action. _Refs: SPEC 13._ _Done when: T7 passed._
- [ ] **M19-59** Tick: Nothing is created, assigned or changed until a person accepts. _Refs: SPEC 13._ _Done when: T4 passed and Step 4 quality check found no Bad item._
- [ ] **M19-60** Tick: The chaser lists overdue, unowned and stuck actions and changes nothing. _Refs: SPEC 13._ _Done when: T10 passed._
- [ ] **M19-61** Tick: Viewers see none of these skills; with skills unavailable, adding actions by hand, resolving and the write-up work. _Refs: SPEC 13._ _Done when: T11 and T12 passed._

### Hand-off checks
- [ ] **M19-62** Check the entry points in the Actions header, the resolve offer and the write-up follow-up list can be hosted by Modules 09, 11 and 12. _Refs: PLAN 4._ _Done when: all three places open the right skill._
- [ ] **M19-63** Check created actions carry an "assistant-drafted" marker and the timeline suffix "drafted with [skill]". _Refs: PLAN 4, G5._ _Done when: both show on a created action._
- [ ] **M19-64** Check the "needs chasing" count shows on the dashboard card for staff only. _Refs: PLAN 4, Module 04._ _Done when: staff see it and Viewers do not._
- [ ] **M19-65** Check accepted follow-ups arrive as normal Follow-up actions that the write-up list picks up. _Refs: PLAN 4, Module 12._ _Done when: an accepted follow-up appears in the write-up list._

### Close-out
- [ ] **M19-66** Record any new questions under "Open points" in SPEC.md. _Refs: SPEC 15._ _Done when: every question raised during the build is listed with its answer or "not decided"._
- [ ] **M19-67** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: root CLAUDE.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 14 |
| B. Build tasks | 26 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 13 |
| **Total** | **67** |

**Drop order:** 1) Action chaser and its dashboard count (SK15, Could), 2) Follow-up suggester (SK14, Should), 3) Duplicate flagging and the very-long-text cap (keep acceptance and owner rules), 4) Action extractor (SK13, Should). Never drop: accepting each proposal individually, owner never guessed, Viewer refusal and the manual add-action fallback.

**Blocked / waiting:**
- All of section B until M19-01 (Module 15 gate) is ticked.

**Notes:** Skills only suggest; a person confirms. This module has no Must skills, so Step 4 is the only dedicated quality check. Count exceeds the usual range because every PLAN step, test scenario and Done-when item needs its own task.
