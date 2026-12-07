# Spec: Module 05, Declare Incident

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 3 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Raise the alarm fast. Someone must be able to declare an incident in under 30 seconds, even when stressed and unsure about the details. The form asks only for what is needed, warns about possible duplicates without getting in the way, and starts the record (status, reporter, first timeline entry) correctly.

## 2. Requirements covered
- FR-12 to FR-16 (Section 5.3)
- Edge cases E1 to E7 (Section 7.1)
- Screen 3 in Section 8 (the form may be a page or a popup)
- Section 3.3 (Declare: Commander and Responder only); Sections 4 and 9 (severity wording, plain language)
- Skill entry points only: SK01 Suggest severity, SK05 Impact statement writer, SK06 Seen this before? (built in Modules 16 and 17)

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| Open the declare form | Yes | Yes | No | Refused with a friendly message for Viewers, even via a direct link (E6). |
| Declare (submit) an incident | Yes | Yes | No | |
| Choose "Take command now" | Yes | No | No | Only shown to Commanders (FR-16). |
| Follow the "Open it instead?" link in the duplicate warning | Yes | Yes | No | Viewers never reach the form. |
| Use the form's assistant buttons (Suggest severity, impact writer, Seen this before?) | Yes | Yes | No | Optional; the form works fully without them (G7). |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Title | Yes | Up to 120 characters (proposed); counter shown; blank or spaces only counts as missing | Declarer, while filling the form | Later editing: Module 06 (A12). |
| Description / what we see | Yes | Up to 2000 characters (proposed); counter shown | Declarer, while filling the form | Multi-line. |
| Severity | Yes | One of SEV1 to SEV4; nothing pre-selected (proposed) | Declarer; Commanders later | Shown with the one-line definition from Module 01 next to each level. |
| Affected system(s) | Yes (at least one) | One or more of the six systems | Declarer; Commanders later | Each shows its owning team (A4). |
| Customer impact | No | Up to 500 characters (proposed); counter shown | Declarer; Commander/Responder later | Short text. |
| Take command now | Commanders only | Default: Yes (ticked) | Declarer | Not shown to Responders. |
| Status | Automatic | Always Investigating | Nobody here | FR-13. |
| Reported by | Automatic | The signed-in declarer | Nobody | FR-13. |
| Declared time | Automatic | The moment of submission | Nobody | |
| Commander (result) | Automatic | Declarer if Commander and "Take command now" is ticked, else none | Module 06 | |

## 5. User flows
**Flow A: Responder declares (Meera, demo step 2)**
1. Meera presses "Declare incident" on the Dashboard; the form opens.
2. She types a title and what she sees, taps SEV2 or another level, and taps Payments.
3. As soon as Payments is chosen, the warning appears: "A similar active incident exists: Checkout payments failing. Open it instead?" She chooses to continue anyway.
4. She presses "Declare incident".
5. The incident is created: status Investigating, reported by Meera, no Commander. She lands on the new incident's page with the banner "⚠ Commander needed".

**Flow B: Commander declares (Arjun)**
1. Arjun fills in the same required fields.
2. The box "Take command now" is already ticked. He leaves it ticked and presses "Declare incident".
3. The incident is created with Arjun as Commander; the timeline shows the declaration and that he took command. He lands on the incident page.

**Flow C: Commander declares without taking command**
1. A Commander unticks "Take command now" (for example, when declaring on behalf of another Commander) and submits.
2. The incident starts with no Commander and shows "⚠ Commander needed".

**Flow D: Missing required field (E1)**
1. The person presses "Declare incident" with something missing.
2. Nothing is submitted. A message at the top says which fields need attention, each field is marked, and the first missing field is selected. Everything typed is kept.
3. The person fills the gap and submits again.

**Flow E: Unsure about severity (E7)**
1. The person reads the definition next to each level, picks the best guess, and the hint reminds them it can be changed later.

**Flow F: Viewer opens the form directly (E6)**
1. Neha opens the declare address. The form is not shown; a friendly message and "Back to dashboard" appear.

