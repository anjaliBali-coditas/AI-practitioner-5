# Task list: Module 09, Action Tracking

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 61 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M09-01** Confirm Module 01 is done: sample actions on both incidents (mixed types and statuses, one overdue) and the people list. _Refs: Module 01._ _Done when: the sample actions show in the data and include an overdue one._
- [ ] **M09-02** Confirm Module 02 is done: the "may this person do this?" check. _Refs: Module 02._ _Done when: Meera, Priya and Neha give different answers._
- [ ] **M09-03** Confirm Module 03 is done: timeline entries and the edit, withdraw and "Show original" display. _Refs: Module 03, FR-50._ _Done when: a test withdraw displays correctly._
- [ ] **M09-04** Confirm Module 06 is done: the incident page has an Actions place and the Resolved state. _Refs: Module 06._ _Done when: an empty Actions frame shows on the page._
- [ ] **M09-05** Confirm Module 13 is available or stubbed: double-click protection, "Not sent" and live refresh. _Refs: Module 13._ _Done when: the team knows which exist and which are stand-ins._
- [ ] **M09-06** Confirm D5 (who edits or withdraws actions). Default: any Commander or Responder. _Refs: D5._ _Done when: the default is accepted or another answer is written down._
- [ ] **M09-07** Confirm D1 (Resolved). Default: actions can still be edited, withdrawn and have their status changed after resolving, new Follow-ups can be added, and new Incident actions stay locked. This differs from SPEC rule 11 and test T11, which lock Incident actions. _Refs: D1, A7, E22, E26._ _Done when: the choice is written down and applied in one place._
- [ ] **M09-08** Confirm D12 (stuck action limit). It is used by the chaser skill in Module 19 only; no work here. _Refs: D12, SK15._ _Done when: the team knows no value is needed in this module._
- [ ] **M09-09** Raise question: may an action be left Unassigned? Default: yes, and the owner defaults to the creator. _Refs: SPEC Open point 1._ _Done when: the user's answer is recorded under Open points._
- [ ] **M09-10** Raise question: may status move freely in any direction, and is the group order To do, In progress, Done right? Default: yes to both. _Refs: SPEC Open points 4-5._ _Done when: the user's answers are recorded under Open points._

## B. Build tasks

### Step 1: Read-only grouped list and counts

- [ ] **M09-11** Show the counts line exactly as "3 open · 2 in progress · 5 done" ("open" means To do), including both types and excluding withdrawn actions. _Refs: FR-34, SPEC rule 8._ _Done when: the sample counts match the data._
- [ ] **M09-12** Show the group "Incident actions (needed now)" then "Follow-ups (to prevent a repeat)", each with sub-groups To do, In progress, Done and their counts; hide empty sub-groups. _Refs: FR-30, SPEC rule 6._ _Done when: sample actions sit in the right groups._
- [ ] **M09-13** Show each row with title, owner or "Unassigned", priority as text plus symbol, due time (exact time on hover) and status; show "No actions yet. Add the first thing someone needs to do." when empty. _Refs: FR-30._ _Done when: Neha sees the list with no controls._

### Step 2: Create an action

- [ ] **M09-14** Build the "Add action" form for Commander and Responder: title with counter, type (default Incident action), owner picker (Commander and Responder accounts, default the creator, may be Unassigned), priority (default Medium), optional due time (past allowed). _Refs: FR-30, SPEC rules 1-2._ _Done when: the form shows the right choices and defaults._
- [ ] **M09-15** Save the action in the right group, write a timeline entry, and block a missing title with "Please give the action a title." _Refs: FR-30, SPEC rule 9._ _Done when: Karan's Incident action and Follow-up both appear and are logged._
- [ ] **M09-16** Hide "Add action" from Viewers and refuse a forced create with a friendly message. _Refs: FR-4, M09-2._ _Done when: a forced create by Neha is refused._

### Step 3: Change status

- [ ] **M09-17** Add "Start work", "Mark done" and a status control that allows moving between To do, In progress and Done in either direction; any Commander or Responder may change any action. _Refs: A5, M09-3._ _Done when: Meera can change Karan's action._
- [ ] **M09-18** Record who completed the action and when ("Done by Meera at [time]"), clear it when moved out of Done, update groups and counts, and log each change. _Refs: FR-33, SPEC rule 9._ _Done when: the timeline shows who completed it and when._

### Step 4: Overdue marking and row order

