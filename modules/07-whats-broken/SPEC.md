# Spec: Module 07, What's Broken

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 4 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Help the team understand what is affected: which systems, who owns them and who to call, what customers feel, and what responders have found so far. It is the "Understand" part of the incident page and keeps internal findings clearly apart from outward-facing updates.

## 2. Requirements covered
- FR-21, FR-22, FR-23, FR-24 (Section 5.4 B)
- E15 (mistake in a note), E40 (sensitive-information reminder)
- A4 (several systems; at least one required), A8 (withdraw instead of delete)
- Skill entry points only (built elsewhere): Impact statement writer (SK05), Investigation prompts (SK07), Note tidy-up (SK08), Seen this before? (SK06)

## 3. Who can do what

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See affected systems, owner team, on-call contact, impact, notes | Yes | Yes | Yes | |
| Add an affected system | Yes | No | No | Logged. |
| Remove an affected system | Yes | No | No | Logged. Last one cannot be removed. |
| Edit customer-impact text | Yes | Yes | No | Logged. |
| Add a note / finding | Yes | Yes | No | |
| Edit a note | Yes | Yes | No | Any Commander or Responder may correct any note (proposed). |
| Withdraw a note | Yes | Yes | No | Needs confirmation. Same people as edit (proposed). |
| Use assistant buttons (impact, similar incidents, ideas, tidy-up) | Yes | Yes | No | Built in Module 17. |

Hidden controls are also refused if attempted. While the incident is Resolved all of this section is read-only (A7).

## 4. Information used

| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Affected systems | Yes, at least one (A4) | Picked from the six fixed systems; no duplicates | Commander | Declare form sets the first ones (Module 05). |
| System: name, owning team, on-call name, how to reach them | Yes | Fixed sample data | Nobody here | Comes from Module 01; read-only. |
| Customer impact | No | Up to 300 characters (proposed), counter shown | Commander, Responder | May be emptied. Pre-filled from the declare form. |
| Note text | Yes | 1-2000 characters (proposed), counter shown | Commander, Responder | Whitespace-only is not accepted. |
| Note author, time | Yes | Set automatically | Nobody | Time shown as "x min ago" with exact time on hover or tap. |
| Note edit history | - | Original and every earlier version kept | System | "edited by [name] at [time]". |
| Note withdrawn by, time, optional reason | - | Reason up to 200 characters (proposed) | Commander, Responder | Struck through; original viewable. |

## 5. User flows

**Flow A: See who to pull in**
1. Anyone opens the "What's broken" section. Each affected system shows its name, owning team, on-call person and contact detail. Example: Payments, Payments Team, on-call name and contact detail from Module 01.

**Flow B: Add an affected system (Commander)**
1. Arjun presses "Add system". A list shows only the systems not already affected.
2. He picks Notifications and presses "Add". It appears with its team and on-call contact; the timeline logs it.
3. Alternative: every system is already affected -> "Add system" is replaced by "All systems are already listed."

**Flow C: Remove an affected system (Commander)**
1. Arjun presses "Remove" beside Notifications. It disappears from the list and the timeline logs it. No confirmation (everyday action; it can be added back).
2. Failure: only one system remains -> "Remove" is disabled with the explanation "An incident needs at least one affected system." If attempted directly it is refused with the same message.

**Flow D: Edit customer impact (Commander or Responder)**
1. Meera presses "Edit impact", changes the text and presses "Save impact".
2. The new text shows with "edited by Meera at [time]"; the timeline records old and new wording.
3. Failure: save fails -> "Not saved. Your text is still here." (E21 behaviour).

**Flow E: Add a note**
1. Karan types a finding in the note box (placeholder "What have you found? Added as an internal note.") and presses "Add note".
2. The note appears at the top of the notes list with his name and time; the timeline logs it.
3. Failure: empty note -> "Please write something first." Poor connection -> "Not sent. Your text is still here." and the text stays in the box.

**Flow F: Correct a note**
1. Meera presses "Edit" on a note, fixes a typo, presses "Save". It shows "edited by Meera at [time]" and a "Show original" control to read earlier wording.

**Flow G: Withdraw a note (E15)**
1. Karan pasted something wrong. He presses "Withdraw". A confirmation asks "Withdraw this note? It will stay visible, struck through." with an optional reason.
2. He confirms. The note is struck through with "withdrawn by Karan at [time]". "Show original" still reveals the text. The timeline logs it.

