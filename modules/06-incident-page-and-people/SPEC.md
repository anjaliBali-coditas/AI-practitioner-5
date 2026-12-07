# Spec: Module 06, Incident Page & People

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 3-4 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
The heart of the app: one page per incident that shows, at a glance, what is wrong, how bad it is and who is in charge, and that hosts the "Who's involved" section. It also hosts the sections owned by Modules 07, 08, 09 and 12 and the controls owned by Module 10, so the whole response can be followed in one place.

## 2. Requirements covered
- Section 5.4 intro (the at-a-glance header), Section 3.2 (roles within an incident), Section 8 screen 4, Section 9 (look and feel)
- FR-17, FR-18, FR-19, FR-20
- E3, E12, E13, E33, E34, E35
- A1, A2, A12 (title editable and logged)
- Skill entry points only (built elsewhere): Catch me up (SK03), Suggest people (SK02), Staffing check (SK04)

## 3. Who can do what

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| Open an incident page and see everything on it | Yes | Yes | Yes | |
| Assign or change a person in any incident role | Yes | No | No | Any user with the Commander account role may do this, not only this incident's Commander (A1). |
| Add or remove a Responder (incident role) | Yes | No | No | |
| Take command | Yes | No | No | Only Commander-account users (A2). |
| Edit the incident title | Yes | Yes | No | Logged (A12). Locked while Resolved. |
| Use "Catch me up" button | Yes | Yes | Yes | Built in Module 16; this module only gives it a place. |
| Use "Suggest people" / see staffing nudge | Yes | Yes | No | Built in Module 16; place reserved only. |

Controls a person cannot use are hidden. A forbidden attempt (for example by a saved direct address) is also refused with a friendly message.

## 4. Information used

| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Incident title | Yes | 1-120 characters (proposed), counter shown | Commander, Responder | Cannot be saved blank. Original wording stays viewable in the timeline. |
| Commander (incident role) | No (may be vacant, E3) | One person; must have the Commander account role | Commander | Cannot be cleared once held, only replaced (proposed). |
| Communications lead | No | One person; default "Unassigned" | Commander | Commander or Responder accounts only. |
| Scribe | No | One person; default "Unassigned" | Commander | Commander or Responder accounts only. |
| Responders (incident role) | No | Zero or more people; default none | Commander | Commander or Responder accounts only. |
| Reported by | Yes | Set at declaration | Nobody | Shown in the People section. |
| Declared time, severity, status, affected systems, latest update | - | Read from Modules 05, 07, 08, 10 | Not editable here | Shown in the header. |

The person list for pickers comes from Module 01 (five fixed users). Neha Kapoor (Viewer) never appears in any picker.

## 5. User flows

**Flow A: Open the incident page**
1. Any signed-in person opens an incident from the Dashboard card.
2. The page shows the header, then the sections in this order: People, What's broken, Updates, Actions, Timeline (and Write-up, Module 12).
3. Alternative: the incident does not exist -> "We couldn't find that incident." with a "Back to dashboard" button.

**Flow B: Assign a role (Commander)**
1. Arjun (Commander) opens People and presses "Assign" next to Scribe.
2. He picks Karan Shah from a list of names (no typing). The list shows name and account role.
3. He presses "Save". Scribe now shows "Karan Shah". The timeline gains "Karan assigned as Scribe by Arjun".
4. Same flow for Communications lead (Meera Iyer).
5. Alternative: Arjun picks the person who already holds the role -> nothing changes, no entry.
6. Alternative: assigning replaces someone (Meera was Scribe) -> entry says "(was Meera)"; the old holder stays visible in the timeline (E13).
7. Failure: the save fails -> "Not saved. Please try again." and the picker stays open (E21 behaviour, Module 13).

**Flow C: Add or remove Responders (Commander)**
1. Arjun presses "Add responder", picks Meera, presses "Save". Meera appears in the Responders list.
2. To remove, he presses "Remove" beside a name. No confirmation (everyday action).

**Flow D: Clear a role (Commander)**
1. Arjun presses "Change" on Scribe and chooses "Unassigned". The role shows "Unassigned" (not an error, E33).

