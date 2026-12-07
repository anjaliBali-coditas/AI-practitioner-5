# Spec: Module 20, Skills: Document What Happened

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Write-up drafter Must; others Should |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Helpers that turn the incident record into readable stories and a pre-filled write-up. The Write-up drafter pre-fills the post-incident write-up without inventing a root cause or lessons. The Timeline narrative and Leadership summary give anyone, including leadership, a short readable account. Nothing is saved until a person accepts it.

## 2. Requirements covered
- Section 12.3 E (SK16, SK17, SK18, SK19 Later); Section 12.4 (SK17 card); Section 12.2 (G1-G12, restated in section 8); Section 12.5 (SE1, SE4, SE16, plus SE2, SE3, SE5, SE6, SE7, SE8, SE10); Section 12.6.
- Section 3.3 (skill rows); Section 5.4 E (FR-35 to FR-37); Section 5.8 (FR-45 to FR-48); FR-47 (auto facts); E19 (local time), E22, E27, E28, E29.
- Assumptions A7, A13 to A17 (Section 15).

## 3. Who can do what
| Skill | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| SK16 Timeline narrative | Yes | Yes | Yes |
| SK17 Write-up drafter | Yes | Yes | No |
| SK18 Leadership summary | Yes | Yes | Yes |
| SK19 Patterns across incidents | Out of scope (Later) | Out of scope | Out of scope |

## 4. Skill cards

**Sample record used in worked examples (assumed; see Open points).**
- *Search results slow for some users:* SEV3 · Minor, Resolved. System: Search (Discovery Team). Declared 10:05 by Meera Iyer; Arjun Mehta is Commander. Updates at 10:12 and 10:30 (Meera Iyer) and a final update at 10:50, three in total. Resolved 10:50 by Arjun Mehta, duration about 45 minutes. Customer impact: "Some customers saw slow search results." No cause recorded in any note or update. One follow-up: "Add a warning when search responses get slow" (Karan Shah, To do). No incident actions open.
- *Checkout payments failing* (live, time "now" 14:45): SEV1 · Critical, Identified, systems Payments and Database/Storage, Commander Priya Nair. Declared 14:10 by Priya. Note by Karan Shah at 14:20: "Error rate spiked after the 14:02 deploy." Status Identified at 14:30. Update at 14:32 by Meera Iyer: the cause is a failed database change and the team is rolling it back. Impact: "Customers cannot complete payments; browsing is unaffected." Follow-up open: "Review how database changes are approved" (Arjun Mehta).

### SK17 Write-up drafter (Must)
| Field | Content |
|---|---|
| **Name** | Write-up drafter (button: "Draft write-up") |
| **Job** | Pre-fills the post-incident write-up from the incident record. |
| **When it's offered** | Top of the write-up screen, beside the form. Available on Resolved incidents; also on active ones with the notice "Incident still active" (E27). |
| **What it uses** | Timeline, updates, notes, actions (including follow-ups), systems, durations and highest severity reached. |
| **What it gives back** | A draft for Summary, Root cause, Customer impact, What went well, What could be better and Suggested follow-ups. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Root cause only if a note or update states one; otherwise "Not stated: please complete". Never invents lessons. Factual, in time order, blame-free. Fields needing human judgement are marked "Needs your confirmation". Never saves, marks Final or overwrites typed text silently. |

**Output format** (fields in the order of the write-up form, FR-46):
- **Summary:** at most 5 sentences, in time order: declared, severity (and highest severity reached if different), key status changes, resolved and duration. A "False alarm" line only if the record says so. Marked "Needs your confirmation".
- **Root cause:** the recorded cause quoted with its source and time; or competing possibilities listed (SE4); or "Not stated: please complete".
- **Customer impact:** the incident's impact text unchanged. Marked "Needs your confirmation".
- **What went well:** "Facts from the record that may be worth noting:" up to 3 short facts (for example time to first update, time to resolve); never a lesson; marked "Needs your confirmation". "Not known yet" if nothing is derivable.
- **What could be better:** the same approach (facts such as an update without a next-update time, an action overdue, open incident actions at resolve), marked "Needs your confirmation", or "Not known yet".
- **Suggested follow-ups:** existing follow-ups listed first ("Already created"); then at most 3 suggestions only if tied to a recorded cause; marked "Needs your confirmation".

