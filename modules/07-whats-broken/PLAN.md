# Plan: Module 07, What's Broken

| | |
|---|---|
| **Phase** | 4 |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
The "What's broken" section on the incident page shows which systems are affected with their owning team and on-call contact, the customer impact text, and a list of internal notes. Commanders manage the system list; Commanders and Responders edit impact and add, correct or withdraw notes. Notes are clearly separate from Updates and nothing is ever deleted.

## 2. Before you start
- [ ] Module 01 done: six systems with owner team and on-call name and contact; the sample incidents with their systems, impact and notes.
- [ ] Module 02 done: role check ("may this person do this?").
- [ ] Module 03 done: adding timeline entries, and the edit / withdraw / "Show original" display.
- [ ] Module 06 done: the incident page with a place for this section and the locked/Resolved state.
- [ ] Module 05 available: supplies the first systems and impact from the declare form.
- [ ] Module 13 available (or stubbed): "Not sent" handling, double-click protection, live refresh.
- Open decisions:
  - D5 (who edits or withdraws notes): default any Commander or Responder. Applies to Steps 5 and 6.
  - D1 (Resolved): default allows editing and withdrawing existing notes after resolving; affected systems and the add-note box stay locked, and customer impact stays locked because D1 lists only notes, updates and actions. Changes Step 8 and test T13 (to be reworded by the caller).
  - D2 (withdrawn sensitive text): default the original stays viewable to Commanders only after withdrawal; others see "withdrawn". Changes Step 6.
- Needed wording: SPEC section 7 table, sample notes and impact text from Module 01.

## 3. Build steps

**Step 1: Read-only section with sample data** (S)
Do: show the section title and three areas in order: affected systems (name, "Owner: team", "On call: name, contact"), customer impact (or "No customer impact recorded yet."), internal notes (newest first, author, "x min ago", exact time on hover). Notes area has its own heading, sub-line and distinct styling so it never looks like Updates. Empty state "No notes yet...".
Uses: SPEC 5 Flow A, 6, 8 rules 1, 6-7; FR-21, FR-24, FR-26 (separation).
Check: T1, T6 (separation part), T10 (Viewer sees everything).

**Step 2: Add a note** (S)
Do: note box for Commander and Responder only, placeholder, counter, sensitive reminder directly beneath, "Add note". Empty or whitespace-only gives "Please write something first." New note appears at top with name and time; timeline entry written.
Uses: SPEC 5 Flow E, 8 rules 7-8, 11; FR-24; E40.
Check: T6, T9.

**Step 3: Add and remove affected systems** (M)
Do: Commander-only "Add system" listing only systems not yet affected; "All systems are already listed." when none left; "Remove" with no confirmation; both logged. Block removing the last system (disabled with explanation, also refused if forced). Hidden for others and refused if forced.
Uses: SPEC 5 Flows B, C, 8 rules 2-4; FR-22; A4; M07-1, M07-3.
Check: T2, T3, T4.

**Step 4: Edit customer impact** (S)
Do: "Edit impact" for Commander and Responder, counter, may be emptied, "edited by [name] at [time]", timeline records old and new wording.
Uses: SPEC 5 Flow D, 8 rule 5; FR-23; M07-7.
Check: T5.

**Step 5: Correct a note** (S)
Do: "Edit" on any note per D5; shows "edited by [name] at [time]" and "Show original" / "Hide original"; timeline entry names editor and original author.
Uses: SPEC 5 Flow F, 8 rule 9; E15; FR-51.
Check: T8.

**Step 6: Withdraw a note** (S)
Do: "Withdraw" with confirmation and optional reason; note struck through with who and when; "Show original" still works (D2 default: Commanders only after withdrawal; others see "withdrawn"); withdrawn notes cannot be edited.
Uses: SPEC 5 Flow G, 8 rules 9-10; E15; FR-50.
Check: T7.

**Step 7: Reliable saving and live refresh** (M)
Do: failed note shows "Not sent. Your text is still here." and keeps the text; failed impact save shows "Not saved. Your text is still here."; double-click on "Add note" gives one note; changes by others appear without refresh and "Add"/"Remove" are never offered when no longer valid; simultaneous impact edits: last save wins, both logged.
Uses: SPEC 8 rules 12, 14; M07-2, M07-4, M07-6; E8, E9, E21.
Check: T11, T12.

**Step 8: Resolved and forced-attempt behaviour** (S)
Do: while Resolved, show the locked line and remove edit controls per the D1 default; Viewer and Responder forced attempts are refused with friendly messages.
Uses: SPEC 6 Resolved, 8 rule 13; A7.
Check: T13, T10, T4.

**Step 9: Reserved assistant buttons and phone layout** (S)
Do: leave places for "Seen this before?", "Need ideas?", "Suggest wording", "Tidy note" (Commander and Responder only; absent when Module 17 is absent). One column on a phone, stacked system cards, full-width note box, tappable contacts.
Uses: SPEC 6 Phone-size screen; E39.
Check: T14; page works with no skills present.

## 4. What this module must expose to others
- The current list of affected systems (with owner team and on-call) for Updates and "Copy update", Dashboard cards, write-up pre-fill and skills.
- The customer impact text and the notes (with edited and withdrawn states) for the write-up and skills.
- Reserved assistant button places for Module 17.
- Timeline entries for every change in this section.

## 5. Test plan

| After step | Run | Pass means |
|---|---|---|
| 1 | T1, T10 (view part) | Owner and on-call show for Payments and Database/Storage; Viewer sees no controls |
| 2 | T6, T9 | Note shows author and time; reminder visible; separate from Updates |
| 3 | T2, T3, T4 | Add then remove both logged; last system blocked; Responder refused |
| 4 | T5 | Impact edit shown and logged |
| 5 | T8 | Edit marker plus original viewable |
| 6 | T7 | Struck through with who and when; original readable |
| 7 | T11, T12 | Last save wins; text kept after failure |
| 8 | T13, T10 | Locked per D1 default; forced attempts refused |
| 9 | T14 | One column, no sideways scrolling |
| End | All T1-T14 | Every SPEC "Done when" box can be ticked |

## 6. Risks and watch-outs
- D1 default conflicts with SPEC rule 13 and T13 (notes read-only on Resolved). Build the lock in one place and confirm D1 before Step 8.
- Whether impact and adding a note stay locked after resolving is not covered by D1; flag it to the user rather than guess.
- Notes could drift visually close to Updates. Review Steps 1 and Module 08 side by side to keep them distinct (FR-26).
- Sensitive text in a withdrawn note remains readable (D2). Ensure "Show original" respects the viewer's role.
- Blocking removal of the last system is derived, not stated (SPEC open point 2); keep the message easy to change.
- Notes must never appear in "Copy update" text; Module 08 must read only updates.

## 7. Cut line
Drop first: 1) phone polish beyond one column (Should); 2) failure messages for lost connection on notes (M07-4, Should); 3) sensitive-text reminder wording extras (Could, E40, but keep the verbatim line). Never drop: systems with owner and on-call, add/remove with last-system block, impact editing, add/edit/withdraw notes with originals viewable, separation from Updates, role refusal.

## 8. Progress tracker
- [ ] Step 1: Read-only section
- [ ] Step 2: Add a note
- [ ] Step 3: Add and remove systems
- [ ] Step 4: Edit customer impact
- [ ] Step 5: Correct a note
- [ ] Step 6: Withdraw a note
- [ ] Step 7: Reliable saving and live refresh
- [ ] Step 8: Resolved and forced-attempt behaviour
- [ ] Step 9: Reserved buttons and phone layout
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
