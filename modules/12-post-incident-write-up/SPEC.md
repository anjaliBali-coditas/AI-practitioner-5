# Spec: Module 12, Post-Incident Write-up

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 6 |
| **Priority** | Must (print view is Could) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Document what happened: facts built automatically from the incident record, plus a short form the team fills in, so nobody has to reconstruct the story from memory. The write-up becomes the permanent record of each resolved incident.

## 2. Requirements covered
- FR-45 to FR-49 (Section 5.8); FR-47 draws on FR-35 to FR-37 (timeline) and E10 (highest severity reached).
- E27, E28, E29, and E22 (flagging open incident actions) from Section 7.
- Screen 5 in Section 8. Section 6 ("Write-up: the fields in 5.8, status Draft/Final, edit history").
- A7 (resolved incidents are read-only except the write-up and follow-ups).
- Permissions rows in Section 3.3: "Fill in the post-incident write-up"; "Sign in and view all..." for read access.

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| Open and read the write-up, facts and timeline | Yes | Yes | Yes | Also on an active incident, with a notice (E27). |
| Type in the write-up form | Yes | Yes | No | |
| Save as Draft | Yes | Yes | No | |
| Mark as Final | Yes | Yes | No | Only once the incident is Resolved (proposed). |
| Edit a Final write-up | Yes | Yes | No | Each edit is logged (E28). |
| Add a Follow-up action from the write-up | Yes | Yes | No | Created through Module 09. |
| Use "Print view" | Yes | Yes | Yes | Could (FR-49). |
| Draft write-up (SK17), Suggest follow-ups (SK14) | Yes | Yes | No | Offered here by Modules 20 and 19. |
| Timeline narrative (SK16), Leadership summary (SK18) | Yes | Yes | Yes | Read-only skills. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Summary (what happened) | Yes for Final | Up to 3000 characters (proposed); empty by default | Commander, Responder | Where "False alarm" is written (E29). |
| Root cause | Yes for Final (proposed) | Up to 3000 characters (proposed); empty by default | Commander, Responder | Never filled in by the app. May be left blank in a Draft. May say "Not known yet". |
| Customer impact | No | Up to 3000 characters (proposed); pre-filled from the incident's customer impact the first time the write-up opens | Commander, Responder | Editing here does not change the incident's own impact text, and later changes there do not overwrite this (proposed). |
| What went well | No | Up to 3000 characters (proposed) | Commander, Responder | |
| What could be better | No | Up to 3000 characters (proposed) | Commander, Responder | |
| Follow-up actions | No | Shows all Follow-ups for this incident | Via Module 09 | Title, owner, priority, due, status. Can add more. |
| Write-up status | Automatic | Not started, Draft, Final | Commander, Responder (by saving) | Starts as "Not started". |
| Edit history | Automatic | Who and when for every save of a Final write-up; previous text viewable (proposed) | Nobody | FR-48, FR-51. |
| Auto facts (read-only) | Automatic | See flow 1 | Nobody | Never typed by hand. |

Auto facts: declared time; resolved time; duration; reopened N times; current severity; highest severity reached; systems affected (with owning team); people involved (everyone who holds or held an incident role, or posted an update, note or action: proposed); number of updates (not counting withdrawn ones: proposed); urgent actions still open when resolved; the full timeline.

## 5. User flows
**Flow 1: Open the write-up**
1. Any signed-in person opens the incident and chooses the "Write-up" tab or section.
2. The facts panel shows the auto facts from the record. For an active incident, resolved time reads "Not resolved yet", duration reads "Running: [time]", and a notice shows (E27).
3. First time only: Customer impact is pre-filled from the incident. Everything else is empty.

**Flow 2: Fill in and save a Draft (Commander or Responder)**
1. Person types in any field; a counter shows beside each. Skill buttons sit beside the form (Draft write-up and others), results appear in the shared review panel (Module 15) and only land in the form when the person chooses "Use this"; nothing is saved by a skill.
2. Person clicks "Save draft". Status becomes Draft; a timeline entry is added. Blank fields are allowed.
3. Failure: connection lost. "Not sent" shows and the typed text stays (Module 13).

**Flow 3: Mark as Final**
1. Incident is Resolved. Person clicks "Mark as final".
2. If Summary or Root cause is blank, the app shows "Please add a summary before marking this final." or "Please add a root cause (or write 'Not known yet') before marking this final." and does not change status (proposed).
3. Otherwise status becomes Final, a timeline entry is added, and "Finalised by [name] at [time]" shows.
4. On an active incident the button is disabled with the hint "Available once the incident is resolved."

**Flow 4: Edit a Final write-up (E28)**
1. Person edits any field and clicks "Save changes". The write-up stays Final.
2. The edit history gains "Edited by [name] at [time]" and the timeline gains an entry. Previous text can be viewed from the history (proposed).
3. Two people editing at once: last save wins; both saves are logged (Module 13, E8).

