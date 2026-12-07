# Spec: Module 15, Skills Framework & Safety

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
The shared rules, look and behaviour that every skill follows, plus the sensitive-information check that guards free-text boxes. Build this before any individual skill, so that Modules 16 to 20 only describe what each skill does, and every skill looks, behaves and stays safe in the same way.

## 2. Requirements covered
- Section 12.1 (skill card), 12.2 (G1 to G12), 12.5 (SE1 to SE17), 12.6 (how skills appear), 12.7 (keeping skills easy to grow); Section 12.3 for the list of skills and who may use them.
- SK20 Sensitive-information check (Should); supports E40 and SE5.
- Section 3.3, the two skill rows (draft/suggest/check skills; read-only skills).
- Section 6, "Skill use record".
- A13 to A17. Also Section 11 (out of scope: autonomous skills, skills outside the app, skill management screen, SK19).

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| Use read-only skills: Catch me up (SK03), Timeline narrative (SK16), Leadership summary (SK18) | Yes | Yes | Yes | The only skills a Viewer sees. |
| Use draft, suggest or check skills (all other skills, including SK20) | Yes | Yes | No | Button hidden for Viewers and refused if reached by other means (SE10). |
| Use this / Edit / Try again / Discard on their own result | Yes | Yes | Yes (read-only results only) | A Viewer's "Use this" copies the text only. |
| See another person's draft | No | No | No | Each person has their own draft (SE7). |
| Act on a skill's advice (post, save, assign, change severity or status, create action) | Per the normal rule for that action | Per the normal rule | No | A skill never adds a permission. E.g. a Responder may see a severity suggestion but cannot apply it. |
| Add, change or create skills in the app | No | No | No | Out of scope. |

## 4. Information used
**Skill card (every skill is described by one, in the same seven fields)**
| Card field | Meaning | Example (SK03 Catch me up) |
|---|---|---|
| Name | Plain name people recognise | Catch me up |
| Job | The one thing it does | Gives a 30-second briefing of the incident |
| When it's offered | Place and moment | Button at the top of every incident page; shown automatically to someone who has just taken command |
| What it uses | Incident information it reads | The entire incident record |
| What it gives back | Exact shape of the result | What's wrong · How bad · Where we are · Found/tried · Who's doing what · What's still open · Last update and when |
| Who can use it | Roles | All roles |
| Rules | Must and must not | Never hides severity; says if no Commander; never invents details |

**Skill register** (one list, kept in one place so the team can review names, jobs and rules together; no screen to edit it in the app): ID, Name, Job, Where offered, Roles, Priority, Owner module, Rules.

| ID | Skill | Roles | Priority | Module |
|---|---|---|---|---|
| SK01 / SK02 / SK03 / SK04 | Severity advisor / Who to pull in / Catch me up / Staffing check | Cmdr, Resp (SK03: all) | S / S / M / C | 16 |
| SK05 to SK08 | Impact statement writer / Similar past incidents / Investigation prompts / Note tidy-up | Cmdr, Resp | S / S / C / C | 17 |
| SK09 to SK12 | Draft update / Update check / Resolution announcement / Update reminder | Cmdr, Resp | M / S / S / C | 18 |
| SK13 to SK15 | Action extractor / Follow-up suggester / Action chaser | Cmdr, Resp | S / S / C | 19 |
| SK16 to SK18 | Timeline narrative / Write-up drafter / Leadership summary | SK16, SK18: all; SK17: Cmdr, Resp | S / M / S | 20 |
| SK19 | Patterns across incidents | Commander | Later, not built | none |
| SK20 | Sensitive-information check | Cmdr, Resp | S | 15 (this module) |

**Skill result (one per person, per skill, per incident, at a time)**
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Skill name and options (for example audience) | Yes | | The person asking | |
| Incident state it was based on | Automatic | Time and latest change seen | Nobody | Used for SE6. |
| Content in the skill's fixed format | Yes | One format per skill (G9) | The person (Edit) | |
| Markers | Automatic | "Not known yet", "Needs your confirmation", "Not stated: please complete" | Cleared by the person editing | |
| Warnings | Automatic | Missing information, sensitive information, changed incident | Nobody | |
| Tag | Automatic | "Drafted by assistant" until accepted | Nobody | |
| Versions | Automatic | Earlier tries kept until Discard | Nobody | SE8. |
| State | Automatic | Waiting, Used, Discarded | Person | |

