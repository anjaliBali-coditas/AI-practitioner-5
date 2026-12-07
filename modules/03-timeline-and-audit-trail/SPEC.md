# Spec: Module 03, Timeline & Audit Trail

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 2-4 (build early; others write into it) |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
This module is the automatic, permanent record of everything that happens to an incident, so that nobody has to rebuild the story from memory afterwards. Every other module adds entries to it; nothing is ever deleted, and every change can be traced to a person and a time. It also defines how corrected ("edited") and withdrawn items look everywhere in the app.

## 2. Requirements covered
- FR-35, FR-36, FR-37 (Section 5.4 E), FR-50, FR-51 (Section 5.9)
- Edge cases E8, E15, E19, E38
- Section 2 (Trustworthy record), Section 9 ("x min ago" with exact time)
- Assumptions A8, A10 (A12 and A5 also touch it)

## 3. Who can do what
People never type timeline entries; entries appear as a side effect of what people do.

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| View the timeline (incident page and write-up) | Yes | Yes | Yes | |
| Switch order, filter, jump to latest | Yes | Yes | Yes | Viewing choices only; nothing is changed. |
| Show the original text or edit history of an item | Yes | Yes | Yes | |
| Edit a note, update or action (creates "edited" entry) | Yes | Yes | No | Same people who may add them (proposed). Allowed on resolved incidents too (see Open points). |
| Withdraw a note, update or action | Yes | Yes | No | Asks for confirmation (Section 9). |
| Delete any entry or item | No | No | No | No delete exists anywhere (A8). |
| Edit or withdraw a timeline entry itself | No | No | No | The record is append-only. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Entry time | Yes | Exact moment recorded; shown in viewer's local time | Nobody | |
| Entry person | Yes | A named person from Module 01 | Nobody | The person who did it, never "the assistant". |
| Entry text | Yes | Standard patterns in Section 10 | Nobody | |
| Entry kind | Yes | Used for filters: Update, Note, Action, Role, Status or severity, System, Write-up, Other | Nobody | |
| Assistant-drafted tag | Optional | Shown when accepted assistant content was used | Nobody | G3, G5. |
| Edit history of an item | Automatic | Every saved version with who and when, unlimited | Nobody | Original always kept. |
| Withdrawn mark | Automatic | Who, when, optional reason (up to 200 characters, proposed) | Nobody | Cannot be undone (proposed). |
| Order choice | Default Oldest first | Oldest first / Newest first | Viewer of the timeline | Remembered during the visit (proposed). |
| Filter choice | Default All | All / Updates / Actions | Viewer of the timeline | |

## 5. User flows
**Flow A: Read the timeline (any role)**
1. The person opens an incident page and goes to the Timeline section (or the Write-up, which includes the same timeline).
2. They see entries oldest first. They can switch to newest first, filter, or press "Jump to latest".
3. They hover or tap a time to see the exact time and zone.

**Flow B: Something happens (system step)**
1. A person does something in another module (declares, posts an update, changes status and so on).
2. That module asks this module to add an entry with the person, the time and the standard text.
3. The entry appears for everyone viewing, without refresh (Module 13).

**Flow C: Edit a note or update (Commander or Responder)**
1. The person presses "Edit" on the item, changes the text, presses "Save".
2. The item now shows "edited by [name] at [time]". The old text is kept in "Show history".
3. A new entry is added to the timeline: "[Item] by [author] edited by [name]".

**Flow D: Withdraw an item (Commander or Responder)**
1. The person presses "Withdraw" on a note, update or action.
2. The app asks "Withdraw this? It will stay visible but struck through." with an optional reason.
3. The person confirms; the item shows struck through with "Withdrawn by [name] at [time]". "Show original" still shows the full text.
4. A new timeline entry is added. The item's earlier entry stays and is also shown struck through.

**Flow E: Two people edit the same item (E8)**
1. Meera and Karan both open Edit on the same note.
2. Meera saves first, then Karan. Karan's version is the one shown (last save wins).
3. Both saves are in the history and both appear on the timeline. Karan sees: "Someone else edited this while you were editing. Your version was saved. The earlier version is kept in the history."