- [ ] **M09-19** Show "Overdue" in text as well as colour when the due time has passed and the action is not Done; end it when marked Done or the due time moves later; keep it up to date while the page is open. _Refs: FR-31, E18, M09-9._ _Done when: an action due yesterday shows "Overdue" and a Done one does not._
- [ ] **M09-20** Order rows within each sub-group: overdue first, then earliest due time, then High before Medium before Low, then newest. _Refs: SPEC Screens item 6._ _Done when: the overdue action is listed first._

### Step 5: Reassign (Commander only)

- [ ] **M09-21** Add "Reassign" with a name picker and "Save"; the owner changes at once and the timeline reads "reassigned from [old] to [new] by [name]". _Refs: FR-32, E13._ _Done when: Priya moves Meera's action to Karan and the old owner is in the timeline._
- [ ] **M09-22** Hide "Reassign" from Responders and refuse a forced attempt with "Only a Commander can reassign actions." _Refs: FR-4, M09-1._ _Done when: a forced attempt by Meera is refused._

### Step 6: Edit an action

- [ ] **M09-23** Add "Edit" for title, priority, due time and type, showing "edited by [name] at [time]" and naming the changed fields in the timeline. _Refs: SPEC Flow D, M09-7._ _Done when: changing a due time to the future clears "Overdue" and the timeline names the field._
- [ ] **M09-24** Allow a type change between Follow-up and Incident action and log it. _Refs: M09-5._ _Done when: the changed action moves group and the count updates._

### Step 7: Withdraw an action

- [ ] **M09-25** Add "Withdraw" with the confirmation "Withdraw this action? It will stay visible, struck through." and an optional reason. _Refs: FR-50, SPEC rule 10._ _Done when: confirming withdraws it and writes a timeline entry._
- [ ] **M09-26** Show withdrawn actions struck through at the bottom of their group with who and when, original details viewable, and excluded from counts and the open-action check. _Refs: FR-50, M09-6._ _Done when: the counts drop and the action stays readable._

### Step 8: Report open Incident actions to Resolve

- [ ] **M09-27** Provide the list and count of Incident actions in To do or In progress that are not withdrawn. Read live type and status, never a stored copy. _Refs: SPEC rule 5, E22._ _Done when: Module 11 can read one number and a list._
- [ ] **M09-28** Make sure Follow-ups are never included and that a type change changes the count. _Refs: SPEC rule 12, E23, M09-5._ _Done when: an open Follow-up adds nothing to the count._

### Step 9: Resolved behaviour

- [ ] **M09-29** On a Resolved incident show "This incident is resolved. You can still add and update follow-ups." and mark open Incident actions "Still open when resolved". _Refs: A7, E22, SPEC Screens Resolved._ _Done when: the resolved sample shows both._
- [ ] **M09-30** Apply the confirmed D1 behaviour (or the SPEC lock) in one place. _Refs: D1, SPEC rule 11._ _Done when: changing the decision means changing one place only._

### Step 10: Live, safe and phone-ready

- [ ] **M09-31** Make a double-click on "Add action" create one action and show "Not sent. Your text is still here." when a save fails. _Refs: E4, SPEC rule 13._ _Done when: one action per double-click and the text survives a failure._
- [ ] **M09-32** Update the list and counts without refresh when others change them; simultaneous changes follow last save wins with both logged. _Refs: E8, E9, M09-4, M09-8._ _Done when: a second window updates by itself._
- [ ] **M09-33** Build the phone layout: one column, stacked cards, large "Start work" and "Mark done", owner and due time under the title. _Refs: E39._ _Done when: long titles and several overdue rows stay readable with no sideways scrolling._
- [ ] **M09-34** Reserve places for the Module 19 assistant buttons (hidden for Viewers and when skills are absent). _Refs: SK13, SK14, SK15._ _Done when: the page works with no skills present._

## C. Test tasks

**After Step 1**
- [ ] **M09-35** Run T3: set up 3 To do, 2 In progress and 5 Done actions. _Refs: T3, FR-34._ _Done when: the header reads "3 open · 2 in progress · 5 done"._
- [ ] **M09-36** Run T8: sign in as Neha and look, then try forced add, change and reassign attempts (repeat after Steps 2 and 6). _Refs: T8, FR-4, E32._ _Done when: she sees the list and counts only and every forced attempt is refused._