**Alternative and failure paths**
- Double tap on submit: only one incident is created (E4).
- Person leaves the form after typing: asks "Discard what you've typed?" (proposed).
- Sending fails: "Not sent. Your text is still here. Please try again." The form stays filled (Module 13, E21).
- Sign-in expires while filling: sign in again and the text is restored (E20).
- Assistant buttons unavailable: friendly message; the form is unaffected (G7).

## 6. Screens and content
**Declare incident form, top to bottom**
1. Heading "Declare incident" and a one-line note: "Only the fields marked * are needed. You can change everything later."
2. Error summary (only after a failed submit).
3. **Title \*** one-line box with counter "0 / 120".
4. **What we see \*** larger box with counter "0 / 2000".
5. **Severity \*** four large choices stacked, each showing the colour, label and definition:
   - SEV1 · Critical: Whole service or most customers down, data loss or security breach. All hands.
   - SEV2 · Major: An important feature is down or badly degraded for many customers.
   - SEV3 · Minor: Limited impact or a workaround exists.
   - SEV4 · Low: Little or no customer impact (cosmetic, internal-only).
   - Hint underneath: "Not sure? Pick your best guess. A Commander can change it any time."
   - Beside it, the optional "Suggest severity" button (Module 16).
6. **Affected systems \*** list of the six systems as large tick choices, each with its owning team. The duplicate warning appears directly under this list.
7. **Customer impact (optional)** short box with counter "0 / 500", with the optional "Suggest impact wording" button (Module 17).
8. "Seen this before?" button (Module 17), optional.
9. (Commanders only) tick box "Take command now", ticked. Responders instead see the line "No Commander yet. A Commander can take command after you declare."
10. Buttons: "Declare incident" (primary) and "Cancel".

**Duplicate warning:** a yellow-bordered box (not colour alone: it begins with the warning sign and the words) listing one line per similar active incident, each with a link to open it in a new window so typed text is not lost.

**After declaring:** the person arrives on the new incident page (Module 06) showing the incident.

**Phone-size screen:** one column; severity choices are full-width cards; system choices full-width with large tap targets; "Declare incident" is a full-width button that stays reachable; counters sit under each box; no sideways scrolling.

**Viewer message screen:** the refusal text and "Back to dashboard".

## 7. Wording
| Where | Wording |
|---|---|
| Heading / button | Declare incident |
| Cancel | Cancel |
| Intro note | Only the fields marked * are needed. You can change everything later. (proposed) |
| Field labels | Title / What we see / Severity / Affected systems / Customer impact (optional) (proposed; requirement name for second is "Description / what we see") |
| Severity hint | Not sure? Pick your best guess. A Commander can change it any time. (proposed) |
| Duplicate warning | A similar active incident exists: [title]. Open it instead? |
| Link / continue | Open it (opens in a new window) / the person simply continues with the form (proposed) |
| Take command | Take command now |
| Responder note | No Commander yet. A Commander can take command after you declare. (proposed) |
| Banner after declare | ⚠ Commander needed |
| Error summary | Please fix the items marked below. (proposed) |
| Missing title | Please add a title. (proposed) |
| Missing description | Please describe what you see. (proposed) |
| Missing severity | Please choose a severity. (proposed) |
| Missing system | Please choose at least one affected system. (proposed) |
| Counter | [typed] / [limit] (proposed) |
| Text cut to limit | Your text was shortened to [limit] characters. (proposed) |
| In progress | Declaring... (proposed; button disabled) |
| Not sent | Not sent. Your text is still here. Please try again. |
| Discard check | Discard what you've typed? Buttons: Keep editing / Discard (proposed) |
| Viewer refused | Declaring an incident needs a Commander or Responder account. You can view everything but not make changes. (proposed; same as Module 02) |