**Failure and alternative paths**
- A Viewer attempts Edit or Withdraw: refused (Module 02 wording).
- Saving fails (connection): "Not sent" message and the typed text is kept (Module 13).
- An edited item is withdrawn later: its history stays; the withdrawn mark is added.
- Nothing is changed when "Edit" is saved with identical text: no new entry (proposed).

## 6. Screens and content
**Timeline section (incident page), top to bottom**
1. Heading "Timeline" with entry count and a note "Times shown in your local time ([zone])".
2. Controls: order toggle "Oldest first / Newest first"; filter buttons "All", "Updates", "Actions"; "Jump to latest".
3. Day dividers (for example "Today", "Yesterday", a date) between entries (proposed).
4. Each entry, in one row: time as "x min ago" with exact time on hover or tap; person's name; what happened; small tags "assistant-drafted", "edited", "withdrawn" where they apply.
5. Withdrawn items: text struck through, "Withdrawn by [name] at [time]", "Show original".
6. Edited items: "edited by [name] at [time]", "Show history".
7. When new entries arrive while someone is reading, a small "New entries. Jump to latest" bar appears instead of moving the screen (proposed).

**Empty state:** a brand new incident already has its declaration entry, so the timeline is never empty. If a filter matches nothing: "Nothing to show for this filter."

**In the Write-up:** the complete timeline appears read-only, in the same format.

**Phone-size screen:** single column; entry time and person on one line, text below; controls wrap to two rows; large tap targets; no sideways scrolling.

## 7. Wording
| Where | Wording |
|---|---|
| Section heading | Timeline |
| Order toggle | Oldest first / Newest first |
| Filters | All / Updates / Actions |
| Jump button | Jump to latest |
| Time note | Times shown in your local time ([zone, e.g. IST]) (proposed) |
| Time format | "5 min ago" with exact time on hover or tap, 24-hour clock with zone, e.g. "14:32 IST" (proposed) |
| Edited | edited by [name] at [time] |
| Withdrawn | Withdrawn by [name] at [time] |
| Show buttons | Show original / Show history (proposed) |
| Edit / Withdraw buttons | Edit / Withdraw |
| Withdraw confirm | "Withdraw this? It will stay visible but struck through." Buttons: "Withdraw" and "Keep it" (proposed) |
| Reason field | "Reason (optional)" (proposed) |
| Simultaneous edit notice | "Someone else edited this while you were editing. Your version was saved. The earlier version is kept in the history." (proposed) |
| Empty filter | "Nothing to show for this filter." (proposed) |
| Assistant tag | "assistant-drafted" |
| New entries bar | "New entries. Jump to latest" (proposed) |

## 8. Business rules
1. The timeline is append-only. No screen or action deletes, edits or hides an entry.
2. Every entry has a time, a person and text. Entries made automatically (such as the sample data) name the person who caused them.
3. Other modules add entries through this module; they never change past entries.
4. Entries are ordered by the moment they truly happened. Entries at the same moment keep the order in which they were saved.
5. Order default is oldest first, with a toggle to newest first.
6. Times show as "x min ago" with exact time on hover or tap, in the viewer's local time with the zone named (A10, E19). The stored order never depends on the viewer's zone.
7. The filter "Updates" shows only entries about updates; "Actions" shows only entries about actions (created, changed, completed, reassigned, withdrawn). "All" shows everything.
8. A note, update or action can be edited or withdrawn; the original text always stays viewable (FR-50).
9. An edited item always shows "edited by [name] at [time]" (FR-51); if edited more than once, the latest editor is shown and the full list is in the history.
10. A withdrawn item stays visible, struck through, with who and when; it cannot be un-withdrawn or edited (proposed). A correct replacement is added as a new item.
11. Withdrawing asks for confirmation; ordinary edits do not.
12. Two people editing the same item: last save wins, both saves are in the history and both appear on the timeline (E8).
13. Accepted assistant-drafted content is recorded with the person as author plus the "assistant-drafted" tag (G3, G5).
14. A resolved incident's notes and updates can still be corrected or withdrawn, so the record stays accurate (proposed; needed for demo step 13).
15. The timeline is included, read-only, in the write-up view (FR-37).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E8 | Two people edit the same thing at once | Last save wins; both changes logged and kept in history | Must |
| E15 | A note or update has a mistake | Edit or withdraw; original stays viewable | Must |
| E19 | Time zones | Local time with zone shown; true order kept | Should |
| E38 | Very long timeline | Easy scrolling; "Jump to latest"; filters Updates / Actions | Should |
| N1 | Sensitive information pasted in a note by mistake | Withdraw it. The original stays in the history and can still be opened by any signed-in person, because nothing is ever deleted (new, please confirm) | Must |
| N2 | An item is withdrawn after being edited | History stays complete, then the withdrawn mark is added (new, please confirm) | Should |
| N3 | Someone tries to remove a timeline entry | No control exists; refused if attempted another way (new, please confirm) | Must |
| N4 | Viewer opens the timeline while an entry is being added | Entry appears live; reading position does not jump (new, please confirm) | Should |
| N5 | Incident spans midnight or several days | Day dividers keep it readable (new, please confirm) | Could |
| N6 | An entry's person is the same as another's | Allowed; same person may appear many times (new, please confirm) | Must |
| N7 | Two entries have the same time to the second | Shown in the order they were saved (new, please confirm) | Must |