Resolved sample (no cause recorded):
> **Draft write-up: Search results slow for some users** (Drafted by assistant)
> **Summary:** Search results were slow for some users. The incident was declared at 10:05 as SEV3 · Minor and resolved at 10:50, a duration of about 45 minutes. Three updates were posted. *Needs your confirmation*
> **Root cause:** Not stated: please complete.
> **Customer impact:** Some customers saw slow search results. *Needs your confirmation*
> **What went well:** Facts from the record that may be worth noting: the first update was posted 7 minutes after the incident was declared; the incident was resolved in about 45 minutes. *Needs your confirmation*
> **What could be better:** Not known yet. Nothing in the notes or updates was recorded as a lesson. *Needs your confirmation*
> **Suggested follow-ups:** Already created: "Add a warning when search responses get slow" (Karan Shah, To do). No further follow-ups suggested because no cause was recorded. *Needs your confirmation*

**Good looks like:** Every sentence traceable to the record; honest blanks; Root cause explicitly not guessed; time order; calm tone. **Bad (never):** Naming a root cause such as "a cache problem" with nothing recorded; "Lessons: improve testing"; naming a person as the reason; saving or finalising; writing over text the team already typed; dropping the "Needs your confirmation" markers.
**Behaviour when information is missing:** Each missing field says "Not known yet" or "Not stated: please complete"; the draft is still returned (SE1). An incident declared minutes ago produces a very short summary with nearly everything marked unknown. Conflicting theories (SE4): "Root cause: not agreed. Possibilities recorded: (a) the 14:02 deploy (note, Karan Shah, 14:20); (b) a traffic spike (note, Meera Iyer, 14:25). Needs your confirmation."

### SK16 Timeline narrative (Should)
| Field | Content |
|---|---|
| **Name** | Timeline narrative |
| **Job** | Turns the raw timeline into a short, readable story. |
| **When it's offered** | Button at the top of the Timeline section, and on the write-up screen. |
| **What it uses** | Timeline entries only (declaration, status and severity changes, roles, updates, notes, actions, resolve, reopen). |
| **What it gives back** | One short story in time order. |
| **Who can use it** | Commander, Responder, Viewer. |
| **Rules** | Read-only. Only events on the timeline. Times in the reader's local time with the zone shown (E19). Causes are told only as "The 14:32 update says...". Withdrawn entries are left out and counted ("1 entry was withdrawn"). Never blames. Not saved anywhere. |

**Output format:** a short paragraph or two, at most 150 words, oldest event first, each sentence opening with a time ("At 14:10"), ending with the current state. A final line "Times are shown in [your time zone]."
> **Timeline narrative: Checkout payments failing** (Drafted by assistant)
> At 14:10 Priya Nair declared the incident as SEV1 · Critical, affecting Payments and Database/Storage. At 14:20 Karan Shah noted that the error rate rose after the 14:02 deploy. At 14:30 the status moved to Identified, and at 14:32 Meera Iyer posted an update saying the cause is a failed database change and the team is rolling it back. As of 14:45 the incident is Identified and 2 incident actions are open. Times are shown in your local time (IST).

Resolved example: "At 10:05 Meera Iyer declared the incident as SEV3 · Minor on Search. Meera posted updates at 10:12 and 10:30. At 10:50 Arjun Mehta resolved the incident, about 45 minutes after it was declared. A follow-up was created. The cause was not recorded."
**Good looks like:** Reads like a short story, time order, only recorded events. **Bad (never):** Events out of order; invented times; "after the engineer's mistake"; a cause nobody recorded; quoting a withdrawn entry.
**When information is missing:** Only the declaration exists: "At 14:10 Priya Nair declared the incident as SEV1. Nothing else has been recorded yet."

### SK18 Leadership summary (Should)
| Field | Content |
|---|---|
| **Name** | Leadership summary |
| **Job** | Produces a one-paragraph summary of an incident for leaders. |
| **When it's offered** | Button on the incident page header area and on the write-up screen. |
| **What it uses** | Impact, severity (and highest reached), duration or time running, recorded cause, follow-ups and actions. |
| **What it gives back** | A single paragraph in this order: impact, duration, cause (if known), what is being done to prevent a repeat. |
| **Who can use it** | Commander, Responder, Viewer. |
| **Rules** | Read-only; copyable. Cause only if recorded, otherwise "The cause has not been recorded." Prevention only from existing follow-ups or recorded decisions. Plain wording, no jargon, no blame, no sensitive information. At most 90 words. |

**Output format:** one paragraph, 3 to 5 sentences, starting with the severity mark and title.
> **Leadership summary** (Drafted by assistant)
> 🔴 **SEV1 · Critical: Checkout payments failing.** Customers cannot complete payments; browsing is unaffected. The incident has been running for 35 minutes and is at the Identified stage. The 14:32 update records the cause as a failed database change, and the team is rolling it back. We don't yet know how many orders were affected. One follow-up is open: review how database changes are approved.