**Skill use record** (Section 6): which skill, by whom, when, which incident, outcome (Used, Used after editing, Discarded, Tried again, Not available, Warning shown and person continued), and whether the result was accepted. Only accepted results show on the timeline.

## 5. User flows
**Flow 1: Use any skill (general pattern)**
1. Commander or Responder (or any role, for a read-only skill) clicks the small labelled skill button beside the thing it helps, for example "Draft update" by the update box. The help hint next to the button says what it uses and will not do.
2. A progress line "Working on it..." appears in a panel beside the box. The rest of the page stays usable.
3. The review panel shows the result with the tag "Drafted by assistant", any markers and warnings, and four buttons: "Use this", "Edit", "Try again", "Discard".
4. "Use this" puts the content into the real box or form (update box, impact field, write-up fields, proposed actions), still unsaved. The tag stays on it. The person then presses the normal button (for example "Post update") to accept it for real. Only then does the timeline get its entry (G5) and the tag becomes the small "assistant-drafted" mark next to the person's name.
5. "Edit" makes the text in the panel editable; "Use this" then takes the edited text. The tag stays even after edits.
6. "Try again" makes a new version; earlier versions stay reachable ("Version 2 of 2", "Previous version") until discarded.
7. "Discard" removes the draft. Nothing is recorded on the timeline; the use record notes "Discarded".
8. Closing the panel without choosing leaves a small "Draft waiting" marker beside the button until used or discarded, for that person on that incident (SE8).

**Flow 2: Read-only skill by anyone (SK03, SK16, SK18)**
1. Viewer clicks "Catch me up". The briefing appears in the same panel.
2. "Use this" copies the text ready to paste (nothing is saved or posted); "Edit" lets the person tidy it before copying; "Try again" and "Discard" work as above. No timeline entry is written (proposed).

**Flow 3: Sensitive-information check (SK20)**
1. Person types or pastes text in any free-text box and clicks the normal button (for example "Post update"). Before it goes through, the check looks at the text.
2. If nothing is found, posting continues as normal and nothing extra shows.
3. If something is found, a warning panel appears (see Section 7) naming the kind of content, showing the flagged piece partly hidden, and offering: "Go back and edit", "Hide flagged text", "Post anyway" (wording follows the button the person pressed).
4. "Go back and edit" returns to the box with the flagged text highlighted. "Hide flagged text" replaces each flagged piece with "[removed]" and returns to the box for review (the person still has to press Post). "Post anyway" continues; the use record notes the warning was shown and the person continued.
5. The same check runs on the text a skill is about to read and on skill drafts: flagged content is left out of outward-facing drafts, with the line "Something that looked like sensitive information was left out of this draft."
6. The check also runs before "Copy update" shares text (copy for pasting elsewhere), and before a write-up is saved.
7. If the check itself is unavailable, posting still works unchanged (G7).

**Flow 4: Skill slow or unavailable (SE3, G7)**
1. After 10 seconds without a result the panel adds "This is taking longer than usual. You can keep working and the result will appear here." with "Cancel".
2. After 30 seconds, or at once if the assistant cannot be reached, the panel shows "The assistant isn't available right now. You can carry on without it." with the manual route named (for example "You can write the update yourself in the box.") and "Try again". Declaring, updating, resolving and documenting are never blocked.
3. When skills are unavailable in general, the buttons stay in place but greyed with "Assistant unavailable", so the screen layout does not jump.

**Flow 5: Incident changes while a draft is open (SE6) and two people at once (SE7)**
1. A new update, status, severity, note or action arrives while a draft or result is on screen. The panel adds "Incident has changed since this was drafted: refresh?" with "Refresh draft" (same as Try again) and keeps the existing text untouched.
2. Meera and Karan each ask "Draft update" at the same time; each sees only their own draft. If Meera posts hers, Karan's draft stays, shows the changed notice, and can be posted or discarded; both postings would be logged.

**Flow 6: Viewer meets a restricted skill (SE10)**
1. Viewer sees only SK03, SK16 and SK18. If a restricted skill is reached another way, it is refused with "This helper is for Commanders and Responders." and nothing is produced.

## 6. Screens and content
**Skill button:** small, clearly labelled, sits beside its box; a small "i" hint opens a short note: "Uses: [what it uses]. It won't post, save or change anything. You review everything first." (hint wording per skill from its card). No pop-ups that interrupt.

