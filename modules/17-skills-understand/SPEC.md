# Spec: Module 17, Skills: Understand What's Broken

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Should / Could |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Helpers that sharpen the picture of what is wrong and surface what the team already knows. They turn rough symptoms into a clear customer-impact sentence, point to earlier similar incidents and their lessons, offer useful questions, and tidy hurried notes. They only suggest; nothing on the incident changes until a person accepts.

## 2. Requirements covered
- Section 12.3 B (SK05, SK06, SK07, SK08); Section 12.2 (G1-G12, restated in section 8); Section 12.5 (SE1, SE4, SE15, plus SE2, SE3, SE5, SE6, SE8, SE10 as they apply); Section 12.6.
- Section 3.3 (skill rows); Section 5.3 (FR-12, FR-14); Section 5.4 B (FR-21 to FR-24); FR-50 and FR-51 (originals stay viewable); E15, E40.
- Assumptions A13 to A17 (Section 15).

## 3. Who can do what
| Skill | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| SK05 Impact statement writer | Yes | Yes | No |
| SK06 Similar past incidents | Yes | Yes | No |
| SK07 Investigation prompts | Yes | Yes | No |
| SK08 Note tidy-up | Yes | Yes | No |

## 4. Skill cards

**Sample record used in worked examples (assumed; see Open points).**
- *Checkout payments failing:* SEV1 · Critical, Identified, systems Payments (Payments Team) and Database/Storage (Platform Team), Commander Priya Nair. Note by Karan Shah at 14:20: "Error rate spiked after the 14:02 deploy." The 14:32 update says the cause is a failed database change and the team is rolling it back.
- *Search results slow for some users:* SEV3 · Minor, Resolved, system Search (Discovery Team), declared 10:05, resolved 10:50 (about 45 minutes), customer impact "Some customers saw slow search results", with a finished write-up and one follow-up. The only past incident in the sample data.

### SK05 Impact statement writer (Should)
| Field | Content |
|---|---|
| **Name** | Impact statement writer |
| **Job** | Turns rough symptoms into one clear, plain-language customer-impact sentence. |
| **When it's offered** | Button beside the customer-impact field on the Declare form and on the incident page. |
| **What it uses** | Title, description, current impact text (if any), affected systems, notes and updates. |
| **What it gives back** | One sentence for the impact field, plus anything not known. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Says only what is recorded. Says what customers experience, not what is wrong inside. No system names, no causes, no blame. Does not say a feature is "unaffected" unless the record says so. Never changes the field by itself. |

**Output format:** (a) **Impact:** one sentence, at most 25 words, ideally "Customers cannot ...; ... is unaffected." (b) **Not known yet:** up to three short items (omitted if none).
> **Impact:** Customers are seeing errors when they try to pay and may not be able to complete their purchase.
> **Not known yet:** how many customers are affected; whether browsing is affected.
Input behind that example: description "payments erroring". With the full live record (which says browsing is unaffected): "Customers cannot complete payments; browsing is unaffected."

**Good looks like:** A sentence a customer-support person could read aloud; present tense; matches the description. **Bad (never):** "A faulty database change is breaking checkout" (cause, internal detail); "All customers are affected" when numbers are unknown; "Payments Team error" (internal naming); a sentence longer than 25 words.
**When information is missing:** Description empty and no impact: "Impact: Not known yet. Add what you see in the description, then try again." No invented sentence.

### SK06 Similar past incidents (Should)
| Field | Content |
|---|---|
| **Name** | Similar past incidents (button: "Seen this before?") |
| **Job** | Finds earlier Resolved incidents with similar symptoms or systems and shows what was found, the fix and the lessons. |
| **When it's offered** | Declare form (beside the description) and incident page (What's broken section). |
| **What it uses** | Title, description, affected systems of this incident; all Resolved incidents with their updates, notes and write-ups. |
| **What it gives back** | Up to three matches, most similar first, or a plain "No similar past incidents". |
| **Who can use it** | Commander, Responder. |
| **Rules** | Complements, never replaces, the duplicate warning for active incidents (FR-14). Quotes the past write-up; does not restate it as new fact or apply its cause to this incident. Each match is a lead, not an answer. |

**Output format:** per match: **Title** (link to open it), severity label, date, duration; **Why it looks similar** (shared system or shared symptom, one line); **What was found**; **The fix**; **Lessons** (what went well, what could be better, as written). Fields the old write-up left empty say "Not stated". At most 3 matches.
> **Search results slow for some users** · 🟡 SEV3 · Minor · 45 min
> **Why it looks similar:** Same system (Search) and similar symptom (slow results).
> **What was found:** Not stated in the write-up.
> **The fix:** Not stated in the write-up.
> **Lessons:** What went well: *(the write-up's own words)*. What could be better: *(the write-up's own words)*.
> Open that incident
Used on the Declare form with title "Search results slow for some users". If two past incidents disagree about the cause, both are listed separately and neither is called the answer (SE4).