**Flow 5: Follow-up actions**
1. The section lists Follow-ups already created, with owner, priority, due time and status, plus "Add follow-up".
2. "Add follow-up" opens the normal action form with Type fixed to Follow-up. Created follow-ups appear here and in the Actions section at once.
3. Follow-ups can be added and updated after Resolved (A7). Open follow-ups stay open and visible.

**Flow 6: Viewer**
1. Viewer opens the same screen, sees all facts, fields as plain text, follow-ups and timeline, and no form controls. Skills shown are Timeline narrative and Leadership summary only.

**Flow 7: Print view (Could)**
1. Anyone clicks "Print view". A clean page shows facts, written sections, follow-ups and timeline, without buttons or skills, labelled "Draft" or "Final".

## 6. Screens and content
Top to bottom:
1. **Header:** incident title, severity badge, status step indicator, write-up status tag (Not started / Draft / Final).
2. **Notices (only those that apply):** "Incident still active" (E27); "Incident reopened since this write-up was finalised"; "N urgent actions were still open when this incident was resolved" with the list (E22); "False alarm" hint when the incident was resolved in under 10 minutes (proposed).
3. **Facts panel** (read-only, grouped as two short columns on a laptop, one on a phone).
4. **Skill buttons row:** Draft write-up, Timeline narrative, Leadership summary, Suggest follow-ups; each with the small help hint (Module 15). Hidden or limited by role.
5. **Form:** Summary, Root cause, Customer impact, What went well, What could be better; each with label, counter and a one-line placeholder. Fields a skill drafted that need a human judgement carry "Needs your confirmation" until edited or confirmed.
6. **Follow-up actions** list with "Add follow-up".
7. **Buttons:** "Save draft", "Mark as final" (or "Save changes" when Final), "Print view".
8. **Edit history** (collapsed list) and **Timeline** (oldest first with the usual order toggle).

Empty states: no follow-ups: "No follow-ups yet. Add things that would help prevent a repeat." No updates: facts show "Updates: 0". Not started: "Write-up not started."
Phone: single column; facts first, then form, follow-ups, timeline; buttons full width; no sideways scrolling.

## 7. Wording
| Place | Text |
|---|---|
| Active notice | "Incident still active. This write-up may change as things develop." (E27, proposed text) |
| Buttons | "Save draft" · "Mark as final" · "Save changes" · "Add follow-up" · "Print view" (proposed) |
| Final-disabled hint | "Available once the incident is resolved." (proposed) |
| Status tags | "Not started" · "Draft" · "Final" |
| Placeholders (proposed) | Summary: "What happened, in a few sentences. If this was a false alarm, say so here." Root cause: "What caused it, only if it is known. It is fine to write 'Not known yet'." What went well: "What helped us respond well?" What could be better: "What would have made this easier?" |
| Missing field (proposed) | "Please add a summary before marking this final." |
| Open actions notice (proposed) | "N urgent actions were still open when this incident was resolved." |
| Saved (proposed) | "Draft saved." · "Marked as final." · "Changes saved." |
| Root cause from a skill | "Not stated: please complete" (Module 20) |
| Judgement marker | "Needs your confirmation" (Module 20) |
| Reminder near boxes | "Don't paste passwords or customer personal data" |

## 8. Business rules
1. Auto facts are computed from the record each time the screen opens and update live; they cannot be edited.
2. Highest severity reached is the most severe level the incident ever held, including levels after reopening (E10).
3. The write-up can be opened and drafted at any time, but "Mark as final" is available only when the incident is Resolved (proposed).
4. Customer impact is pre-filled once, on first opening; it is then the write-up's own text.
5. Root cause is never filled in by the app or a skill unless it was stated in a note or update; a blank is valid in a Draft.
6. Final needs a non-blank Summary and Root cause (proposed).
7. Editing a Final write-up is allowed to Commander and Responder; every save is logged with who and when.
8. Draft write-ups can also be saved repeatedly; each save adds a timeline entry.
9. Open incident actions at resolve are listed on the write-up and stay flagged even if they are later completed after a reopen (E22).
10. Open follow-ups are always shown in the follow-up section regardless of status of the incident.
11. Viewers get no form controls, and any attempt to save as a Viewer is refused.
12. The write-up stays after a reopen; the same write-up continues to apply to the one story (E25).
13. Nothing a skill drafts is stored until the person saves (G1).
14. The timeline shown is the complete incident timeline, same entries and order toggle as the incident page.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E27 | Opened for an unresolved incident | Viewable and draftable with a clear "incident still active" notice | Should |
| E28 | Final write-up edited | Allowed; edit logged with who and when | Should |
| E29 | False alarm | Person writes "False alarm" in the summary; hint shown for very quick resolves | Should |
| E22 | Open incident actions at resolve | Listed and flagged in the write-up | Must |
| N12-1 | Two people edit the write-up together | Last save wins; both saves logged (E8) (new, please confirm) | Must |
| N12-2 | Incident reopened after Final | Notice shown; write-up stays; Final status kept until someone edits (new, please confirm) | Should |
| N12-3 | Very long text pasted | Counter shows; over the limit blocks saving with a clear message; nothing lost (new, please confirm) | Should |
| N12-4 | Viewer opens an edit link | Refused: "You can read this write-up but not change it." (new, please confirm) | Must |
| N12-5 | Sensitive-looking text saved | Warning from SK20 before saving; person decides (Module 15) (new, please confirm) | Should |
| N12-6 | Incident with no updates or notes | Facts still correct (updates: 0); write-up allowed (new, please confirm) | Should |