Resolved example: "🟡 **SEV3 · Minor: Search results slow for some users.** Some customers saw slow search results. The incident lasted about 45 minutes and was resolved at 10:50. The cause has not been recorded. One follow-up is open: add a warning when search responses get slow."
**Good looks like:** One paragraph a leader reads in 15 seconds; honest about unknowns. **Bad (never):** More than one paragraph; "root cause was human error"; promises ("this will not happen again"); naming individuals as at fault.
**When information is missing:** "The cause has not been recorded." / "Not known yet: customer impact." No follow-ups: "No follow-up actions have been recorded yet."

### SK19 Patterns across incidents (Later)
Out of scope for this version (Section 11). No button, screen or behaviour is built. Placeholder only: a future Commander-only helper that notices recurring systems, causes or themes across past incidents.

## 5. User flows
**Flow A, Draft write-up (Commander or Responder).**
1. Open the write-up screen of an incident (auto facts and form are shown). 2. Select **Draft write-up**. 3. A working indicator shows; the review panel opens above the form, tagged "Drafted by assistant", with every field and its marker. 4. **Edit** changes any field in the panel; **Try again** makes another draft (the previous one stays until discarded); **Discard** closes the panel and leaves the form untouched. 5. **Use this** copies the draft into the form fields that are empty. For a field that already has text, the panel shows "Replace what's there?" with the existing text; nothing is overwritten without a yes. 6. The person reviews the form, removes the "Needs your confirmation" markers as they confirm each field, and selects **Save as Draft**. 7. Later they select **Mark as Final**. 8. The timeline records the save (section 10).
*Active incident:* the panel shows "Incident still active: this draft reflects the record so far."
*Final write-up exists:* the panel shows "A write-up already exists (Final). Use this will not change it until you choose to replace fields." Edits stay logged by the core module (E28).
*Failure:* unavailable: message in section 7; the form works by hand. If the incident changes while the panel is open: "Incident has changed since this was drafted: refresh?" (SE6). Two people drafting each get their own; whichever is saved is logged (SE7).

**Flow B, Timeline narrative (any role).** 1. In the Timeline section select **Tell the story**. 2. The panel shows the narrative tagged "Drafted by assistant". 3. **Copy text**, **Try again**, **Discard**. 4. Nothing is saved and the timeline is unchanged. A Commander or Responder on the write-up screen may also choose **Use this**, which inserts the narrative into the Summary field if it is empty (proposed).

**Flow C, Leadership summary (any role).** 1. Select **Leadership summary** on the incident page or write-up. 2. Panel shows the paragraph. 3. **Copy text**, **Try again**, **Discard**. Viewers do the same.

## 6. Screens and content
- **Write-up screen:** "Draft write-up" button above the form, in the same row as Save as Draft; "Tell the story" and "Leadership summary" beside the auto facts. Panel opens above the form, wide enough to show all six fields.
- **Timeline section:** "Tell the story" at the top, beside the order toggle and filters.
- **Incident page:** "Leadership summary" in the header's action row, next to "Catch me up".
- **Markers:** each pre-filled field shows "Needs your confirmation" until the person clears it; "Not stated: please complete" is highlighted.
- **Viewer view:** only "Tell the story" and "Leadership summary" appear; Draft write-up and the form edit controls do not.
- **Mobile:** panel is single column and full width; fields stack; buttons are large and stacked; the narrative is plain text without sideways scrolling.

## 7. Wording
- Buttons: "Draft write-up", "Tell the story" (proposed label for Timeline narrative), "Leadership summary", "Use this", "Edit", "Try again", "Discard", "Copy text" (proposed), "Save as Draft", "Mark as Final" (these two belong to Module 12).
- Tag: "Drafted by assistant"; once saved, the write-up shows the person as author with an "assistant-drafted" tag on the pre-filled fields.
- Verbatim: "Not stated: please complete"; "Needs your confirmation"; "Not known yet"; "Incident has changed since this was drafted: refresh?"; "Incident still active" (E27 notice, wording as in Module 12).
- Hints (proposed): Draft write-up: "Pre-fills the write-up from what was recorded. It does not guess a root cause or add lessons. Nothing is saved until you save." Tell the story: "Turns the timeline into a short story. It only uses what is on the timeline." Leadership summary: "One paragraph for leaders. It only uses what is recorded."
- Not enough information: "Nothing else has been recorded yet." / "No follow-up actions have been recorded yet." / "The cause has not been recorded."
- Unavailable (proposed): "The assistant isn't available right now. You can carry on without it."

