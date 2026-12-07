# Spec: Module 09, Action Tracking

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 4 |
| **Priority** | Must (overdue marking is Should) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Let the team know what is being done, by whom, and what is still open. It separates urgent incident work (needed now) from follow-ups (needed later to prevent a repeat), because that difference drives the warning when resolving and the post-incident write-up.

## 2. Requirements covered
- FR-30, FR-31, FR-32, FR-33, FR-34 (Section 5.4 D)
- E13, E18 (Should), E14 (Defer)
- A5, A7, A8
- Skill entry points only (built elsewhere): Action extractor (SK13), Follow-up suggester (SK14), Action chaser (SK15)

## 3. Who can do what

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See actions, counts, overdue marks | Yes | Yes | Yes | |
| Create an action | Yes | Yes | No | |
| Update the status of an action (To do, In progress, Done) | Yes | Yes | No | Responders may update any action, not only their own (A5). Logged. |
| Edit title, priority, due time or type | Yes | Yes | No | Proposed. Logged. |
| Reassign an action to another owner | Yes | No | No | Section 3.3. |
| Withdraw an action | Yes | Yes | No | Needs confirmation (proposed). |
| Use assistant buttons (extract actions, suggest follow-ups, chase) | Yes | Yes | No | Built in Module 19. |

Hidden controls are also refused if attempted. When the incident is Resolved, only Follow-up actions can be created or changed (A7, E26); Incident actions are locked.

## 4. Information used

| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Title | Yes | 1-120 characters (proposed), counter shown | Commander, Responder | |
| Owner | Yes (may be "Unassigned", proposed) | Picked from the user list; Commander or Responder accounts only; defaults to the person creating it (proposed) | Commander only to change after creation | Viewers cannot own actions. |
| Priority | Yes | High / Medium / Low; default Medium (proposed) | Commander, Responder | |
| Due time | No | A date and time in local time; none by default; may be in the past | Commander, Responder | |
| Type | Yes | Incident action or Follow-up; default Incident action (proposed) | Commander, Responder | Changing type is logged. |
| Status | Yes | To do, In progress, Done; default To do | Commander, Responder | Any change between the three is allowed (proposed). |
| Created by, created time | Yes | Automatic | Nobody | |
| Done by, done time | Only when Done | Automatic | Nobody | Cleared if moved back out of Done. |
| Withdrawn by, time, optional reason | - | Reason up to 200 characters (proposed) | Commander, Responder | Struck through, original viewable. |

## 5. User flows

**Flow A: Create an action**
1. Karan (Responder) presses "Add action".
2. He types a title, picks the Type (Incident action or Follow-up), picks an Owner (default himself), a Priority, and optionally a Due time.
3. He presses "Add action". It appears in the right group with his name as creator. The timeline logs it and counts update.
4. Failure: no title -> "Please give the action a title." Not saved. Connection fails -> "Not sent. Your text is still here."
5. Double-click on the button creates one action.
6. Alternative: due time already in the past -> accepted; the action shows "Overdue" at once (E18).

**Flow B: Change status**
1. Meera presses "Start work" on her action (To do -> In progress) or "Mark done" (-> Done). Any Responder or Commander may do this on any action (A5).
2. The action moves group, shows "Done by Meera at [time]" if done, the counts change, and the timeline logs it.
3. A wrongly marked action can be moved back using the status control.

**Flow C: Reassign (E13)**
1. Meera is unavailable. Priya (Commander) presses "Reassign" on her action, picks Karan, presses "Save".
2. The owner changes at once; the timeline shows "reassigned from Meera to Karan by Priya".
3. Responder: "Reassign" is not shown; if forced, refused.

**Flow D: Edit an action**
1. Karan presses "Edit", changes the due time or priority, presses "Save". "edited by Karan at [time]" shows and the timeline logs which fields changed.

**Flow E: Withdraw an action**
1. Karan presses "Withdraw". A confirmation asks "Withdraw this action? It will stay visible, struck through." He confirms. It is struck through with who and when, drops out of the counts and of the open-action check, and its original details stay viewable.

**Flow F: Read the list**
1. Anyone opens Actions. The header shows counts such as "3 open · 2 in progress · 5 done". Below, the groups: Incident actions, then Follow-ups. Inside each, rows are grouped To do, In progress, Done.

