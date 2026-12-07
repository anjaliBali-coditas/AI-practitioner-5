# Plan: Module 09, Action Tracking

| | |
|---|---|
| **Phase** | 4 |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Each incident has an Actions section where Commanders and Responders create actions, move them through To do, In progress and Done, and Commanders reassign them. Actions are grouped as Incident actions (needed now) and Follow-ups (needed later), with counts and clear overdue marking. Module 11 can ask how many Incident actions are still open.

## 2. Before you start
- [ ] Module 01 done: the sample actions on both incidents (mix of types, statuses, an overdue one) and the people list.
- [ ] Module 02 done: role check.
- [ ] Module 03 done: timeline entries, edit and withdraw display.
- [ ] Module 06 done: incident page with an Actions place and the Resolved state.
- [ ] Module 13 available (or stubbed): double-click protection, "Not sent", live refresh.
- Open decisions:
  - D5 (who edits or withdraws actions): default any Commander or Responder. Applies to Steps 6 and 7.
  - D1 (Resolved): default allows editing, withdrawing and changing the status of actions after resolving; new Follow-ups can still be added; new Incident actions stay locked. This differs from SPEC rule 11 and test T11, which lock Incident actions (caller to reword A7/E26). Changes Step 9.
  - D12 (stuck action limit): used by the chaser skill in Module 19 only.
- Open points to confirm with the user: whether an action may be Unassigned (default yes, owner defaults to the creator), and whether status moves freely in any direction (default yes).
- Needed wording: SPEC section 7 and the counts line "3 open · 2 in progress · 5 done".

## 3. Build steps

**Step 1: Read-only grouped list and counts** (M)
Do: show counts line, group "Incident actions (needed now)" then "Follow-ups (to prevent a repeat)", each with sub-groups To do, In progress, Done (empty sub-groups hidden). Each row: title, owner or "Unassigned", priority as text plus symbol, due time with exact time on hover, status. Counts exclude withdrawn. Empty state wording.
Uses: SPEC 5 Flow F, 6, 8 rules 6, 8; FR-30, FR-34.
Check: T3 (counts), T8 (Viewer sees list with no controls).

**Step 2: Create an action** (M)
Do: "Add action" form for Commander and Responder: title (counter, required), type (default Incident action), owner picker (Commander and Responder accounts, default the creator, may be Unassigned), priority (default Medium), optional due time (past allowed). Timeline entry on create. Refuse Viewers.
Uses: SPEC 5 Flow A, 4, 8 rules 1-2, 9; FR-30; M09-2.
Check: T1; T8 (forced create refused).

**Step 3: Change status** (S)
Do: "Start work", "Mark done" and a status control allowing any move between the three; Done records who and when; moving out of Done clears it. Any Commander or Responder may update any action. Counts and groups update; timeline logs each change.
Uses: SPEC 5 Flow B, 8 rules 4, 9; FR-33; A5; M09-3.
Check: T6, T7.

**Step 4: Overdue marking and row order** (S)
Do: "Overdue" in text plus colour when due has passed and status is not Done; ends when Done or the due time moves later. Order inside each sub-group: overdue, earliest due, High to Low, newest.
Uses: SPEC 6 item 6, 8 rule 7; FR-31; E18; M09-9.
Check: T2.

**Step 5: Reassign (Commander only)** (S)
Do: "Reassign" with name picker and "Save"; owner changes at once; timeline "reassigned from [old] to [new] by [name]". Hidden for Responders and refused if forced with the friendly message.
Uses: SPEC 5 Flow C, 8 rule 3; FR-32; E13; M09-1.
Check: T4, T5.

**Step 6: Edit an action** (S)
Do: "Edit" title, priority, due time and type; "edited by [name] at [time]"; timeline names the changed fields. Changing type from Follow-up to Incident action is allowed and logged.
Uses: SPEC 5 Flow D, 4; M09-5, M09-7.
Check: change due time into the future clears Overdue (T2 behaviour); timeline names fields; Viewer refused (T8).