**Good looks like:** Right incident, linked, with the old lessons in the old team's own words; clear that this is a lead. **Bad (never):** Saying "this is the same problem"; telling the team to apply the old fix; matching on unrelated systems only; listing an active incident (that is the duplicate warning's job).
**When no match:** "No similar past incidents." (For Checkout payments failing against the sample data.) When the input is too thin to compare (title only, no systems): "Not enough detail to compare yet. Add a description or a system."

### SK07 Investigation prompts (Could)
| Field | Content |
|---|---|
| **Name** | Investigation prompts (button: "Need ideas?") |
| **Job** | Offers a short checklist of useful questions for the current stage and affected system. |
| **When it's offered** | Incident page, What's broken section. |
| **What it uses** | Current status, affected systems, what is already recorded in notes and updates (to avoid asking what is answered). |
| **What it gives back** | Three to five short questions. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Questions only: no answers, no suggested causes, no instructions to do a specific fix. Each question at most 15 words. Skips questions the record already answers. If notes contain competing theories, includes one question inviting the team to compare them and lists the theories without choosing (SE4). |

**Output format:** heading "Questions for [status] · [system(s)]", then a numbered list of three to five questions.
> **Questions for Identified · Payments, Database/Storage**
> 1. How will we know the fix has worked? 2. Who needs to be told once the fix is in place? 3. Is it all customers or only some? 4. Has it happened before? *(Skipped: "What changed recently?", already noted: the 14:02 deploy.)*
Two competing notes (one says "deploy", one says "traffic spike") produce: "Competing possibilities in the notes: the 14:02 deploy; a traffic spike. What would show which one fits?"

**Good looks like:** Fits the stage; short; open questions. **Bad (never):** "Check whether the database team's change broke it" (cause, blame); repeating a question already answered; more than five questions.
**When information is missing:** Always possible; with nothing recorded the three general questions are offered ("What changed recently?", "Is it all customers or some?", "Has it happened before?") and "No findings recorded yet" is shown above them.

### SK08 Note tidy-up (Could)
| Field | Content |
|---|---|
| **Name** | Note tidy-up |
| **Job** | Rewrites a hurried note into a clear, readable one without changing its meaning. |
| **When it's offered** | Button beside the note box, once there is text in the box (or on an existing note the person is editing). |
| **What it uses** | Only the text of that note; the incident's systems for spelling of names. |
| **What it gives back** | A tidied version shown next to the original. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Adds no new fact, number, time, name or cause. Keeps uncertainty ("maybe", "not sure") as uncertainty. Keeps both sides of competing theories. Does not remove information. The original stays viewable after use. |

**Output format:** two blocks, **Your note** and **Tidied**, the tidied one at most 1.5 times the length of the original, plus one line "Changed: wording only." (or lists anything it could not read).
> **Your note:** pymt svc 500s after 14:02 deploy, db migr maybe?? rollback started
> **Tidied:** Payment errors started after the 14:02 deploy. A database migration may be involved (not confirmed). Rollback has started.
> Changed: wording only.

**Good looks like:** Same meaning, readable, same level of certainty. **Bad (never):** Turning "maybe" into a fact; adding who did something; softening or removing a warning; adding a cause.
**When information is missing:** Note too short or already clear: "This note is already clear." and no change offered. Unreadable parts are left as written and listed.

## 5. User flows
**Flow A, Impact statement.** 1. Select **Suggest impact** beside the impact field. 2. Panel shows the sentence (tagged "Drafted by assistant"). 3. **Use this** puts the sentence in the field (on Declare, not yet submitted; on the incident page, saved as an impact edit and logged); **Edit** changes it first; **Try again**; **Discard** leaves the field as it was. *Failure:* friendly message, field stays editable by hand.

**Flow B, Seen this before?** 1. Select **Seen this before?** 2. Panel lists matches or "No similar past incidents". 3. **Open that incident** opens it in the same window with a way back (declaring is not lost; typed text is kept). 4. **Use this** adds the matches as a note on this incident (on the Declare form, adds them to the note box shown after declaring; proposed). 5. **Discard** closes.

**Flow C, Need ideas?** 1. Select **Need ideas?** 2. Panel shows questions. 3. **Use this** adds them as a note, "Questions to consider" (editable first); **Discard** closes. Nothing else changes.

**Flow D, Note tidy-up.** 1. Type a note. 2. Select **Tidy note**. 3. Panel shows both versions. 4. **Use this** replaces the box text with the tidied text; the original is kept and shown on the posted note as "View original". 5. The person posts the note as normal. **Discard** keeps the typed text.