## 6. Screens and content
Section title: "What's broken". Top to bottom:
1. **Affected systems** list. Each row: system name, "Owner: [team]", "On call: [name], [contact]". Commander sees "Add system" and "Remove" per row. Assistant buttons "Seen this before?" (SK06) and "Need ideas?" (SK07) sit at the section edge for Commander and Responder only.
2. **Customer impact**: the text, or "No customer impact recorded yet." Commander and Responder see "Edit impact" and the assistant button "Suggest wording" (SK05). Edited text shows "edited by [name] at [time]".
3. **Internal notes**: a heading with the sub-line "For the response team. Notes are not updates and are not sent anywhere." The note box (Commander and Responder only), the reminder "Don't paste passwords or customer personal data" directly beneath it, an optional assistant button "Tidy note" (SK08), then the notes list, newest first. Each note: text, author, "x min ago" (exact time on hover or tap), "edited by..." if changed, "Edit" and "Withdraw" for Commander and Responder.
4. The notes area is visibly different from the Updates section (different heading, different styling), as required by FR-26.

**Resolved incident:** all edit controls disappear; a line reads "This incident is resolved. Reopen it to add or change information."
**Viewer:** sees everything, no boxes or buttons.
**Empty states:** "No notes yet. Add what you find as you investigate."
**Phone-size screen:** single column; each system is a stacked card; the note box is full width with a large "Add note" button; contact details are large enough to tap; nothing scrolls sideways.

## 7. Wording

| Place | Text |
|---|---|
| Section title | What's broken |
| Buttons | Add system · Add · Remove · Edit impact · Save impact · Cancel · Add note · Edit · Save · Withdraw · Show original · Hide original |
| Sensitive reminder (verbatim) | Don't paste passwords or customer personal data |
| Note box placeholder | What have you found? Added as an internal note. (proposed) |
| Impact box placeholder | What are customers experiencing? (proposed) |
| Last system blocked | An incident needs at least one affected system. (proposed) |
| Empty impact | No customer impact recorded yet. (proposed) |
| Empty notes | No notes yet. Add what you find as you investigate. (proposed) |
| Empty note blocked | Please write something first. (proposed) |
| Withdraw confirmation | Withdraw this note? It will stay visible, struck through. (proposed) |
| Withdrawn marker | withdrawn by [name] at [time] |
| Edited marker | edited by [name] at [time] |
| Not sent | Not sent. Your text is still here. (proposed) |
| Refusal | Only a Commander can add or remove affected systems. (proposed) |
| Locked | This incident is resolved. Reopen it to add or change information. (proposed) |

## 8. Business rules
1. Every affected system shows its owning team and on-call contact (name and how to reach them) taken from the fixed system list.
2. Only Commanders add or remove affected systems; each add and each remove is logged.
3. An incident always keeps at least one affected system; removing the last is blocked with a plain explanation (derived from FR-12 and A4; to be confirmed).
4. A system can be listed once per incident.
5. Commander and Responders edit customer impact; each edit is logged with who and when, and earlier wording stays viewable.
6. Notes are internal observations kept visibly separate from Updates; they never appear in "Copy update" text.
7. A note always shows author and time; it is added at the top of the list.
8. A note cannot be empty and is limited to 2000 characters (proposed) with a visible counter; very long text never breaks the layout.
9. Notes are never deleted. Edit keeps the original viewable; withdraw strikes the note through and shows who and when, with the original still readable (FR-50, FR-51).
10. A withdrawn note cannot be edited; it can only be read.
11. The sensitive-information reminder is always visible beneath the note box. This module does not detect sensitive text (that is SK20).
12. Double-clicking "Add note" creates one note (E4 behaviour, Module 13).
13. While Resolved, systems, impact and notes are read-only (A7).
14. Changes by others appear without refresh; "Remove" and "Add" never stay offered when no longer valid (E9).

## 9. Edge cases

| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E15 | Mistake in a note | Edit or withdraw; original stays viewable (Module 03) | Must |
| E40 | Sensitive information typed into notes | Gentle reminder beside the box; no detection here | Could |
| M07-1 | Commander tries to remove the last affected system (new, please confirm) | Blocked with plain explanation | Must |
| M07-2 | Two people edit the impact text at the same time (new, please confirm) | Last save wins; both edits logged (E8) | Must |
| M07-3 | Responder tries to add or remove a system by a direct address (new, please confirm) | Refused with friendly message | Must |
| M07-4 | Note typed, connection drops (new, please confirm) | "Not sent. Your text is still here." (E21) | Should |
| M07-5 | System added that another active incident also affects (new, please confirm) | No warning; the duplicate warning belongs to declaring only | Should |
| M07-6 | Same note posted twice by double-click (new, please confirm) | One note only | Must |
| M07-7 | Impact text emptied (new, please confirm) | Allowed; shows "No customer impact recorded yet." | Should |