## 10. Timeline entries this module writes (wording proposed)
- "Write-up saved as Draft by [name]."
- "Write-up marked as Final by [name]."
- "Write-up edited by [name] after it was marked Final."
- When assistant-drafted text was used: " (assistant-drafted using [skill name])" is added (Module 15).
Follow-up actions created here write their own entries (Module 09).

## 11. Connections to other modules
- **Needs:** Module 11 (resolved time, duration, reopen count, frozen list of open actions); Module 09 (follow-ups, create-follow-up form); Module 03 (timeline and entries); Module 10 (highest severity reached); Module 13 (live facts, Not sent); Module 14 (look); Module 15 (review panel and tags).
- **Gives:** Permanent record of each resolved incident; Past incidents list may link to it; skill entry points for Modules 19 and 20.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-12-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. Given the resolved sample "Search results slow for some users", when Neha opens the write-up, then she sees declared and resolved times, duration of about 45 minutes, SEV3, highest severity, systems, people, update count, full timeline, and the finished write-up with no edit controls. (FR-45, FR-47, permission, E32)
2. Given Meera (Responder) opens the write-up of a resolved incident, when she types a Summary and clicks "Save draft", then status is Draft and the timeline shows it. (FR-48)
3. Given a Draft, when Meera clicks "Mark as final", then status is Final; when she then edits Root cause and saves, then the edit history shows her name and time. (FR-48, E28)
4. Given Root cause is blank, when she clicks "Mark as final", then she is asked to complete it and status stays Draft. (FR-46, rule 6 proposed)
5. Given the live "Checkout payments failing" incident, when Karan opens the write-up, then "Incident still active" shows and "Mark as final" is unavailable. (FR-45, E27)
6. Given the incident was resolved with one incident action open, then the write-up lists it as still open at resolve time. (E22)
7. Given one follow-up is open, then it appears in the follow-up section, and Meera can add another. (FR-46, A7)
8. Given severity went SEV3 to SEV1 to SEV2, then the facts show SEV2 current and SEV1 as highest reached. (FR-47, E10)
9. Given a Viewer tries to save the write-up through any route, then it is refused. (FR-4, permission)
10. Given Priya and Meera save the same field together, then the later save is shown and both are logged. (E8)
11. Given the incident resolved in 4 minutes, then the false-alarm hint shows and "False alarm" can be typed in the summary. (E29)
12. Given the skills are unavailable, then the form still works end to end. (G7)
13. Given an incident is reopened after Final, then the reopened notice shows. (E25)

## 13. Done when
- [ ] Resolved sample incident shows all auto facts correctly.
- [ ] A Responder saves a Draft, then marks Final; editing afterwards is logged.
- [ ] Open follow-ups appear in the Follow-up section; open incident actions at resolve are flagged.
- [ ] Viewer can read but not edit.
- [ ] An unresolved incident shows the "incident still active" notice.
- [ ] Customer impact is pre-filled and editable.
- [ ] Print view (Could) shows a clean page.

## 14. Not part of this module
- PDF or Word export (Section 11).
- Reports across incidents.
- Writing the drafts themselves (Modules 19, 20); this module only hosts the buttons and the form.

## 15. Assumptions and Open points
**Assumptions:** A7. A13 to A17 apply where skills are offered here.

**Open points**
None yet.
- Does Final require Summary and Root cause to be filled? (Proposed: yes; "Not known yet" is acceptable text.)
- May Final be set on an active incident? (Proposed: no.)
- Should previous versions of an edited write-up stay viewable (Section 5.9 says this for notes, updates and actions)? (Proposed: yes.)
- Can a Final write-up return to Draft? (Proposed: no; it stays Final and edits are logged.)
- Who counts as "people involved"? (Proposed: anyone holding or having held a role, or having posted an update, note or action.)
- Should the false-alarm hint use 10 minutes as the cut-off?