## 6. Screens and content
Actions section, top to bottom:
1. Heading "Actions" with the counts line (FR-34), for example "3 open · 2 in progress · 5 done". Counts include both types and exclude withdrawn actions. "Open" means To do.
2. "Add action" button (Commander and Responder) and assistant buttons "Paste notes to find actions" and "Suggest follow-ups" (Module 19; hidden for Viewers). "Overdue, unowned and stuck" help (SK15) sits here too.
3. Group "Incident actions (needed now)" with sub-groups To do, In progress, Done, each with its count.
4. Group "Follow-ups (to prevent a repeat)" with the same sub-groups.
5. Each action row: title, owner name (or "Unassigned"), priority label (High, Medium, Low, as text plus symbol), due time ("Due 15:00" with "x min ago/in" and exact time on hover or tap), "Overdue" marker if the due time has passed and it is not Done, status control, "Mark done"/"Start work", "Reassign" (Commander), "Edit", "Withdraw". Withdrawn actions sit at the bottom of their group, struck through.
6. Row order inside a sub-group: overdue first, then earliest due time, then High before Medium before Low, then newest.

**Empty state:** "No actions yet. Add the first thing someone needs to do." Empty sub-groups are hidden.
**Resolved incident:** a note "This incident is resolved. You can still add and update follow-ups."; Incident action controls are removed. Open Incident actions remain visible and are marked "Still open when resolved" (flagged also in the write-up).
**Viewer:** list and counts only.
**Phone-size screen:** one column; each action is a stacked card with large "Mark done" and "Start work" buttons; owner and due time sit under the title; the group headings stay visible; nothing scrolls sideways.

## 7. Wording

| Place | Text |
|---|---|
| Counts line (verbatim form) | 3 open · 2 in progress · 5 done |
| Buttons | Add action · Start work · Mark done · Reassign · Edit · Save · Withdraw · Cancel |
| Type names | Incident action · Follow-up |
| Status names | To do · In progress · Done |
| Priority names | High · Medium · Low |
| Overdue marker | Overdue |
| Group headings | Incident actions (needed now) · Follow-ups (to prevent a repeat) (proposed) |
| Unowned | Unassigned |
| Empty list | No actions yet. Add the first thing someone needs to do. (proposed) |
| Missing title | Please give the action a title. (proposed) |
| Withdraw confirmation | Withdraw this action? It will stay visible, struck through. (proposed) |
| Refusal (reassign) | Only a Commander can reassign actions. (proposed) |
| Locked on Resolved | This incident is resolved. You can still add and update follow-ups. (proposed) |
| Still open at resolve | Still open when resolved (proposed) |
| Not sent | Not sent. Your text is still here. (proposed) |

## 8. Business rules
1. An action has Title, Owner, Priority, optional Due time, Type and Status as defined in section 4.
2. Owner is picked from the user list (Commander and Responder accounts); Viewers cannot own actions.
3. Only a Commander can change the owner of an existing action; the old owner is kept in the timeline entry (E13).
4. Commander and Responders can change the status of any action (A5); every change is logged.
5. Incident action means needed now; Follow-up means needed later. Module 11 counts only Incident actions in status To do or In progress (not withdrawn) for the resolve warning; Follow-ups never trigger it.
6. Lists are grouped by Type, then by status (To do, In progress, Done); overdue actions are clearly marked with text as well as colour.
7. An action is Overdue when it has a due time that has passed and its status is not Done; it stops being overdue when marked Done or when the due time is moved to the future.
8. Counts show To do as "open", In progress, and Done; withdrawn actions are excluded.
9. Creating, changing status, completing, reassigning, editing and withdrawing each write a timeline entry.
10. Actions are never deleted; withdrawn actions stay visible, struck through, with who and when (FR-50).
11. After Resolved, only Follow-ups can be created or changed; Incident actions are locked and stay open (E22, A7).
12. Open Follow-ups remain visible after resolving and never cause a warning (E23).
13. Double-click on "Add action" creates one action (E4 behaviour).
14. Two people changing the same action at once: last save wins; both are logged (E8).

## 9. Edge cases

| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E13 | Owner not available | Commander reassigns instantly; old owner stays in the timeline | Must |
| E18 | Due time is in the past | Marked "Overdue" | Should |
| E14 | Owner removed or inactive | Deferred; users are fixed | Defer |
| M09-1 | Responder tries to reassign (new, please confirm) | Control hidden; if forced, refused | Must |
| M09-2 | Viewer tries to create or change an action (new, please confirm) | Refused with friendly message | Must |
| M09-3 | Action marked Done by mistake (new, please confirm) | Can be moved back; logged; "done by" cleared | Should |
| M09-4 | Two people mark the same action done at once (new, please confirm) | Last save wins; both logged | Must |
| M09-5 | Type changed from Follow-up to Incident action (new, please confirm) | Allowed; logged; counts toward the resolve warning from then on | Should |
| M09-6 | Withdrawn Incident action when resolving (new, please confirm) | Not counted as open | Must |
| M09-7 | Very long title (new, please confirm) | Limit and counter shown; layout never breaks | Should |
| M09-8 | Action changed while someone views the list (new, please confirm) | List and counts update live (E9) | Must |
| M09-9 | Overdue Done action (new, please confirm) | No overdue marker | Should |