## 8. Business rules
1. No skill here saves, finalises, posts or changes any record; the person saves the write-up (G1).
2. Outputs use only the incident record; unknowns say "Not known yet"; root cause says "Not stated: please complete" unless a note or update stated one (G2).
3. All output shows "Drafted by assistant" until accepted (G3).
4. Every output can be edited (where editable), discarded or retried (G4, SE2).
5. When pre-filled content is saved in the write-up, the timeline names the person and the skill (G5).
6. Viewers can use only Timeline narrative and Leadership summary; Draft write-up is not shown to them and is refused if attempted (G6, SE10, A15).
7. With skills unavailable, declaring, updating, resolving and writing the write-up by hand all work (G7, SE3).
8. Wording is calm, plain and blame-free; no person is named as at fault (G8).
9. Each skill always produces its fixed structure and length limits (G9).
10. Sensitive information found in the record is left out of the output and the person is warned (G10, SE5).
11. A working indicator shows; results should be quick enough to use while the team is still together (G11).
12. Each skill works on every incident and every system, from every entry point (G12).
13. Root cause is never guessed or inferred from timing (for example "after the deploy" is not a cause).
14. "What went well" and "What could be better" contain only recorded facts, never invented lessons.
15. Fields needing human judgement carry "Needs your confirmation" until the person clears them.
16. Use this never overwrites text already in a form field without an explicit yes.
17. Competing theories are shown as competing possibilities; none is chosen (SE4).
18. Times in narratives follow the reader's local time with the zone shown (E19).
19. On a Resolved incident Draft write-up, Tell the story and Leadership summary all remain available (SE16).
20. The narrative lists events in true time order and leaves out withdrawn entries, noting how many were withdrawn.
21. Open incident actions at resolve are mentioned as a fact in "What could be better" (E22).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Not enough information | Say what is missing; minimal, honest result | Must |
| SE2 | Output wrong or misleading | Edit, Try again or Discard; nothing saved | Must |
| SE3 | Skill unavailable or slow | Friendly message; manual write-up fully available | Must |
| SE4 | Conflicting theories about cause | Listed as competing possibilities; none chosen | Must |
| SE5 | Sensitive information in notes or draft | Warn; outward-facing text leaves it out | Should |
| SE6 | Incident changes while panel open | "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people draft at once | Each has own draft; whichever is saved is logged | Should |
| SE8 | Skill used repeatedly | Allowed; previous result stays until discarded | Should |
| SE10 | Viewer tries Draft write-up | Not shown; refused | Must |
| SE16 | Incident already Resolved | Write-up and summary skills remain available | Should |
| SD1 | Write-up opened on an active incident (E27) | Draft allowed with "Incident still active" notice | Should |
| SD2 | A Final write-up already exists | Draft panel warns; nothing replaced without a yes | Should |
| SD3 | Resolved within minutes (E29) | Summary states the short duration; "False alarm" only if the record says so | Should |
| SD4 | Open incident actions at resolve (E22) | Mentioned as a fact under What could be better | Must |
| SD5 | Update or note was withdrawn | Not used as a source; narrative counts it | Should |
| SD6 | Reopened incident | Narrative and summary tell it as one story with "reopened N times" (new, please confirm) | Should |
| SD7 | A Draft was saved earlier and is edited by hand | Draft write-up offers empty fields only, replacing others only on yes | Should |