**Review panel (shared by all skills), top to bottom:** skill name; tag "Drafted by assistant"; version marker if more than one; warnings (missing information, sensitive information, incident changed); the result in the skill's fixed format with markers visible; the four buttons. If the skill has options (for example audience Team / Leadership / Customer-facing), they appear above the result. Empty or minimal results state what is missing first (SE1). On a phone the panel opens below the box at full width with buttons stacked and the first button ("Use this") on top.

**Posted content:** the person is shown as author with a small "assistant-drafted" tag next to the name; the tag remains if the text was edited.

**Sensitive-information warning:** a calm panel placed over the box area (not a page-wide pop-up) with the flagged items and the three choices.

**Error and empty states:** "Working on it...", slow notice, "The assistant isn't available right now...", "Nothing to base this on yet" results (see SE1), and "Assistant unavailable" on greyed buttons.

## 7. Wording
| Place | Text |
|---|---|
| Tag before acceptance (given) | "Drafted by assistant" |
| Tag after posting (given) | "assistant-drafted" |
| Review panel buttons (given) | "Use this" · "Edit" · "Try again" · "Discard" |
| Unknown facts (given) | "Not known yet" · "Not stated: please complete" · "Needs your confirmation" · "No change since last update" · "No similar past incidents" |
| Working | "Working on it..." (proposed) |
| Slow | "This is taking longer than usual. You can keep working and the result will appear here." (proposed) |
| Unavailable | "The assistant isn't available right now. You can carry on without it." (proposed) · greyed button hint "Assistant unavailable" (proposed) |
| Changed incident (given in SE6) | "Incident has changed since this was drafted: refresh?" · button "Refresh draft" (proposed) |
| Missing info (examples, SE1) | "No findings recorded yet." (proposed) |
| Viewer refusal | "This helper is for Commanders and Responders." (proposed) |
| Help hint | "Uses: [...]. It won't post, save or change anything. You review everything first." (proposed) |
| Sensitive warning title | "This might contain sensitive information" (proposed) |
| Sensitive warning body | "We found something that looks like [a password / an access key or secret / a customer's personal details]: [partly hidden text]. Please check before you post. If it is not sensitive you can carry on." (proposed) |
| Warning buttons | "Go back and edit" · "Hide flagged text" · "Post anyway" (or "Save anyway" / "Copy anyway") (proposed) |
| Left out of draft | "Something that looked like sensitive information was left out of this draft." (proposed) |
| Reminder near boxes (given, E40) | "Don't paste passwords or customer personal data" |
| Check unavailable | Nothing shown; posting continues (proposed) |

## 8. Business rules
**G1 to G12, with what each means in a test**
| # | Rule | Testable meaning |
|---|---|---|
| G1 | Suggest, never act | After any skill result with nobody clicking anything else, there are no new updates, notes, actions, role changes, severity or status changes, or saved write-up text. "Use this" only fills a box; a second normal click is needed to post or save. |
| G2 | Use only what is in the incident | Every fact, time and number in a result appears in the incident record; where unknown it says "Not known yet". A result for an empty incident contains no invented cause, number or time. |
| G3 | Clearly labelled | Every result shows "Drafted by assistant" until posted or saved; the posted item shows its author with a small "assistant-drafted" tag. |
| G4 | Always editable and discardable | Every result offers Edit, Try again and Discard; discarding leaves no trace on the timeline or in the incident. |
| G5 | Recorded on the timeline | Accepting (posting, saving, creating) adds the person's normal entry with " · assistant-drafted using [skill]"; discarded results add no entry. |
| G6 | Respect roles | A Viewer sees only SK03, SK16, SK18; any other skill is refused if tried. |
| G7 | Never in the way | With every skill switched off, declaring, updating, resolving and writing up still work exactly as without skills; no step waits for a skill. |
| G8 | Calm, plain, blame-free | No result names a person as at fault, guesses a cause, or uses jargon in outward-facing text; where a note blames a person, the draft states the action or change instead. |
| G9 | Predictable format | The same skill with the same options always produces the same sections in the same order. |
| G10 | Protect sensitive information | Outward-facing drafts contain no passwords, access keys or customer personal details; a warning shows when such content is in the input. |
| G11 | Quick | A progress line shows within 1 second; a typical result arrives within about 5 seconds (proposed); the slow and unavailable messages follow at 10 and 30 seconds. |
| G12 | Reusable everywhere | The same skill gives the same behaviour from each of its entry points, on every incident (including the sample ones) and for every affected system. |