## 10. Timeline entries this module writes
- System added: "Notifications added as an affected system by Arjun" (proposed)
- System removed: "Notifications removed from affected systems by Arjun" (proposed)
- Impact edited: "Customer impact edited by Meera" with old and new wording viewable (proposed)
- Note added: "Karan added a note: "[first 120 characters]"" (proposed)
- Note edited: "Meera edited a note by Karan" (proposed)
- Note withdrawn: "Karan withdrew a note" (proposed); the withdrawn entry stays visible, struck through

## 11. Connections to other modules
- Needs: Module 01 (systems, owner teams, on-call contacts), 02 (roles), 03 (timeline, edit and withdraw behaviour), 06 (the page that hosts this section), 13 (live refresh, not-sent handling).
- Gives: affected systems and impact to Updates and "Copy update" (08), the Dashboard card (04), the Write-up pre-fill (12) and the skills (17, 16, 18, 20).
- Receives: initial systems and impact from the declare form (05).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-07-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 [FR-21] Given the Checkout incident, when anyone opens What's broken, then Payments and Database/Storage show owner team and on-call contact.
- T2 [FR-22, A4] Given Arjun, when he adds Notifications then removes it, then both steps show on the timeline.
- T3 [FR-22, A4] Given only Payments remains, when Arjun tries to remove it, then it is blocked with "An incident needs at least one affected system."
- T4 [FR-22, FR-4] Given Meera (Responder), then she sees no Add system or Remove; when she forces it, then it is refused.
- T5 [FR-23] Given Meera, when she edits customer impact, then the new text shows with "edited by Meera at [time]" and the timeline logs it.
- T6 [FR-24] Given Karan adds a note, then it shows his name and time and is separate from the Updates section.
- T7 [E15, FR-50] Given a wrong note, when Karan withdraws it and confirms, then it stays visible, struck through with who and when, and "Show original" reveals the text.
- T8 [E15, FR-51] Given a note with a typo, when Meera corrects it, then "edited by Meera at [time]" shows and the original is viewable.
- T9 [E40] Given the note box, then the line "Don't paste passwords or customer personal data" is visible beneath it.
- T10 [FR-4, E32] Given Neha (Viewer), then she sees systems, impact and notes with no edit controls; a forced attempt is refused.
- T11 [E8] Given Meera and Karan edit impact at the same time, then last save wins and both edits are logged.
- T12 [E21] Given the connection drops while adding a note, then "Not sent. Your text is still here." shows and the text remains.
- T13 [A7] Given a Resolved incident, then notes, impact and systems cannot be changed.
- T14 [E39] Given a phone-size window, then the section is one column and readable without sideways scrolling.

## 13. Done when
- [ ] Payments and Database show owner team and on-call contact.
- [ ] Commander adds Notifications then removes it; timeline logs both.
- [ ] Responder edits customer impact; edit is logged.
- [ ] A note shows author and time; a withdrawn note stays visible, struck through.
- [ ] Removing the last affected system is blocked with a plain explanation.
- [ ] The reminder "Don't paste passwords or customer personal data" shows near the note box.
- [ ] Notes and Updates are visibly separate.

## 14. Not part of this module
- Editing the systems directory itself (owner teams and contacts are fixed sample data).
- Detecting sensitive information (SK20, Module 15).
- Posting updates (Module 08) and creating actions (Module 09).
- The assistant skills (Module 17); this module only reserves their buttons.

## 15. Assumptions and Open points
**Assumptions used:** A4 (several systems, at least one required), A7 (Resolved is read-only), A8 (withdraw is the way to delete), A10 (local time).

**Open points**
None yet. Real questions found:
1. Who may edit or withdraw a note: any Commander or Responder (proposed, so a wrong or sensitive note can be fixed fast), or only its author plus Commanders?
2. Blocking removal of the last system is derived from FR-12 and A4 and is not stated outright. Please confirm.
3. Should the notes list be newest first (proposed, matching updates) or oldest first?
4. Impact length of 300 characters and note length of 2000 are proposed.