## 10. Timeline entries this module writes
- Created: "Action added by Karan: "Roll back the database change" (Incident action, High), owner Meera, due 15:00" (proposed)
- Started: "Action "Roll back the database change" moved to In progress by Meera" (proposed)
- Completed: "Action "Roll back the database change" completed by Meera" (proposed)
- Moved back: "Action "..." moved back to To do by Karan" (proposed)
- Reassigned: "Action "..." reassigned from Meera to Karan by Priya"
- Edited: "Action "..." edited by Karan (priority Medium → High)" (proposed)
- Withdrawn: "Action "..." withdrawn by Karan" (proposed)

## 11. Connections to other modules
- Needs: Module 01 (people, sample actions), 02 (roles), 03 (timeline, edit and withdraw), 06 (hosting page), 13 (live refresh, not-sent handling).
- Gives: the open Incident action count to Resolve (11); Follow-ups to the Write-up (12); actions to Catch me up and other skills (16, 19, 20).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-09-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 [FR-30] Given Karan, when he creates an Incident action and a Follow-up, each with owner, priority and due time, then both appear in their groups and the timeline logs each.
- T2 [FR-31, E18] Given an action due yesterday and not Done, then it shows "Overdue" in text and is listed first in its sub-group.
- T3 [FR-34] Given 3 To do, 2 In progress and 5 Done actions, then the header reads "3 open · 2 in progress · 5 done".
- T4 [FR-32, E13] Given Meera is unavailable, when Priya reassigns her action to Karan, then the owner changes and the timeline shows "from Meera to Karan by Priya".
- T5 [FR-32, FR-4] Given Meera (Responder), then no Reassign control shows; a forced attempt is refused.
- T6 [A5] Given Karan owns an action, when Meera marks it done, then it is allowed and logged.
- T7 [FR-33] Given an action is marked Done, then the timeline shows who completed it and when.
- T8 [FR-4, E32] Given Neha (Viewer), then she sees the list and counts with no add, change or reassign controls; forced attempts are refused.
- T9 [FR-50] Given a wrong action, when Karan withdraws it and confirms, then it stays visible, struck through with who and when, and no longer counts.
- T10 [E22, E23] Given one open Incident action and one open Follow-up, then Module 11 sees one open Incident action only.
- T11 [A7] Given a Resolved incident, then Incident actions are locked and a new Follow-up can still be added.
- T12 [E4] Given a double-click on "Add action", then exactly one action is created.
- T13 [E9] Given Neha has the list open, when Meera marks an action done, then Neha's counts update without refresh.
- T14 [E39] Given a phone-size window, then actions are readable and usable in one column.

## 13. Done when
- [ ] Karan creates an incident action and a follow-up, each with owner, priority and due time.
- [ ] Actions group by Type then status; overdue is clearly marked; counts are correct.
- [ ] Commander reassigns an action; timeline shows who and to whom.
- [ ] Viewer cannot add or change actions.
- [ ] Responders can update the status of any action (A5).
- [ ] Withdrawn actions stay visible and do not count.
- [ ] Open Incident actions are reported accurately to the resolve check; Follow-ups are not.

## 14. Not part of this module
- Notifications to owners; recurring or dependent tasks.
- The resolve warning itself (Module 11) and the write-up follow-up list (Module 12).
- Removed or inactive owners (E14, deferred).
- The assistant skills (Module 19); this module only reserves their buttons.

## 15. Assumptions and Open points
**Assumptions used:** A2 (Viewers hold no roles; here, own no actions), A5 (any Responder may update any action status), A7 (Resolved read-only except follow-ups), A8 (withdraw instead of delete), A10 (local time).

**Open points**
None yet. Real questions found:
1. Can an action be left Unassigned? FR-30 lists Owner as plain, but SE14 and SK15 imply unowned actions exist. Proposed: yes, default owner is the creator.
2. Who may edit or withdraw an action: any Commander or Responder (proposed)?
3. On a Resolved incident, are Incident actions locked (proposed, from A7 and E26) or may they still be marked done?
4. Group order of statuses: To do, In progress, Done (proposed, as written in FR-30).
5. May status move freely in any direction (proposed) or only forward?
