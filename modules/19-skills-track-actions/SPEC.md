# Spec: Module 19, Skills: Track Actions

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Should / Could |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Helpers that turn messy information into clear actions and keep loose ends visible. The Action extractor reads pasted notes and proposes actions, the Follow-up suggester proposes ways to prevent a repeat once a cause is known, and the Action chaser summarises what is overdue, unowned or stuck. Nothing is created, assigned or changed until a person accepts it.

## 2. Requirements covered
- Section 12.3 D (SK13, SK14, SK15); Section 12.2 (G1-G12, restated in section 8); Section 12.5 (SE13, SE14, plus SE1, SE2, SE3, SE5, SE6, SE7, SE8, SE10, SE16); Section 12.6.
- Section 3.3 (skill rows); Section 5.4 D (FR-30 to FR-34); Section 5.6 (FR-41 to FR-43); Section 5.8 (FR-46); E13, E18, E22, E23.
- Assumptions A5, A13 to A17 (Section 15).

## 3. Who can do what
| Skill | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| SK13 Action extractor | Yes | Yes | No |
| SK14 Follow-up suggester | Yes | Yes | No |
| SK15 Action chaser | Yes | Yes | No |

Accepting a proposal creates an action in the normal way; any Commander or Responder may create actions (Section 3.3). Owners are picked from the user list; Viewers cannot own actions. Reassigning an existing action stays Commander-only.

## 4. Skill cards

**Sample record used in worked examples (assumed; see Open points).** *Checkout payments failing* (SEV1, Identified, Commander Priya Nair, time "now" is 14:45), with actions: (1) "Roll back the faulty database change", Karan Shah, High, In progress, Incident action; (2) "Confirm payments are processing after the rollback", Meera Iyer, High, To do, due 14:40, Overdue, Incident action; (3) "Tell the support team about the problem", Priya Nair, Medium, Done; (4) "Confirm which systems are affected", Meera Iyer, High, Done; (5) "Review how database changes are approved", Arjun Mehta, Medium, To do, Follow-up. The 14:32 update records the cause as a failed database change. Users: Priya Nair, Arjun Mehta, Meera Iyer, Karan Shah, Neha Kapoor (Viewer, cannot own actions). *Search results slow for some users* (Resolved 10:50, no cause recorded, one follow-up).

### SK13 Action extractor (Should)
| Field | Content |
|---|---|
| **Name** | Action extractor (button: "Paste notes to find actions") |
| **Job** | Reads pasted notes or chat text and proposes action items for the person to accept one by one. |
| **When it's offered** | Actions section header. |
| **What it uses** | The pasted text; the user list (to match named owners); the incident's existing actions (to spot duplicates). |
| **What it gives back** | A list of up to 10 proposed actions, each with title, owner, priority, type and an optional due time. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Nothing is created until the person accepts that proposal. Owner is filled only when a user is clearly named in the pasted text; otherwise "Unassigned". Never guesses a person. Possible duplicates are flagged, not removed. Type and priority follow the wording of the text, not guesses about the incident. Pasted text is not stored as a note by the skill. |