**After Step 2**
- [ ] **M09-37** Run T1: Karan creates an Incident action and a Follow-up, each with owner, priority and due time. _Refs: T1, FR-30._ _Done when: both appear in their groups and each is logged._

**After Step 3**
- [ ] **M09-38** Run T6: Meera marks Karan's action done. _Refs: T6, A5._ _Done when: it is allowed and logged._
- [ ] **M09-39** Run T7: mark an action Done. _Refs: T7, FR-33._ _Done when: the timeline shows who completed it and when._

**After Step 4**
- [ ] **M09-40** Run T2: view an action due yesterday and not Done. _Refs: T2, FR-31, E18._ _Done when: it shows "Overdue" in text and is first in its sub-group._

**After Step 5**
- [ ] **M09-41** Run T4: Priya reassigns Meera's action to Karan. _Refs: T4, FR-32, E13._ _Done when: the owner changes and the timeline shows "from Meera to Karan by Priya"._
- [ ] **M09-42** Run T5: as Meera look for Reassign, then force it. _Refs: T5, FR-32, FR-4._ _Done when: no control shows and the forced attempt is refused._

**After Step 7**
- [ ] **M09-43** Run T9: Karan withdraws a wrong action and confirms. _Refs: T9, FR-50._ _Done when: it stays visible, struck through with who and when, and no longer counts._

**After Step 8**
- [ ] **M09-44** Run T10: set one open Incident action and one open Follow-up, then read the count Module 11 will use. _Refs: T10, E22, E23._ _Done when: the count is one Incident action only._

**After Step 9**
- [ ] **M09-45** Run T11: open the resolved incident and try to add and change actions. Pass follows the confirmed D1 choice; the SPEC wording of T11 is to be reworded by the caller. _Refs: T11, A7, D1._ _Done when: results match the confirmed choice and a new Follow-up can still be added._

**After Step 10**
- [ ] **M09-46** Run T12: double-click "Add action". _Refs: T12, E4._ _Done when: exactly one action is created._
- [ ] **M09-47** Run T13: Neha has the list open while Meera marks an action done. _Refs: T13, E9._ _Done when: Neha's counts update without refresh._
- [ ] **M09-48** Run T14: use a phone-size window. _Refs: T14, E39._ _Done when: actions are readable and usable in one column._

## D. Wrap-up tasks

- [ ] **M09-49** Tick: Karan creates an incident action and a follow-up, each with owner, priority and due time. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-50** Tick: Actions group by Type then status; overdue is clearly marked; counts are correct. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-51** Tick: Commander reassigns an action; timeline shows who and to whom. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-52** Tick: Viewer cannot add or change actions. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-53** Tick: Responders can update the status of any action (A5). _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-54** Tick: Withdrawn actions stay visible and do not count. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-55** Tick: Open Incident actions are reported accurately to the resolve check; Follow-ups are not. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M09-56** Hand-off check: the count and list of open Incident actions are readable by the Resolve check (Module 11). _Refs: PLAN section 4._ _Done when: Module 11 can read them._
- [ ] **M09-57** Hand-off check: Follow-ups with owner and status, including open ones after resolving, are readable by the write-up (Module 12). _Refs: PLAN section 4._ _Done when: the write-up can list them._
- [ ] **M09-58** Hand-off check: all actions with owners, due times, overdue flags and status history are readable by Catch me up and the action skills. _Refs: PLAN section 4._ _Done when: each value can be read by another module._
- [ ] **M09-59** Hand-off check: assistant button places are reserved. _Refs: PLAN section 4._ _Done when: the places exist and nothing breaks without Module 19._
- [ ] **M09-60** Record any new questions under "Open points" in SPEC.md. _Refs: CLAUDE.md._ _Done when: every new question is written down or "none" is confirmed._
- [ ] **M09-61** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: CLAUDE.md._ _Done when: all three show Done and the PLAN progress tracker is ticked._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 10 |
| B. Build tasks | 24 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 13 |
| **Total** | **61** |

**Blocked / waiting:** none at the start. Step 9 follows the D1 answer (default applies if the user does not decide otherwise); Module 11 reads the count from M09-27 later.

**Notes:** The PLAN has no "needs technology decision" step. The task count is above the usual range because every test, done-when item and hand-off has its own task. Cut line if short of effort: overdue marking (M09-19, M09-20), reserved buttons (M09-34), edit of non-title fields (M09-23), then phone polish.