**Flow E: Take command**
1. Incident has no Commander (E3): the banner "⚠ Commander needed" and a "Take command" button show to every Commander.
2. Arjun presses "Take command". He becomes Commander at once; the banner disappears for everyone; the timeline gains "Arjun took command".
3. Alternative (shift change, E12): Priya is Commander but unreachable. Arjun opens People and presses "Take command". A confirmation asks "Priya is the current Commander. Take command from Priya?" On "Yes, take command" the timeline gains "Arjun took command from Priya".
4. Alternative: two Commanders press at once -> last save wins; both are logged (E8, Module 13).
5. Responder or Viewer: the button is not shown; if forced, refused with "Only an Incident Commander can take command."

**Flow F: Edit the title (Commander or Responder)**
1. Meera presses "Edit title" beside the title, changes the wording, presses "Save title".
2. The header shows the new title with "edited by Meera at [time]". The timeline records old and new wording.
3. Alternative: blank title -> "Please give the incident a title." Not saved.

**Flow G: Resolved incident**
1. Roles, title and "Take command" are locked (A7, E26). People shows the roles as they were. A short line reads "This incident is resolved. Reopen it to change people."

## 6. Screens and content

**Header (top, always visible without scrolling on a laptop)**
1. "Back to dashboard".
2. Banner area (only when relevant): "⚠ Commander needed"; "Update overdue" (Module 08); on Resolved a calm "Resolved" banner with resolved time and duration (Module 11); "Reopened N times" when N > 0.
3. Title with "Edit title" (hidden for Viewers) and, if edited, "edited by [name] at [time]".
4. Severity badge (colour plus label, "SEV1 · Critical") and the status step indicator (Investigating, Identified, Monitoring, Resolved; current highlighted). Change controls come from Module 10 (Commanders only). If current severity is lower than the highest reached, a small "Highest so far: SEV1 · Critical" appears (Module 10).
5. Commander line: "Commander: Priya Nair" or "⚠ No commander". If the Commander also commands another active incident: "also commanding: [other incident title]" (Could, E35).
6. Time running: "Running for 1 h 20 min" (exact declared time on hover or tap). For Resolved: "Duration: 45 min".
7. Affected systems as labelled chips (names only; details in What's broken).
8. Latest update, short (first 140 characters with "Show more"), author and "x min ago". If none: "No update posted yet."
9. Buttons row: "Catch me up" (prominent, all roles), then Commander-only status and severity controls.
10. Section bar: People · What's broken · Updates · Actions · Timeline (jumps to the section).

**People section**
- Title "Who's involved". Four rows: Commander, Communications lead, Scribe, Responders. Each shows name and account role (small), or "Unassigned". Responders shows all names or "No responders yet".
- "Reported by [name]" under the rows.
- Commanders see "Assign" or "Change" per row, "Add responder", and "Take command" where it applies. Others see none of these.
- "Suggest people" button (SK02) shown to Commander and Responder when Module 16 is present; nothing breaks if absent.
- Picker: list of names, people already holding the role marked "(current)", Viewers absent.

**Phone-size screen:** one column. Order: title, severity, Commander, status, time running, systems, latest update, buttons, then sections stacked (section bar becomes a sideways-free row of shortcuts that wraps). Tap targets at least comfortable for a thumb; nothing needs sideways scrolling. The section bar stays reachable; Timeline and Actions are one tap away.

**Empty and error states:** "No responders yet"; "Unassigned"; "We couldn't find that incident."; "Not saved. Please try again."

## 7. Wording

| Place | Text |
|---|---|
| Missing Commander banner | ⚠ Commander needed |
| Missing Commander in header | ⚠ No commander |
| Empty role | Unassigned |
| No responders | No responders yet (proposed) |
| Buttons | Assign · Change · Save · Cancel · Add responder · Remove · Take command · Edit title · Save title · Catch me up |
| Take command, when someone holds it | Priya is the current Commander. Take command from Priya? (proposed) with buttons "Yes, take command" and "Cancel" (proposed) |
| Blank title | Please give the incident a title. (proposed) |
| Refusal (not a Commander) | Only an Incident Commander can change who is involved. (proposed) |
| Refusal (take command) | Only an Incident Commander can take command. (proposed) |
| Locked on Resolved | This incident is resolved. Reopen it to change people. (proposed) |
| Not found | We couldn't find that incident. (proposed) |
| Picker hint | Choose a person from the list. (proposed) |
| Co-commanding notice | also commanding: [other incident title] |

## 8. Business rules
1. Only users with the Commander account role can hold the incident Commander role (A2). The Commander picker lists only them.
2. Communications lead, Scribe and Responders can be held by Commander or Responder accounts. Viewers appear in no picker and hold no role.
3. Roles are chosen from the list; free typing of names is not possible (FR-18).
4. Any user with the Commander account role may assign roles and take command, whether or not they are this incident's Commander (A1).
5. A Responder or Viewer cannot assign or change any role; the action is refused as well as hidden.
6. Each incident role is held by one person, except Responders (several). One person may hold several roles at once, including being a Responder and Scribe (E34).
7. A vacant Communications lead or Scribe shows "Unassigned" in neutral style, never as an error or warning (E33).
8. A vacant Commander shows "⚠ No commander" in the header and the "⚠ Commander needed" banner, which disappears for everyone as soon as a Commander takes command.
9. "Take command" is offered to every Commander who is not the current Commander. If the role is vacant it applies immediately; if held, it first asks for confirmation (proposed).
10. The Commander role can be replaced but not cleared (proposed). Other roles can be cleared back to "Unassigned".
11. Every role change writes one timeline entry naming the person, the role, the actor and (when replacing) the previous holder.
12. Choosing the current holder again changes nothing and writes no entry.
13. Reassigning is instant and needs no agreement from the new person (E13).
14. The title can be edited by Commander and Responders, cannot be blank, holds at most 120 characters (proposed), and every edit is logged and shows "edited by [name] at [time]".
15. While Resolved, roles, title and "Take command" are locked until the incident is reopened (A7, E26).
16. The header shows title, severity, status, affected systems, Commander, time running and latest update without scrolling on a laptop; on a phone the first screen shows title, severity, Commander and status.
17. The "latest update" in the header is the newest update that is not withdrawn.
18. The header and People section refresh live when others change them (Module 13).
19. "Also commanding" notice (Could): shown when the Commander also holds the Commander role on another active incident.

## 9. Edge cases

| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E3 | No Commander exists (for example a Responder declared) | "⚠ Commander needed" banner; any Commander can take command | Must |
| E12 | Commander unreachable / shift change | Another Commander takes command; logged. Formal handover deferred | Must (take command) |
| E13 | Assigned person not available | Commander reassigns instantly; old holder stays visible in timeline | Must |
| E33 | No Scribe or Comms lead | Shown as "Unassigned" | Must |
| E34 | Same person holds several roles | Allowed | Must |
| E35 | Commander on two incidents | Allowed; "also commanding" notice | Could |
| M06-1 | Two Commanders change the same role at the same moment (new, please confirm) | Last save wins; both changes are logged (E8) | Must |
| M06-2 | Someone has the picker open while the role is changed by another (new, please confirm) | Picker refreshes to show the current holder; nothing stale is offered (E9) | Must |
| M06-3 | Viewer opens the page | Sees all, no edit controls | Must |
| M06-4 | Very long title shown in the header (new, please confirm) | Wraps within limits; layout never breaks | Should |
| M06-5 | Double-click on "Save" in a picker (new, please confirm) | One change, one timeline entry (E4 behaviour) | Must |
| M06-6 | Incident with no update yet (new, please confirm) | Header shows "No update posted yet." | Must |

## 10. Timeline entries this module writes
Names are first names, full name on hover or tap (proposed).
- Role assigned: "Priya assigned as Scribe by Arjun"
- Role replaced: "Karan assigned as Scribe by Arjun (was Meera)"
- Role cleared: "Scribe set to Unassigned by Arjun (was Karan)" (proposed)
- Responder added or removed: "Meera added as Responder by Arjun"; "Meera removed as Responder by Arjun" (proposed)
- Take command, vacant: "Arjun took command"
- Take command, held: "Arjun took command from Priya"
- Commander replaced by assignment: "Arjun assigned as Commander by Priya (was Priya)" (proposed)
- Title edited: "Title changed by Meera from "[old]" to "[new]"" (proposed)

## 11. Connections to other modules
- Needs: Module 01 (people list, sample incidents), 02 (who is signed in and their role), 03 (writing timeline entries), 05 (new incidents arrive here; taking command at declaration writes the same entry as "Take command").
- Gives: the page that hosts Modules 07, 08, 09, 10, 11, 12; the Commander, roles and title to Dashboard cards (04), Write-up "people involved" (12) and the skills (16).
- Takes from: severity, status and step indicator (10), affected systems (07), latest update and overdue marker (08), resolved banner and reopen count (11).
- Live refresh depends on Module 13.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-06-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 [FR-17, E33, E34] Given the Checkout incident with Priya as Commander, when anyone opens People, then four roles show with holders, and any empty Scribe or Comms lead reads "Unassigned" without warning styling.
- T2 [FR-18, FR-20] Given Arjun is signed in, when he assigns Karan as Scribe and Meera as Communications lead, then both show and the timeline holds "Karan assigned as Scribe by Arjun" and "Meera assigned as Communications lead by Arjun".
- T3 [FR-18, A2] Given Arjun opens the Commander picker, then only Priya and Arjun are listed; Neha is in no picker.
- T4 [FR-18, A2] Given the Scribe picker, then Priya, Arjun, Meera and Karan are listed, with no free-text box.
- T5 [FR-4, FR-18] Given Meera (Responder), then no Assign, Change or Take command controls show; when she attempts one directly, then it is refused with a friendly message and nothing changes.
- T6 [FR-19, E3] Given a Responder-declared incident with no Commander, when Arjun presses "Take command", then he is Commander, the banner disappears and the timeline shows "Arjun took command".
- T7 [E12] Given Priya is Commander, when Arjun takes command and confirms, then the timeline shows "Arjun took command from Priya".
- T8 [E13] Given Meera is Scribe, when Arjun reassigns Scribe to Karan, then the timeline shows "(was Meera)" and Meera's earlier entries remain.
- T9 [E34] Given Karan is Scribe, when Arjun also adds Karan as Responder, then both are accepted.
- T10 [A12] Given Meera edits the title, then the header shows the new title with "edited by Meera at [time]" and the timeline records old and new wording; blank title is rejected.
- T11 [E32, FR-4] Given Neha (Viewer), then she sees the page with no edit controls except "Catch me up".
- T12 [Section 5.4] Given a laptop-size window, then title, severity, status, systems, Commander, time running and latest update are all visible without scrolling.
- T13 [E39] Given a phone-size window, then the page is one column and Timeline and Actions are reachable without sideways scrolling.
- T14 [A7, E26] Given a Resolved incident, then roles, title and Take command are locked for everyone.
- T15 [E8] Given Priya and Arjun both set Scribe at once, then last save wins and both changes are in the timeline.
- T16 [E35] Given Priya commands two active incidents, then each shows "also commanding: [other title]".

## 13. Done when
- [ ] Header shows all at-a-glance items without scrolling on a laptop.
- [ ] Commander assigns Karan as Scribe and Meera as Comms lead; timeline records both.
- [ ] Responder cannot assign roles.
- [ ] A Commander takes command of a Commander-less incident; timeline records it.
- [ ] Unassigned roles display "Unassigned".
- [ ] Title edit by Commander or Responder is logged (A12).
- [ ] Same person can hold several roles; a Commander can take command at a shift change.
- [ ] Phone-size layout is a single column with key facts first.

## 14. Not part of this module
- Formal commander handover with acknowledgement (Section 11, deferred in E12).
- Adding or removing users (A3).
- The content and controls of What's broken, Updates, Actions, Status/Severity and Write-up (Modules 07-12).
- The skills themselves (Module 16); this module only reserves their buttons.

## 15. Assumptions and Open points
**Assumptions used:** A1 (any Commander-account user can assign and take command), A2 (only Commander-account users hold the Commander role), A3 (fixed users), A7 (Resolved is read-only except write-up and follow-ups), A10 (local time), A12 (title editable and logged).

**Open points**
None yet. Real questions found:
1. May "Take command" be used when a Commander already holds the role (shift change, E12)? Proposed yes, with a confirmation. Please confirm.
2. Should the Commander role be clearable to vacant? Proposed no (replace only), so a Responder-declared incident is the only way to be commander-less.
3. Should timeline entries use first names ("Priya") as in the requirement examples, with full name on hover? Proposed yes.
4. Roles and title are locked on Resolved, following A7. Please confirm that role changes are not allowed after resolution.