**Output format.** One row per proposed action, in the order found in the text. Each row: **Title** (at most 12 words, starts with a verb); **Owner** (a user's name or "Unassigned"); **Priority** (High if the text says urgent, now, immediately or blocking; Low if it says later, eventually or nice to have; otherwise Medium); **Type** (Follow-up if the text says later, prevent or after; otherwise Incident action); **Due** (only if a time is stated; otherwise blank); optional flag **Possible duplicate of: [existing action title, owner, status]**; the line **Needs your confirmation** on Priority and Type when they were not stated. Each row has **Use this**, **Edit**, **Discard**. The panel has **Try again** and **Discard all**.

Pasted text: "Karan to roll back the database change. Need someone to work out how many orders failed, urgent. Later we should add a check before database changes go live."
> **Proposed actions (3)** (Drafted by assistant)
> 1. **Roll back the database change.** Owner: Karan Shah. Priority: Medium (Needs your confirmation). Type: Incident action (Needs your confirmation). *Possible duplicate of: "Roll back the faulty database change", Karan Shah, In progress.* Use this · Edit · Discard
> 2. **Work out how many orders failed.** Owner: Unassigned. Priority: High (the text says urgent). Type: Incident action. Use this · Edit · Discard
> 3. **Add a check before database changes go live.** Owner: Unassigned. Priority: Low (the text says later). Type: Follow-up. Use this · Edit · Discard

**Good looks like:** One row per task in the text; names matched to real users; "Unassigned" when no one is named; the duplicate clearly flagged. **Bad (never):** Creating actions by itself; naming "Meera" as owner because she is Comms lead; inventing a due time; turning a theory ("maybe the cache") into an action; blame wording in a title ("Fix Karan's change").
**Behaviour when information is missing:** No tasks found: "No actions found in this text." Text empty: the button does nothing and asks "Paste some notes first." (proposed). A named person who is not a user (for example "Sam"): owner "Unassigned" and the line "Sam is not a user in this app." A team named instead of a person ("Payments Team"): "Unassigned" with "Owner must be a person."

### SK14 Follow-up suggester (Should)
| Field | Content |
|---|---|
| **Name** | Follow-up suggester (button: "Suggest follow-ups") |
| **Job** | After a cause is known, suggests follow-up actions that would help prevent a repeat (not urgent fixes). |
| **When it's offered** | In the prompt after resolving, and in the write-up's follow-up area. Also usable earlier once a cause is recorded. |
| **What it uses** | The recorded cause (from notes and updates), what could be better as recorded, the existing actions and follow-ups, affected systems. |
| **What it gives back** | Up to 5 proposed follow-ups, each tied to a recorded line. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Type is always Follow-up, never Incident action. Owner is always "Unassigned" (never guessed). Each suggestion shows "Because:" with the recorded line it came from. If no cause is recorded it says so and proposes nothing. Existing similar follow-ups are flagged. Never creates anything by itself. |

**Output format.** Rows: **Title** (verb first, at most 12 words), **Type:** Follow-up, **Owner:** Unassigned, **Priority:** Medium (Needs your confirmation), **Because:** (short quote with source and time), optional **Possible duplicate of**. Each row: **Use this**, **Edit**, **Discard**.
> **Suggested follow-ups (2)** (Drafted by assistant)
> 1. **Add a check before database changes go live.** Because: the 14:32 update says the cause was a failed database change. Possible duplicate of: "Review how database changes are approved", Arjun Mehta, To do. Use this · Edit · Discard
> 2. **Agree how database changes are rolled back.** Because: the 14:32 update says the team is rolling the change back. Use this · Edit · Discard

**Good looks like:** Preventive, specific, tied to the record, typed Follow-up. **Bad (never):** An urgent fix presented as a follow-up; "Retrain the team"; naming a person as the reason; a suggestion with no source.
**When information is missing:** Search results slow for some users: "No cause recorded yet, so no follow-ups are suggested. Add the cause in a note or update, then try again. 1 follow-up already exists: [title]." Competing causes (SE4): each is shown as a possibility; follow-ups are offered per possibility and labelled that way.

### SK15 Action chaser (Could)
| Field | Content |
|---|---|
| **Name** | Action chaser |
| **Job** | Summarises overdue, unowned and stuck actions and suggests who to ask. |
| **When it's offered** | Button in the Actions section header; a small count on the incident card on the Dashboard ("1 action needs chasing"). |
| **What it uses** | All actions on the incident with owner, due time, status and when the status last changed. |
| **What it gives back** | Up to three short groups with a suggested person to ask for each. |
| **Who can use it** | Commander, Responder (the card count is hidden from Viewers). |
| **Rules** | Summary only; changes nothing. "Stuck" means In progress or To do with no change for 60 minutes (proposed). Suggests the owner as who to ask; for unowned actions suggests the incident Commander. Wording is neutral ("waiting for"), never "late because of". |

**Output format.** Three groups in this order, each with at most 5 lines; empty groups say "None": **Overdue**, **Unowned**, **Stuck**. Each line: action title, owner, how long, and "Ask: [name]". Closed with one line of counts.
> **Overdue:** "Confirm payments are processing after the rollback", Meera Iyer, due 14:40 (5 min ago). Ask: Meera Iyer.
> **Unowned:** None.
> **Stuck:** None.
> Counts: 2 open incident actions · 1 follow-up open.

**Good looks like:** Short, accurate, neutral, ready to act on. **Bad (never):** Reassigning anything; "Karan is not doing his job"; listing Done actions.
**When information is missing:** No actions: "No actions on this incident yet." Everything on track: "Nothing needs chasing."

## 5. User flows
**Flow A, Action extractor.** 1. In the Actions section select **Paste notes to find actions**. 2. A box opens; paste text and select **Find actions**. 3. The panel lists proposals tagged "Drafted by assistant". 4. For each row, **Use this** creates that one action (owner, priority, type and due time as shown) through the normal create-action step; **Edit** opens the row for changes first; **Discard** removes the proposal. 5. **Try again** reads the text again; **Discard all** closes the panel. 6. Each created action appears in the list and on the timeline (section 10). Rows not accepted leave no trace except the skill-use record.
*Duplicate path:* a flagged row can still be accepted; the person decides.
*Failure:* if unavailable, the message in section 7 shows; the normal "Add action" form works. The pasted text stays in the box.

**Flow B, Follow-up suggester.** 1. After resolving, in the write-up prompt select **Suggest follow-ups** (or use it in the write-up). 2. Panel lists up to 5. 3. Accept, edit or discard each. 4. Accepted ones are created as Follow-up, Unassigned, and appear in the write-up's follow-up list. Resolving is never blocked by this (G7).

**Flow C, Action chaser.** 1. Select **Chase actions** in the Actions header (or the count on the card). 2. Panel shows groups. 3. **Copy text** copies the summary; **Try again**; **Discard**. Nothing is changed.

**Shared:** if the actions list changes while a panel is open, "Incident has changed since this was drafted: refresh?" appears (SE6). Repeating is allowed (SE8). If someone else accepts the same proposal at once, the second acceptance is flagged "Possible duplicate" (SE7).

## 6. Screens and content
- **Actions section header:** "Paste notes to find actions" and "Chase actions" (proposed label) buttons beside the counts line.
- **Review panel for extractor and suggester:** a list of rows; each row has its own three choices; the panel footer has Try again and Discard all. Possible duplicates have a visible badge "Possible duplicate".
- **Resolve step and write-up:** "Suggest follow-ups" button next to the follow-up list.
- **Dashboard card:** small text "N actions need chasing" for Commander and Responder.
- **Mobile:** each proposal is a full-width card; choices stacked; no sideways scrolling.

## 7. Wording
- Buttons: "Paste notes to find actions", "Find actions" (proposed), "Suggest follow-ups" (proposed), "Chase actions" (proposed), "Use this", "Edit", "Try again", "Discard", "Discard all" (proposed), "Copy text" (proposed).
- Tag: "Drafted by assistant"; once created, the action shows who created it and "assistant-drafted".
- Verbatim: "Unassigned"; "Needs your confirmation"; "Not known yet"; "Incident has changed since this was drafted: refresh?".
- Hints (proposed): Extractor: "Reads the text you paste and proposes actions. It never creates or assigns anything until you accept, and never guesses an owner." Suggester: "Proposes follow-ups from the cause that has been recorded. It does not invent causes." Chaser: "Lists overdue, unowned and stuck actions. It changes nothing."
- Not enough information: "No actions found in this text." / "No cause recorded yet, so no follow-ups are suggested." / "Nothing needs chasing." / "Possible duplicate of: [title]".
- Unavailable (proposed): "The assistant isn't available right now. You can carry on without it."

## 8. Business rules
1. No action is created, edited, reassigned or closed until the person accepts that specific proposal (G1).
2. Proposals use only the pasted text and the incident; unknowns say "Not known yet" or are left blank (G2).
3. Proposals show "Drafted by assistant"; accepted actions carry an "assistant-drafted" tag (G3).
4. Each proposal can be edited, discarded, or retried (G4, SE2).
5. Each accepted action adds a timeline entry naming the person and the skill (G5).
6. Viewers cannot use these skills; attempts are refused (G6, SE10).
7. Adding actions by hand, resolving and the write-up work whether or not these skills are available (G7, SE3).
8. Titles are calm, plain and blame-free and never name a person as at fault (G8).
9. Every row always has the same fields in the same order (G9).
10. Passwords, keys and customer personal details in pasted text are not copied into titles; the person is warned (G10, SE5).
11. A working indicator shows (G11).
12. Skills work on every incident and system from every entry point (G12).
13. Owner is never guessed. A person is named only if the pasted text names a user; otherwise "Unassigned" (SE14).
14. A proposal matching an existing action is flagged "Possible duplicate"; the person decides (SE13).
15. Follow-up suggestions are always typed Follow-up and never Incident action.
16. Follow-ups are suggested only when a cause is recorded; each shows the recorded line it came from.
17. Accepting one proposal never accepts others; there is no "accept all".
18. A proposed action cannot be owned by a Viewer; such a named person becomes "Unassigned".
19. After Resolved, only follow-ups can be created from accepted proposals; incident actions cannot (A7, E26) (proposed).
20. The chaser lists but never changes owners, dates or status.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Not enough information | Say what is missing; minimal honest result | Must |
| SE2 | Output wrong or misleading | Edit, Try again or Discard; nothing created | Must |
| SE3 | Skill unavailable | Friendly message; manual add-action works | Must |
| SE5 | Sensitive text in pasted notes | Warn; do not copy it into titles | Should |
| SE6 | Actions change while panel open | "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people use the skill at once | Each has own proposals; second creation flagged as possible duplicate | Should |
| SE8 | Repeated use | Allowed; previous result stays until discarded | Should |
| SE10 | Viewer tries a skill | Not shown; refused | Must |
| SE13 | Proposal duplicates an existing action | Flagged "Possible duplicate"; person decides | Should |
| SE14 | Owner cannot be identified | Left "Unassigned"; never guessed | Must |
| SE16 | Resolved incident | Follow-up suggester remains available; extractor creates follow-ups only (new, please confirm) | Should |
| SA1 | Text names a person who is a Viewer or not a user | "Unassigned" with a short reason | Must |
| SA2 | Pasted text is very long | Up to 10 proposals; a line says "More tasks may be in the text; paste in parts" (new, please confirm) | Should |
| SA3 | Due time in the text is already past | Proposal shows the time; the created action is marked Overdue by the normal rule (E18) | Should |
| SA4 | Open incident action at resolve | The suggester does not touch the Resolve warning (E22); follow-ups never trigger it (E23) | Must |
| SA5 | Competing causes recorded | Follow-ups are labelled per possibility (SE4) | Must |

## 10. Timeline entries this module writes
- Extractor, each accepted proposal: "Karan created an action "Work out how many orders failed" drafted with Action extractor". The normal "action created" wording is used, followed by "drafted with Action extractor".
- Follow-up suggester, each accepted proposal: "Priya created a follow-up "Add a check before database changes go live" drafted with Follow-up suggester".
- Action chaser: no timeline entry (it creates nothing). The skill-use record keeps who used it.
- Rejected, edited-then-discarded or unused proposals: no timeline entry; the skill-use record notes "not accepted". If a person edits a proposal then accepts, the entry names the skill and the action shows the edited values.

## 11. Connections to other modules
- **Module 09 (Action Tracking):** hosts the buttons, the list, counts (FR-34), overdue marking and the create-action step. Owners come from the user list.
- **Module 11 (Resolve & Reopen):** hosts the post-resolve prompt where Suggest follow-ups sits; its open-action warning is untouched.
- **Module 12 (Post-Incident Write-up):** shows the follow-up list; SK14 is also offered there; the write-up shows created follow-ups.
- **Module 04 (Dashboard):** carries the "needs chasing" count. **Module 03:** receives entries. **Module 15:** panel, tag, gating, sensitive-information check.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-19-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 (SK13) Given the Actions section on Checkout payments failing, When Meera pastes notes with three tasks, Then three proposals appear and each can be accepted separately.
- T2 (SK13, SE14) Given a task with no person named, When proposed, Then Owner is "Unassigned".
- T3 (SK13, SE13) Given the text "Karan to roll back the database change", When proposed, Then the row shows "Possible duplicate of" the existing in-progress action and can still be accepted.
- T4 (SK13, G1) Given proposals are shown, When the person discards all, Then no action is created and the timeline is unchanged.
- T5 (SK13, G5) Given she accepts proposal 2, When created, Then the timeline reads "Meera created an action ... drafted with Action extractor".
- T6 (SK13) Given the text names "Sam", who is not a user, When proposed, Then Owner is "Unassigned" and a line says Sam is not a user.
- T7 (SK14) Given Checkout payments failing is resolved with a recorded cause, When Suggest follow-ups is used, Then each suggestion is typed Follow-up, Unassigned, and shows the recorded line it came from.
- T8 (SK14, SE1) Given Search results slow for some users has no recorded cause, When used, Then "No cause recorded yet, so no follow-ups are suggested." appears and nothing is proposed.
- T9 (SK14, E23) Given only follow-ups are open, When resolving, Then no open-action warning appears, as before.
- T10 (SK15) Given the Checkout action due 14:40 is open at 14:45, When Chase actions is used, Then it lists that action under Overdue with "Ask: Meera Iyer" and changes nothing.
- T11 (G6, SE10) Given Neha (Viewer), When she opens Actions, Then no skill buttons appear and a direct attempt is refused.
- T12 (SE3, G7) Given skills are unavailable, When the person selects Paste notes to find actions, Then the friendly message shows and the normal add-action form works.
- T13 (SE5, G10) Given the pasted text holds a password-like string, When proposals are made, Then a warning shows and the string is not in any title.
- T14 (SE6) Given a panel is open, When another action is added, Then "Incident has changed since this was drafted: refresh?" appears.

## 13. Done when
- [ ] Pasting notes with three tasks proposes three actions the person can accept individually.
- [ ] A task with no named person is proposed as Unassigned.
- [ ] A task matching an existing action is flagged as a possible duplicate.
- [ ] Follow-up suggestions are typed Follow-up, not Incident action.
- [ ] Nothing is created, assigned or changed until a person accepts.
- [ ] The chaser lists overdue, unowned and stuck actions and changes nothing.
- [ ] Viewers see none of these skills; with skills unavailable, adding actions by hand, resolving and the write-up work.

## 14. Not part of this module
- Auto-creating or auto-assigning actions; "accept all".
- Reading company chat or monitoring tools; the text is pasted by a person.
- Notifications or reminders sent to owners (Module 09 does not send them either).
- Blocking Resolve until actions are done (rejected in planning).

## 15. Assumptions and Open points
**Assumptions:** A5 any Responder may update the status of any action; A13 skills are reusable assistant helpers; A14 skills only suggest; A15 Viewers get only Catch me up, Timeline narrative, Leadership summary; A16 first three skills are Draft update, Catch me up, Write-up drafter; A17 skill output stays in the app.

**Open points**
None yet. Questions found while writing:
1. How are priority and type chosen when the text does not say? Proposed: Medium and Incident action, both marked "Needs your confirmation".
2. "Stuck" is not defined in the requirements. Proposed: no change for 60 minutes.
3. On a Resolved incident, may the extractor create Incident actions? Proposed: follow-ups only, in line with A7.
4. Sample action details in the examples are assumed; Module 01 must fix them.
5. The Dashboard card count is a small addition to Module 04; confirm.