## 10. Timeline entries this module writes
- Write-up drafter, saved: "Meera saved the write-up as Draft, pre-filled with Draft write-up". Marked Final: "Meera marked the write-up Final (pre-filled with Draft write-up)". (Proposed wording, in addition to the core module's own "write-up saved" entry; if the person overwrote every pre-filled field, the skill wording is still used because the draft was used.)
- Timeline narrative and Leadership summary: no timeline entry (they create nothing). The skill-use record keeps who used them. If a Commander or Responder inserts the narrative into the Summary field and saves, the save entry above applies.
- Discarded or unused drafts: no timeline entry; the skill-use record notes "not accepted".

## 11. Connections to other modules
- **Module 12 (Post-Incident Write-up):** hosts Draft write-up, the form, Save as Draft / Mark as Final, the auto facts (FR-47) and the "Incident still active" notice (E27). SK17 fills the form only.
- **Module 03 (Timeline & Audit Trail):** SK16 reads the timeline; entries above are written here; originals are never altered.
- **Module 09 (Action Tracking):** SK17 and SK18 read actions and follow-ups. **Module 11:** open-action flag at resolve (E22). **Module 06:** hosts the incident-page button for Leadership summary. **Module 14:** layout. **Module 15:** panel, tag, gating, fallback.
- **Module 19:** SK14 (Suggest follow-ups) is also offered on the write-up; this module only reads its results.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-20-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 (SK17) Given the resolved Search results slow for some users with no recorded cause, When Meera selects Draft write-up, Then Summary, Customer impact, What went well, What could be better and Suggested follow-ups are pre-filled, Root cause says "Not stated: please complete", and judgement fields say "Needs your confirmation".
- T2 (SK17, G1) Given the panel is open, When no one selects Use this, Then the form and the write-up are unchanged.
- T3 (SK17, G2) Given no note or update states a cause, When the draft is made, Then no cause appears anywhere in it.
- T4 (SK17, SE4) Given two notes name different causes, When drafted, Then Root cause lists both as possibilities and picks neither.
- T5 (SK17, G6) Given Neha (Viewer), When she opens the write-up, Then Draft write-up is not shown and a direct attempt is refused.
- T6 (SK17, SD2) Given a Final write-up exists, When Draft write-up is used, Then a warning shows and nothing is replaced without a yes.
- T7 (SK17, G5) Given Meera uses the draft and saves, When the write-up is saved as Draft, Then the timeline names Meera and Draft write-up.
- T8 (SK17, SE1) Given an incident declared minutes ago, When drafted, Then the result is short, honest and shows "Not known yet" in most fields.
- T9 (SK16) Given Checkout payments failing, When Neha selects Tell the story, Then a short story in time order appears with the zone shown; nothing is saved or added to the timeline.
- T10 (SK16, SD5) Given a withdrawn note, When the narrative is made, Then the note's text is not used and "1 entry was withdrawn" is noted.
- T11 (SK18) Given Neha opens Checkout payments failing, When she selects Leadership summary, Then one paragraph appears with impact, duration, recorded cause and follow-ups, and "Not known yet" for orders affected.
- T12 (SK18, G2) Given no cause recorded, When the summary is made, Then it says "The cause has not been recorded."
- T13 (SE3, G7) Given skills are unavailable, When any button is used, Then the friendly message shows and the write-up can be filled and saved by hand.
- T14 (SE6) Given a panel is open on an active incident, When Priya changes severity, Then "Incident has changed since this was drafted: refresh?" appears.
- T15 (SE16) Given the incident is Resolved, When a Responder opens the write-up, Then Draft write-up, Tell the story and Leadership summary all work.
- T16 (SE7) Given Meera and Karan both draft, When Karan saves, Then Meera's draft is still discardable and only Karan's save is logged.

## 13. Done when
- [ ] On the resolved sample incident, Draft write-up pre-fills sections; Root cause says "Not stated: please complete" if none was recorded; judgement fields say "Needs your confirmation".
- [ ] Neha (Viewer) can use Timeline narrative and Leadership summary but not Draft write-up.
- [ ] Nothing is saved until the person accepts.
- [ ] Timeline narrative reads as a short story in time order.
- [ ] Competing causes are listed, not resolved; no invented lessons.
- [ ] Draft write-up never overwrites existing text without a yes.
- [ ] Write-up and summary skills remain available on a Resolved incident.
- [ ] With skills unavailable, the write-up can still be completed by hand.

## 14. Not part of this module
- Patterns across incidents (SK19, Later).
- Auto-saving or auto-finalising a write-up; PDF or Word export; print view (Module 12, Could).
- Cross-incident reports or averages (Section 11).
- Sending summaries outside the app.

## 15. Assumptions and Open points
**Assumptions:** A7 resolved incidents are read-only except the write-up and follow-up actions; A13 skills are reusable assistant helpers; A14 skills only suggest; A15 Viewers get only Catch me up, Timeline narrative, Leadership summary; A16 first three skills are Draft update, Catch me up, Write-up drafter; A17 skill output stays in the app (copy-only).

**Open points**
None yet. Questions found while writing:
1. The sample Search incident has a "finished write-up", yet the demo expects Root cause "Not stated" on it. Proposed: Draft write-up reads only notes and updates, so it says "Not stated" even if the existing write-up has a cause. Confirm what that finished write-up contains.
2. Information-only outputs (SK16, SK18) show Copy text in place of Use this and Edit for Viewers; for Commander and Responder on the write-up screen, Use this inserts text into Summary (proposed). Confirm.
3. What may "What went well" show when nothing was recorded? Proposed: only plain facts (time to first update, time to resolve), clearly marked.
4. Button label "Tell the story" and the timeline wording for saved pre-filled write-ups are proposed.
5. The sample record details used in the examples (update times, names, follow-up title) must be confirmed in Module 01.