## 10. Timeline entries this module writes
This module itself writes these:

| Event | Entry text | Kind |
|---|---|---|
| Item edited | "[Update / Note / Action] by [author] edited by [name]" | Same as the item |
| Item withdrawn | "[Update / Note / Action] by [author] withdrawn by [name]. Reason: [text]" (reason sentence only if given) | Same as the item |

**Standard wording for entries written by other modules** (fixed here so the timeline reads the same everywhere; names are shown as first names, as in the requirements' examples; patterns beyond the ones given in Section 5 are proposed):
| Event | Entry text | Written by |
|---|---|---|
| Declared | Incident declared by [name] at [time], severity [X]. | 05 |
| Took command | [name] took command | 05, 06 |
| Role assigned | [name] assigned as [role] by [name] | 06 |
| Severity changed | SEV3 → SEV1 by [name] | 10 |
| Status changed | Status changed from [A] to [B] by [name]. Reason: [text] | 10 |
| Systems | [System] added as an affected system by [name] / [System] removed from affected systems by [name] | 07 |
| Title or impact edited | Title changed from "[old]" to "[new]" by [name] / Customer impact edited by [name] | 06, 07 |
| Note added | Note added by [name]: [text] | 07 |
| Update posted | Update posted by [name]: [text] (with the status and severity at that moment) | 08 |
| Action created | Action created by [name]: [title], owner [name], [priority] priority | 09 |
| Action changed | Action "[title]" moved to [status] by [name] / reassigned from [name] to [name] by [name] | 09 |
| Resolved | Incident resolved by [name]. Total time: [duration] | 11 |
| Reopened | Incident reopened by [name]. Reason: [text] | 11 |
| Write-up | Write-up saved as Draft by [name] / Write-up marked Final by [name] / Write-up edited by [name] | 12 |
| Assistant used | Same entry as the person's action, with the "assistant-drafted" tag and the skill name, e.g. "Update posted by Meera: [text]" with tag "assistant-drafted (Draft update)" | 15 to 20 |

## 11. Connections to other modules
- **Needs from Module 01:** people names and the pre-loaded sample timelines. **From Module 02:** who is signed in and the role check for edit and withdraw.
- **Gives to Modules 05 to 12:** the way to add entries and the standard wording above; the edited and withdrawn display for notes, updates and actions.
- **Gives to Module 12:** the full timeline for the write-up; to Module 20 skills (Timeline narrative) the content to summarise.
- **Works with Module 13:** live appearance of new entries and the handling of simultaneous edits.
- **Works with Module 14:** time display and layout rules.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-03-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. **Entries are added.** Given Meera declares an incident, posts an update, adds a note and creates an action, when the timeline is opened, then four entries appear with her name and the time. *Proves: FR-35, FR-36.*
2. **Every event type.** Given status change, severity change, role assignment, system change, action completion, resolve, reopen and write-up save each done once, then each adds an entry in the standard wording. *Proves: FR-35.*
3. **Severity wording.** Given Arjun changes severity SEV3 to SEV2, then the entry reads "SEV3 → SEV2 by Arjun". *Proves: FR-40, FR-35.*
4. **Order toggle.** Given a timeline with several entries, when "Newest first" is chosen, then the order reverses; choosing "Oldest first" restores it. *Proves: FR-35.*
5. **Filters.** Given the live incident, when "Updates" is chosen, then only update entries show; when "Actions" is chosen, only action entries show. *Proves: E38.*
6. **Jump to latest.** Given a long timeline, when "Jump to latest" is pressed, then the newest entry is shown. *Proves: E38.*
7. **No delete.** Given any role, when looking at timeline entries, notes, updates and actions, then no Delete control exists. *Proves: FR-36, FR-50, A8.*
8. **Withdraw keeps the original.** Given Karan withdraws his note and confirms, then it is struck through with "Withdrawn by Karan at [time]" and "Show original" shows the full text. *Proves: FR-50, E15.*
9. **Edit shows editor.** Given Meera edits an update, then it shows "edited by Meera Iyer at [time]" and history shows the earlier text. *Proves: FR-51, E15.*
10. **Simultaneous edit.** Given Meera and Karan edit the same note and both save, then the later save is shown, history holds both, and two edit entries are on the timeline. *Proves: E8.*
11. **Viewer cannot edit or withdraw.** Given Neha views a note, then no Edit or Withdraw button is shown, and an attempt is refused. *Proves: FR-4, Sec 3.3.*
12. **Time display.** Given any entry, then it shows "x min ago" and the exact time with zone on hover or tap. *Proves: A10, E19, Sec 9.*
13. **Timeline in write-up.** Given the resolved incident's write-up, then the full timeline is shown. *Proves: FR-37.*
14. **Assistant tag.** Given a Draft update accepted by Meera, then the entry names Meera and carries the "assistant-drafted" tag. *Proves: G3, G5.*
15. **Live entry.** Given Neha is viewing, when Priya posts an update, then the entry appears without refresh. *Proves: FR-35, E9.*

## 13. Done when
- [ ] Declaring, changing severity/status, assigning a role, adding an update/note/action, completing an action, resolving, reopening and saving a write-up each add an entry.
- [ ] A withdrawn note shows struck through with who/when and its original text can still be read.
- [ ] Edited items show "edited by ... at ...".
- [ ] Order toggle works; filters work; times show "x min ago" and exact time.
- [ ] Timeline is on the incident page and in the write-up.
- [ ] No delete exists anywhere; both saves of a simultaneous edit are logged.

## 14. Not part of this module
- Deleting anything.
- Exporting the timeline to files (Section 11).
- Writing the content of entries other than edit and withdraw (the owning modules do that).
- The narrative summary of the timeline (Module 20).

## 15. Assumptions and Open points
**Assumptions**
- A5 Any Responder may update any action; changes are logged.
- A8 "Withdraw" is the way to "delete".
- A10 Times shown in each viewer's local time.
- A12 The incident title can be edited by Commander or Responders (logged).

**Open points**
None yet, apart from:
1. **Who may edit or withdraw (proposed).** The requirements do not say. Proposed: any Commander or Responder, for any note, update or action. Alternative: only the author or a Commander.
2. **Resolved incidents.** A7 and E26 say resolved incidents are read-only except write-up and follow-ups, but demo step 13 withdraws a note after resolving. Proposed: correcting or withdrawing is allowed on resolved incidents.
3. **Un-withdraw (proposed).** Not possible; a new item is added instead.
4. **First names in entries.** The examples use first names ("Priya assigned as Scribe by Arjun"); full names would be needed if two people shared a first name.
5. **Setting "next update due" (FR-28)** is not in the list of logged events; proposed to log it as "Next update due set to [time] by [name]" (Module 08 to confirm).
