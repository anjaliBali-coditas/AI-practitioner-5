# Plan: Module 03, Timeline & Audit Trail

| | |
|---|---|
| **Phase** | 2-4 (build early; others write into it) |
| **Effort** | L |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Every important event on an incident is recorded automatically in one append-only timeline, readable on the incident page and in the write-up, with times shown as "x min ago" plus the exact local time. Notes, updates and actions can be edited or withdrawn with the original always kept, and nothing can ever be deleted. Other modules add entries through this module and reuse its standard wording and its edited / withdrawn display.

## 2. Before you start
- [ ] Module 01 done: people names, the pre-loaded sample timelines (SPEC 10 of Module 01), wording lists.
- [ ] Module 02 done: who is signed in, and the role check for edit and withdraw.
- [ ] Technology decision: how entries are stored in an append-only way, how exact times and the viewer's zone are handled, and how new entries reach open windows (with Module 13). Needs technology decision.
- [ ] Open decisions that affect this module:
  - D1 (edit/withdraw on a Resolved incident). Default: allowed for notes, updates and actions; status, severity, roles, title, systems stay locked. Changes Steps 5 and 6 (no "resolved" block on correcting items).
  - D2 (withdrawn sensitive text). Default: after withdrawal the original stays viewable to Commanders only; others see "withdrawn". Changes Step 6 (see Risks: this differs from the SPEC's N1).
  - D5 (who may edit or withdraw). Default: any Commander or Responder, any note, update or action. Changes Steps 5 and 6.
- [ ] Wording needed: SPEC section 7 and the standard entry patterns in SPEC section 10.

## 3. Build steps

**Step 1: Add and read entries, simplest version** (M)
Do: Create the single way to add an entry (person, exact time, text, kind) and a plain Timeline section on the incident page that lists entries oldest first. Connect the pre-loaded sample timelines from Module 01. Entries are append-only: no edit or delete route exists at all.
Uses: Flow B; rules 1, 2, 3, 4; FR-35, FR-36.
Check: Scenario 1 (declare, update, note, action each add an entry with the name and time, using temporary test calls if other modules are not built); Scenario 7 (no Delete anywhere); N6 and N7 (same person many times; same-moment entries keep saved order).

**Step 2: Standard wording catalogue** (S)
Do: Provide one table of entry patterns (declared, took command, role assigned, severity changed, status changed, systems, title or impact edited, note, update, action created or changed, resolved, reopened, write-up, assistant used) so other modules cannot invent their own.
Uses: SPEC 10 standard wording table; open point 4 (first names) and 5 (next update due).
Check: Scenarios 2 and 3 (each event type reads in the standard wording; "SEV3 → SEV2 by Arjun").

**Step 3: Time display and zones** (M)
Do: Show each entry as "x min ago", with the exact 24-hour time and zone on hover or tap, in the viewer's local time. Add "Times shown in your local time ([zone])". Order always follows true order, never the viewer's zone. Keep "x min ago" counting without a refresh.
Uses: Rule 6; A10; E19.
Check: Scenario 12; compare the same incident in two windows set to different zones, if possible.

**Step 4: Order toggle, filters, jump to latest, day dividers** (M)
Do: Add Oldest first / Newest first, filters All / Updates / Actions (actions includes created, changed, completed, reassigned, withdrawn), "Jump to latest", the empty filter message, and day dividers. Order choice is remembered during the visit.
Uses: Flow A; rule 7; E38; N5.
Check: Scenarios 4, 5, 6; try a very long timeline for E38.

**Step 5: Edit with history** (M)
Do: Add "Edit" on notes, updates and actions for Commander and Responder (per D5, and D1 for Resolved incidents). Saving keeps every earlier version, shows "edited by [name] at [time]" with "Show history", and adds an "edited" timeline entry. Saving unchanged text adds nothing.
Uses: Flow C; FR-51; rules 8, 9; E15.
Check: Scenario 9; scenario 11 (Viewer sees no Edit; an attempt is refused).

**Step 6: Withdraw with original kept** (M)
Do: Add "Withdraw" with confirmation ("Withdraw this? It will stay visible but struck through.", "Keep it", optional reason). The item shows struck through with who and when and "Show original". The earlier entry for it is also shown struck through. Withdrawn items cannot be edited or un-withdrawn. Apply D2 to who can open the original; apply D1 for Resolved incidents.
Uses: Flow D; FR-50; rules 8, 10, 11; N2, N3.
Check: Scenarios 8 and 11; an item edited and then withdrawn keeps its full history (N2).

**Step 7: Two people edit at once** (M)
Do: Last save wins; both versions are in the history; both appear on the timeline; the second person sees the "Someone else edited this..." message. Agree the mechanics with Module 13.
Uses: Flow E; rule 12; E8.
Check: Scenario 10 (two windows, Meera and Karan).

**Step 8: Live entries without moving the reader** (S)
Do: New entries appear for everyone viewing without refresh; if the reader has scrolled, show the "New entries. Jump to latest" bar instead of moving the screen.
Uses: SPEC 6 point 7; N4; FR-35.
Check: Scenario 15. Needs Module 13 live updating.

**Step 9: Assistant tag, write-up view, phone layout** (S)
Do: Show the "assistant-drafted" tag (with skill name) on entries when accepted assistant content was used; author is always the person. Show the whole timeline read-only in the write-up view in the same format. Make the section a single column on a phone.
Uses: Rule 13; rule 15; FR-37; G3, G5.
Check: Scenarios 13 and 14 (re-run when Modules 12 and 15 exist).

## 4. What this module must expose to others
- A way to record a timeline entry: person, time, kind and standard text, for every other module.
- The standard wording catalogue, so entries read the same everywhere.
- The "edited" and "withdrawn" display and the edit / withdraw actions, reusable on notes, updates and actions.
- The latest-activity time of an incident (used by the Dashboard for sorting).
- The full timeline, read-only, for the write-up and the Timeline narrative skill.
- A way to mark an entry as assistant-drafted.
- The edit and withdraw rule for resolved incidents (D1) and who may see an original (D2).

## 5. Test plan
| After step | SPEC scenarios | Pass means |
|---|---|---|
| 1 | 1, 7 | Entries appear with name and time; no Delete exists |
| 2 | 2, 3 | Each event reads in the standard wording |
| 3 | 12 | "x min ago" plus exact time and zone |
| 4 | 4, 5, 6 | Toggle, filters and jump all work |
| 5 | 9, 11 | Edited items show editor; Viewer cannot edit |
| 6 | 8, 11 | Withdrawn items struck through; original readable (per D2) |
| 7 | 10 | Later save shown; both saves logged |
| 8 | 15 | Live entry arrives without refresh |
| 9 | 13, 14 | Timeline in write-up; assistant tag shown |

## 6. Risks and watch-outs
- D2 conflicts with SPEC N1 (any signed-in person may open the original). Reduce: build the default (Commanders only) behind one rule so it can be flipped; ask the user to confirm and reword SPEC N1.
- The SPEC says resolved incidents are read-only (A7, E26) but demo step 13 withdraws a note after resolution. Reduce: apply D1 and record it in the open points.
- Entries rewritten by other modules breaking "append-only". Reduce: only one way to add an entry exists; no way to change one.
- Sample timeline times drifting against the order of events. Reduce: sort by true time then saved order (N7) and check against Module 01.
- Gap: SPEC open point 5 (log "Next update due set") is unconfirmed. Reduce: leave it out of the catalogue until Module 08 confirms.
- Very long timelines becoming unreadable. Reduce: build filters and Jump before polishing anything else.

## 7. Cut line
Drop first, in order: day dividers (N5, Could), the "New entries" bar (N4, Should), phone-size polish, remembering order choice during the visit. Then the Updates / Actions filters (Should, E38). Never drop: append-only entries, standard wording, time with exact time, edit with history, withdraw keeping the original, no delete, simultaneous-edit logging.

## 8. Progress tracker
- [ ] Step 1: Add and read entries, simplest version
- [ ] Step 2: Standard wording catalogue
- [ ] Step 3: Time display and zones
- [ ] Step 4: Order toggle, filters, jump to latest, day dividers
- [ ] Step 5: Edit with history
- [ ] Step 6: Withdraw with original kept
- [ ] Step 7: Two people edit at once
- [ ] Step 8: Live entries without moving the reader
- [ ] Step 9: Assistant tag, write-up view, phone layout
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