Shared: if the incident changes while a panel is open, "Incident has changed since this was drafted: refresh?" appears (SE6). Repeated use is allowed; earlier results stay until discarded (SE8).

## 6. Screens and content
- **Declare form:** "Suggest impact" beside Customer impact; "Seen this before?" beside Description. Neither blocks submitting.
- **What's broken section:** "Suggest impact" beside the impact text; "Seen this before?" and "Need ideas?" in the section header; "Tidy note" beside the note box, under the gentle "Don't paste passwords or customer personal data" reminder.
- **Review panel:** under the helped element; tag, result, hint, four choices. The tidy-up panel shows both versions stacked (phone) or side by side (laptop).
- **Mobile:** buttons are full-width and stacked; panel is single column; match lists scroll with the page.

## 7. Wording
- Buttons: "Suggest impact" (proposed label), "Seen this before?", "Need ideas?", "Tidy note" (proposed label), "Use this", "Edit", "Try again", "Discard", "Open that incident" (proposed).
- Tag: "Drafted by assistant"; after posting: "assistant-drafted". Note tidy-up posted note: "View original" (proposed).
- Hints (proposed): Suggest impact: "Turns your symptoms into a plain sentence for customers' point of view. It does not guess causes or numbers." Seen this before?: "Looks through resolved incidents for similar systems or symptoms. Each result is a lead, not an answer." Need ideas?: "Offers questions to think about. It does not suggest causes." Tidy note: "Makes your note easier to read. It does not change what you meant."
- Missing information: "Not known yet", "No findings recorded yet", "Not stated", "No similar past incidents", "Not enough detail to compare yet. Add a description or a system." (proposed), "This note is already clear." (proposed).
- Unavailable (proposed): "The assistant isn't available right now. You can carry on without it."

## 8. Business rules
1. Nothing on the incident (impact, notes, systems, actions) changes until the person selects Use this (G1).
2. Output uses only what is in the incident or in earlier incidents' records; unknowns say "Not known yet" or "Not stated" (G2).
3. Every result carries "Drafted by assistant" until accepted (G3).
4. Every result can be edited, discarded or retried (G4, SE2).
5. Accepted output is recorded on the timeline with the person's name and the skill (G5).
6. Viewers cannot see or use these skills; attempts are refused (G6, SE10).
7. If unavailable, the impact field, notes and declaring work exactly as before (G7, SE3).
8. Wording is calm, plain and blame-free; no internal names in the impact sentence (G8).
9. The impact sentence is one sentence of at most 25 words; at most 3 matches; 3 to 5 questions; tidied note at most 1.5 times the original (G9).
10. Passwords, keys and customer personal details are never repeated in output; the person is warned if the input contained them (G10, SE5).
11. A working indicator shows; results appear fast enough for mid-incident use (G11).
12. Each skill works on every incident and system from each entry point (G12).
13. No skill here states a cause that nobody recorded (G2).
14. Competing theories in notes are listed as competing possibilities; none is chosen (SE4).
15. Note tidy-up never changes meaning, certainty or facts; the original is always viewable afterwards (FR-50, FR-51).
16. "Seen this before?" only matches Resolved incidents; an active match is left to the duplicate warning.
17. "Seen this before?" never changes this incident's severity, systems or status.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Not enough information | Say what is missing ("No findings recorded yet", "Not enough detail to compare yet") | Must |
| SE2 | Output wrong or misleading | Edit, Try again or Discard; nothing changes | Must |
| SE3 | Skill unavailable or slow | Friendly message; manual route stays fully available | Must |
| SE4 | Notes contain conflicting theories | Listed as competing possibilities; none chosen | Must |
| SE5 | Sensitive information in the input | Warn before use; leave it out of output | Should |
| SE6 | Incident changes while panel open | "Incident has changed since this was drafted: refresh?" | Should |
| SE8 | Same skill used repeatedly | Allowed; previous result stays until discarded | Should |
| SE10 | Viewer tries these skills | Not shown; refused | Must |
| SE15 | No similar past incident | "No similar past incidents" | Should |
| SU1 | Tidy-up on a note that was already posted | Same flow; saved as an edit ("edited by ... at ..."); original viewable (E15) | Should |
| SU2 | Impact edited by hand while panel open | Panel shows the changed-incident message; Use this will replace the new text only after the person confirms (new, please confirm) | Should |
| SU3 | Past write-up has empty fields | Shown as "Not stated"; no gaps filled in | Must |
| SU4 | Two matches disagree on cause | Both listed; neither called the answer | Must |
| SU5 | Resolved incident | SK05, SK06, SK07, SK08 still allowed on the write-up and notes only where editing is allowed by Module 11; impact edits follow that module's lock (new, please confirm) | Should |