**Step 7: Withdraw an action** (S)
Do: "Withdraw" with confirmation and optional reason; struck through at the bottom of its group with who and when; excluded from counts and from the open-action check; original details viewable.
Uses: SPEC 5 Flow E, 8 rule 10; FR-50; M09-6.
Check: T9.

**Step 8: Report open Incident actions to Resolve** (S)
Do: provide the list and count of Incident actions in To do or In progress, not withdrawn. Follow-ups are never included. Type changes (Follow-up to Incident action) change the count.
Uses: SPEC 8 rules 5, 12; E22, E23.
Check: T10.

**Step 9: Resolved behaviour** (S)
Do: show "This incident is resolved. You can still add and update follow-ups." Open Incident actions stay visible marked "Still open when resolved". Apply the D1 default or the SPEC lock, whichever the user confirms, in one place.
Uses: SPEC 6 Resolved, 8 rule 11; A7, E22.
Check: T11 (as reworded for D1).

**Step 10: Live, safe and phone-ready** (M)
Do: double-click on "Add action" gives one action; failed save shows "Not sent. Your text is still here."; changes by others update list and counts without refresh; simultaneous changes: last save wins, both logged. One-column cards with large "Start work" and "Mark done". Reserve places for Module 19 assistant buttons.
Uses: SPEC 8 rules 13-14; M09-4, M09-8; E4, E8, E9, E39.
Check: T12, T13, T14.

## 4. What this module must expose to others
- Count and list of open Incident actions (To do or In progress, not withdrawn) for the Resolve check (Module 11).
- Follow-ups (with owner and status) for the write-up (12), including open ones after resolving.
- All actions with owners, due times, overdue flags and status history for Catch me up and the action skills.
- Reserved places for the action assistant buttons.

## 5. Test plan

| After step | Run | Pass means |
|---|---|---|
| 1 | T3, T8 (view) | Counts line exact; Viewer has no controls |
| 2 | T1, T8 | Both types created with owner, priority, due; Viewer refused |
| 3 | T6, T7 | Any Responder can mark done; done by and time logged |
| 4 | T2 | Overdue in text and first in its group |
| 5 | T4, T5 | Owner change logged "from X to Y by Z"; Responder refused |
| 6 | T8 (edit refusal), M09-5 | Edits logged with fields; type change counts |
| 7 | T9 | Struck through and not counted |
| 8 | T10 | One Incident action counted, Follow-up not |
| 9 | T11 | Resolved behaviour as confirmed |
| 10 | T12, T13, T14 | One action per double-click; live counts; one column |
| End | All T1-T14 | Every SPEC "Done when" box can be ticked |

## 6. Risks and watch-outs
- D1 default and SPEC rule 11 disagree on locking Incident actions after resolving. Confirm before Step 9.
- Type decides whether an action blocks resolving. Make the count read the live type and status, never a stored copy.
- Unassigned owners are implied but not stated (SPEC open point 1). Keep "Unassigned" a normal state, not an error.
- Counts must exclude withdrawn actions everywhere (header, resolve check, write-up). Share one rule.
- Overdue is time-based and changes without a click; make sure it updates while the page is open.
- Rows are dense on a phone. Check Step 10 with long titles and several overdue rows.

## 7. Cut line
Drop first: 1) overdue marking and ordering by overdue (Should, FR-31/E18; keep plain due times); 2) reserved assistant button places; 3) edit of non-title fields (keep status and withdraw); 4) phone polish beyond one column. Never drop: create with type, owner, priority and due; grouping by type then status; counts; status change with who and when; reassign by Commander only; withdraw not delete; the open Incident action count for Module 11; Viewer refusal.

## 8. Progress tracker
- [ ] Step 1: Read-only grouped list and counts
- [ ] Step 2: Create an action
- [ ] Step 3: Change status
- [ ] Step 4: Overdue marking and row order
- [ ] Step 5: Reassign
- [ ] Step 6: Edit an action
- [ ] Step 7: Withdraw an action
- [ ] Step 8: Report open Incident actions to Resolve
- [ ] Step 9: Resolved behaviour
- [ ] Step 10: Live, safe and phone-ready
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