## 8. Business rules
1. Only Commanders and Responders can open or submit the declare form; Viewers are refused even through a direct link (E6).
2. Title, What we see, Severity and at least one affected system are required; a field with only spaces is missing (E1).
3. When required fields are missing, nothing is created, each missing field is named in plain words, and typed text is kept.
4. Severity has no pre-selected value; the person must choose one. Each level shows its definition from Module 01 beside it (E7).
5. Status always starts as Investigating; "Reported by" is the signed-in declarer; declared time is the moment of submission (FR-13).
6. The duplicate warning appears as soon as a chosen system is also affected by another incident that is not Resolved (FR-14). It lists every such incident, never blocks, and disappears if the system is unticked.
7. The warning link opens the other incident without losing what was typed.
8. The first timeline entry is created automatically, in the form "Incident declared by [name] at [time], severity [X]." (FR-15).
9. If the declarer is a Commander, "Take command now" is shown ticked. If ticked, that Commander becomes the incident's Commander and the timeline records it. If unticked, there is no Commander.
10. If the declarer is a Responder, the incident starts with no Commander and shows "⚠ Commander needed" until a Commander takes command (FR-16, E3).
11. Pressing the submit button more than once quickly creates exactly one incident (E4).
12. Title, description and impact stop at their limits; a counter shows how many characters are used; pasted text longer than the limit is cut with a message; the layout never breaks (E5).
13. Everything needed on the form can be done without the assistant buttons; their failure never blocks declaring (G7).
14. Declaring needs no confirmation step; it takes only the required fields.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E1 | Required field missing | Block submission; name each missing field in plain words | Must |
| E2 | Similar active incident exists for the same system | Warning with link; user may continue | Must |
| E3 | Responder declares; no Commander | Created with "⚠ Commander needed"; any Commander can take command | Must |
| E4 | Double-click on submit | Only one incident is created | Must |
| E5 | Very long title/description pasted | Counter, limit, text cut with message; layout never breaks | Should |
| E6 | Viewer tries to declare | Refused with a friendly message | Must |
| E7 | Unsure about severity | Definition beside each level; changeable later | Must |
| N1 | Someone else declares a similar incident while the form is open | Warning appears live on the open form (new, please confirm) | Should |
| N2 | Several similar active incidents | One warning line per incident (new, please confirm) | Must |
| N3 | The only similar incident is Resolved | No warning (new, please confirm) | Must |
| N4 | Title or description is only spaces | Treated as missing (new, please confirm) | Must |
| N5 | Leading or trailing spaces in the title | Trimmed when saved (new, please confirm) | Should |
| N6 | Person leaves the page after typing | Asks before discarding (new, please confirm) | Should |
| N7 | Sending fails or sign-in expired | Text kept; "Not sent" or sign-in return (E20, E21) | Should |
| N8 | Assistant buttons slow or unavailable | Friendly message; form still works (new, please confirm) | Must |
| N9 | Commander declares and unticks "Take command now" | Incident starts with no Commander and shows the banner (new, please confirm) | Should |
| N10 | Same title as an existing incident | Allowed; only the system overlap triggers the warning (new, please confirm) | Should |