**Further rules**
13. "Use this" never posts, saves or creates by itself; it moves the content into the real box.
14. One result per person per skill per incident is on screen at a time; earlier versions stay until discarded (SE8).
15. A skill's result never reveals something the person's role could not already see.
16. A skill cannot give a person an action their role forbids (for example a Responder cannot apply a severity suggestion).
17. Read-only skills never write to the incident and never write timeline entries (proposed).
18. Customer-facing drafts are copy-only: nothing is sent anywhere outside the app (A17, SE9).
19. Each skill button has a help hint naming what it uses and what it will not do.
20. The skill register lists every skill's name, job and rules; adding a skill means adding one card, with no change to other modules.
21. Skill use is stored in the skill use record for every use, accepted or not.

**Sensitive-information check (SK20) in detail**
22. It looks for: passwords or passcodes (for example text such as "password: ..."); access keys, tokens and secrets (long random-looking strings, labelled keys or secrets, private key blocks, web addresses containing sign-in details); customer personal details (email addresses, phone numbers, payment card numbers, government ID numbers, home addresses, dates of birth, and a customer's name together with account or order details).
23. It runs only when the person presses the normal post or save button, when a skill is about to read the incident, and when text is copied for sharing; it does not interrupt typing.
24. It warns; it does not block. The person can always choose "Post anyway".
25. The flagged text is shown only partly hidden in the warning, and never copied into a result.
26. The same flagged text in the same box is not warned about again after the person has chosen to continue (no nagging).
27. Sample on-call contact details of the company's own systems are not customer details; the check is cautious and may be wrong either way, and says "looks like".
28. Applies to every free-text box in the app for Commander and Responder: updates, notes, write-up fields, declare form text, customer impact, action titles, and reasons.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Not enough information | Result states what is missing ("No findings recorded yet") and still gives a minimal, honest result | Must |
| SE2 | Output wrong or misleading | Edit, discard or "Try again"; nothing posted without confirmation | Must |
| SE3 | Skill slow or unavailable | Friendly message; manual route fully available | Must |
| SE4 | Conflicting theories in notes | Listed as competing possibilities; no pick | Must |
| SE5 | Sensitive information appears | Warn before posting; outward-facing drafts leave it out | Should |
| SE6 | Incident changes while draft is open | "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people use the same skill | Each has own draft; whichever is posted is logged; the other can be discarded | Should |
| SE8 | Same skill repeatedly | Allowed; previous result stays until discarded | Should |
| SE9 | Customer-facing draft | Copy-only; never leaves the app (owned by Module 18) | Must |
| SE10 | Viewer tries a restricted skill | Not shown; refused if attempted | Must |
| SE11 | Severity advisor disagrees with Commander | Advice only; choice stands; no nagging (owned by Module 16) | Must |
| SE12 to SE17 | Skill-specific cases (nothing changed; duplicate action; unknown owner left "Unassigned"; no similar incidents; resolved incident; unrecorded promise) | Owned by Modules 16 to 20; the framework only supplies the review panel, markers and warnings | as in Section 12.5 |
| N15-1 | A note blames a named person | Draft describes the change or action, not the person (G8) (new, please confirm) | Must |
| N15-2 | Person signs out or leaves with a draft waiting | Draft is kept for that person only until used or discarded; never shown to others (new, please confirm) | Should |
| N15-3 | Result arrives after the person left the screen | Shown as "Draft waiting" at the button; nothing happens by itself (new, please confirm) | Should |
| N15-4 | Skill asked on a Resolved incident | Only skills valid for Resolved are offered (SE16) (new, please confirm) | Should |
| N15-5 | The sensitive check flags something harmless | Person chooses "Post anyway"; not warned again for the same text (new, please confirm) | Should |
| N15-6 | Sensitive content already posted | Person can withdraw the item; the original stays in the history (see Open points) (new, please confirm) | Should |
| N15-7 | Person presses Use this twice | Content goes into the box once (new, please confirm) | Must |

## 10. Timeline entries this module writes
The person's normal entry (written by the owning module) gets a suffix when assistant-drafted content is accepted:
- "[Name] posted an update · assistant-drafted using Draft update."
- "[Name] saved the write-up as Draft · assistant-drafted using Write-up drafter."
- "[Name] added action \"[title]\" · assistant-drafted using Action extractor."
The entry shows the person as author with the small "assistant-drafted" tag. Discarded results and read-only results write nothing. All wording proposed.

## 11. Connections to other modules
- **Needs:** Module 02 (who is signed in, role checks, refusals); Module 03 (timeline entries and the tag); Module 13 (the change signal for SE6, Not sent); Module 14 (look of buttons and tags).
- **Gives:** the skill card, review panel, tag, help hint, fallback, role gating and sensitive-information check to Modules 16 to 20; the pre-post check to Modules 05, 07, 08, 09 and 12 for their free-text boxes.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-15-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. Given Meera clicks "Draft update", then the panel shows the result tagged "Drafted by assistant" with Use this, Edit, Try again, Discard, and no update exists until she posts. (G1, G3, G4, SK09)
2. Given she edits one line, uses it and posts, then the timeline entry shows her as author with "assistant-drafted using Draft update". (G3, G5)
3. Given she discards a draft, then nothing is added to the timeline. (G4)
4. Given Neha (Viewer) opens an incident, then she sees only Catch me up, Timeline narrative and Leadership summary. (G6, SE10, A15)
5. Given Neha reaches Draft update by another route, then it is refused. (SE10, permission)
6. Given Neha clicks "Catch me up", then a briefing shows and nothing is written to the incident. (SK03, G1)
7. Given skills are unavailable, then Meera can declare, post an update, and Arjun can resolve, and the write-up can be completed. (G7, SE3)
8. Given a new incident with no notes, when Catch me up runs, then it says what is missing ("No findings recorded yet") and invents nothing. (SE1, G2)
9. Given notes contain two different theories, then both appear as possibilities. (SE4)
10. Given Meera pastes "password: hunter2" in the update box and clicks "Post update", then the warning appears with three choices and nothing is posted yet. (SK20, G10, SE5)
11. Given she clicks "Hide flagged text", then the box shows "[removed]" and still needs "Post update". (SK20)
12. Given she clicks "Post anyway", then it posts and the use record notes the warning. (SK20)
13. Given Karan posts an update while Meera's draft is open, then her panel shows "Incident has changed since this was drafted: refresh?" (SE6)
14. Given Meera and Karan both draft, then each sees only their own and posting one does not remove the other. (SE7)
15. Given a note says a named person broke the system, then the draft refers to the change, not the person. (G8, N15-1)
16. Given a Customer-facing draft, then it can be copied but nothing leaves the app. (SE9, A17)
17. Given Responder Meera sees a severity suggestion, then she cannot apply it. (permission, SE11)
18. Given the assistant has not replied after 30 seconds, then the unavailable message shows and the boxes remain usable. (G11, SE3)

## 13. Done when
- [ ] Any skill output appears in the review panel with the four choices and the "Drafted by assistant" tag.
- [ ] Accepting output adds a timeline entry naming the person and the skill.
- [ ] With skills unavailable, declaring, updating, resolving and the write-up all still work.
- [ ] A Viewer sees only the three read-only skills.
- [ ] Pasting something that looks like a password warns before posting.
- [ ] Each of G1 to G12 passes its testable meaning above.
- [ ] Skill card format and the one-list register exist and cover every skill.
- [ ] SE1 to SE4, SE10 pass for the first skills; SE5 to SE8 pass where in scope.
- [ ] Skill use record keeps every use.

## 14. Not part of this module
- Skills that act by themselves (posting, assigning, changing anything).
- A screen for managing or creating skills inside the app.
- Skills that read company chat or monitoring tools.
- The individual skills themselves (Modules 16 to 20) and SK19.
- Sending anything outside the app.

## 15. Assumptions and Open points
**Assumptions:** A13 (skills are reusable assistant helpers), A14 (they only suggest), A15 (Viewers get only the three read-only skills), A16 (first three: Draft update, Catch me up, Write-up drafter), A17 (output stays in the app, copy-only).

**Open points**
None yet.
- How is "skills unavailable" switched on for the demo (step 21 of Section 14)? A small demo-only control is needed but a skill-management screen is out of scope. (Proposed: a plain demo-only switch near the sign-in demo box.)
- Does "Use this" on a read-only briefing count as acceptance? (Proposed: it copies the text, is recorded in the use record, and writes no timeline entry.)
- Sensitive text already posted: Section 5.9 says the original of a withdrawn item stays viewable, which means a secret stays readable in the history. Should withdrawal of a flagged item hide the original from everyone except Commanders? (Not decided.)
- Should "Post anyway" be allowed for every kind of flagged content, or blocked for passwords and keys? (Proposed: always allowed, since the check is a warning.)
- Is the 10-second and 30-second slow and unavailable timing right?
- Does the tag stay on posted text after heavy editing? (Proposed: yes, because the person started from a draft.)