## 10. Timeline entries this module writes
- SK05 accepted: "Meera updated the customer impact, drafted with Impact statement writer" (proposed wording; sits beside the normal "impact edited" entry).
- SK06 accepted: "Karan added a note drafted with Similar past incidents".
- SK07 accepted: "Karan added a note drafted with Investigation prompts".
- SK08 accepted: "Karan added a note tidied with Note tidy-up". The posted note shows the "assistant-drafted" tag and "View original".
- Discarded or ignored output: no timeline entry; the skill-use record notes "not accepted".

## 11. Connections to other modules
- **Module 05 (Declare Incident):** hosts Suggest impact and Seen this before? on the form; the form's required fields and duplicate warning (FR-14) are unchanged.
- **Module 07 (What's Broken):** hosts all four skill buttons; owns the impact field, notes and the sensitive-data reminder (E40).
- **Module 12 (Post-Incident Write-up) and Module 11:** SK06 reads finished write-ups and Resolved incidents. **Module 03:** receives accepted entries; keeps originals (FR-50). **Module 01:** sample incidents. **Module 15:** panel, tag, gating, sensitive-information check.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-17-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 (SK05, G1) Given the Declare form with description "payments erroring", When Meera selects Suggest impact, Then a plain sentence of at most 25 words appears with "Not known yet" items; the field is unchanged until Use this.
- T2 (SK05, G2) Given the record does not say browsing is fine, When the sentence is drafted, Then it does not claim browsing is unaffected.
- T3 (SK06) Given a new incident on the Search system, When the person selects Seen this before?, Then "Search results slow for some users" appears with severity, duration, what was found, fix and lessons, or "Not stated" where empty.
- T4 (SK06, SE15) Given Checkout payments failing, When selected, Then "No similar past incidents" is shown.
- T5 (SK06, G1) Given a match is shown, When the person discards, Then the incident has no new note.
- T6 (SK07, SE4) Given notes naming two theories, When Need ideas? is used, Then both are listed as possibilities and no one is chosen.
- T7 (SK07) Given an empty incident, When used, Then the three general questions appear with "No findings recorded yet".
- T8 (SK08, FR-50) Given a typed rough note, When tidied and posted, Then the posted note shows the tidied text and "View original" shows the typed text.
- T9 (SK08, G2) Given "maybe" in the note, When tidied, Then the tidied note still says "may" or "not confirmed".
- T10 (SE10, G6) Given Neha (Viewer), When she opens What's broken, Then none of the four buttons appear, and a direct attempt is refused.
- T11 (SE3, G7) Given skills are unavailable, When any button is used, Then the friendly message appears and notes, impact edits and declaring still work.
- T12 (SE5, G10) Given a note containing a password-like text, When Tidy note is selected, Then a warning appears before use and the text is not repeated outside the note.
- T13 (SE6) Given a panel is open, When another person adds a note, Then "Incident has changed since this was drafted: refresh?" appears.
- T14 (SK05, G5) Given Use this on the incident page, When saved, Then the timeline shows the impact edit and the skill name.

## 13. Done when
- [ ] Impact writer turns "payments erroring" into a clear customer-impact sentence for review.
- [ ] Seen this before? on a search-related incident points to the resolved "Search results slow" incident and its lessons.
- [ ] Note tidy-up keeps the original viewable.
- [ ] Nothing changes on the incident until the person accepts.
- [ ] "No similar past incidents" appears when nothing matches.
- [ ] Conflicting theories are listed, not resolved.
- [ ] No result states a cause that nobody recorded.
- [ ] Viewers see none of these four skills; with skills unavailable, notes, impact and declaring still work.

## 14. Not part of this module
- Patterns across incidents (SK19, Later; out of scope).
- Merging duplicate incidents or linking incidents to each other (Section 11).
- Auto-detecting sensitive information (that is SK20, Module 15).
- Any change to systems, severity or status.

## 15. Assumptions and Open points
**Assumptions:** A13 skills are reusable assistant helpers; A14 skills only suggest; A15 Viewers get only Catch me up, Timeline narrative and Leadership summary; A16 first three skills are Draft update, Catch me up, Write-up drafter; A17 skill output stays in the app. Also A4 (several systems per incident) and A12 (impact and title are editable and logged).

**Open points**
None yet. Questions found while writing:
1. The sample record details used in the examples (note text, times, past write-up wording) are not fixed in Module 01; confirm them.
2. What does "accepting" Seen this before? and Need ideas? do? Proposed: add the text as a note. Confirm, or make them view-only.
3. Should Seen this before? also search the notes of past incidents or only titles, descriptions, systems and write-ups? Proposed: all of them.
4. The sample Search incident has a finished write-up whose cause may or may not be stated; the demo only needs "lessons". Confirm what that write-up says.