## 10. Timeline entries this module writes
| When | Entry text |
|---|---|
| On every declaration | Incident declared by [name] at [time], severity [X]. e.g. "Incident declared by Meera at 14:05, severity SEV2." (the time is shown in each viewer's own time zone) |
| Commander declares with "Take command now" ticked | [name] took command (proposed wording; same as Module 06's take-command entry) |

## 11. Connections to other modules
- **Needs from Module 01:** severity names, definitions and colours; the six systems with owner team; the status "Investigating".
- **Needs from Module 02:** signed-in person and role; refusal of Viewers.
- **Needs from Module 03:** adding timeline entries.
- **Needs from Module 13:** double-submit protection, "Not sent" and text kept, live duplicate checking.
- **Needs from Module 14:** counters, large tap targets, phone layout.
- **Gives to Module 04:** new incidents (they appear as cards without refresh).
- **Gives to Module 06:** the new incident page, the "⚠ Commander needed" state, and the entry point where a Commander takes command.
- **Skill hooks:** Module 16 (SK01 Suggest severity), Module 17 (SK05 impact statement, SK06 Seen this before?). Module 15 rules apply: skills only suggest; the person confirms.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-05-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. **Quick declare.** Given Meera on the form, when she fills only title, what she sees, severity and one system, then presses "Declare incident", then the incident exists in under 30 seconds of work. *Proves: Goal of Sec 1, FR-12.*
2. **Missing fields named.** Given an empty form, when "Declare incident" is pressed, then nothing is created and the messages "Please add a title.", "Please describe what you see.", "Please choose a severity.", "Please choose at least one affected system." appear. *Proves: E1, FR-12.*
3. **Partly filled keeps text.** Given a title typed but no system chosen, when submitted, then only the system is called out and the title remains. *Proves: E1.*
4. **Spaces only.** Given a title of spaces, when submitted, then the title is called out as missing. *Proves: E1.*
5. **Severity definitions.** Given the form, then each of the four levels shows its colour, label and one-line definition. *Proves: E7, FR-12.*
6. **Duplicate warning and continue.** Given Priya's SEV1 Payments incident is active, when Meera ticks Payments, then "A similar active incident exists: Checkout payments failing. Open it instead?" appears; when she continues and declares, then the incident is created. *Proves: FR-14, E2.*
7. **No warning for unrelated system.** Given only Notifications is ticked, then no warning appears. *Proves: FR-14.*
8. **Warning for Database/Storage too.** Given Database/Storage is ticked, then the warning names the same incident. *Proves: FR-14.*
9. **Responder declares.** Given Meera declares, then status is Investigating, "Reported by" is Meera, and "⚠ Commander needed" shows. *Proves: FR-13, FR-16, E3.*
10. **Commander declares.** Given Arjun declares with the box ticked by default, then he is Commander and the timeline shows the declaration and that he took command. *Proves: FR-16.*
11. **Commander unticks.** Given Arjun unticks "Take command now", then the incident has no Commander and shows the banner. *Proves: FR-16.*
12. **First timeline entry.** Given any new incident, then the timeline's first entry reads "Incident declared by [name] at [time], severity [X]." *Proves: FR-15.*
13. **Double click.** Given a quick double click on "Declare incident", then exactly one new incident exists. *Proves: E4.*
14. **Long text.** Given 5,000 characters pasted into What we see, then the text is cut at 2000 with a message, the counter reads 2000 / 2000 and the page looks normal. *Proves: E5.*
15. **Viewer refused.** Given Neha, then no Declare button shows; when she opens the declare address directly, then she sees the refusal message and no form. *Proves: E6, FR-10.*
16. **Not sent.** Given the connection fails on submit, then "Not sent" shows and all typed text remains. *Proves: E21 (Module 13).*
17. **Assistant unavailable.** Given the assistant buttons fail, then declaring still works. *Proves: G7.*

## 13. Done when
- [ ] Declare takes well under 30 seconds with only the required fields.
- [ ] Missing required fields are called out by name.
- [ ] Choosing Payments while the SEV1 Payments incident is active shows the warning; continuing still works.
- [ ] Responder-declared incident shows "⚠ Commander needed"; Commander-declared offers "Take command now".
- [ ] First timeline entry exists; double-click creates only one incident.
- [ ] Viewers cannot open or submit the form.
- [ ] Counters and limits work; long text never breaks the layout.
- [ ] Severity definitions appear beside each level.

## 14. Not part of this module
- Auto-creating incidents from alerts (Section 11).
- Merging duplicate incidents (E30, deferred) and linking incidents.
- The skills themselves (Modules 16 and 17); only their buttons' places are reserved here.
- Editing an incident after it exists (Modules 06 to 10).
- Attachments, notifications of any kind.

## 15. Assumptions and Open points
**Assumptions**
- A2 Only Commander-role people can be the incident Commander; so only Commanders see "Take command now".
- A4 Several systems may be affected; at least one is required.
- A9 / A12 Severity can be changed and the title edited later, so the form stays light.
- A13 to A17 Skills only suggest and stay inside the app.

**Open points**
None yet, apart from:
1. **Limits (proposed):** title 120, description 2000, customer impact 500 characters.
2. **No pre-selected severity (proposed):** keeps the choice deliberate; the alternative is a default such as SEV3.
3. **Where the person lands after declaring (proposed):** the new incident page.
4. **"Similar" (proposed):** means sharing at least one affected system with a not-yet-resolved incident; title similarity is not used.
5. **Take-command entry wording** must match Module 06's wording ("[name] took command").
6. **Cancel confirmation (proposed)** only when something has been typed; requirements want confirmations only where mistakes are costly.
