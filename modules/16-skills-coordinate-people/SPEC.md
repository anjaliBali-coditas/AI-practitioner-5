# Spec: Module 16, Skills: Coordinate People

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Catch me up Must; others Should/Could |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Helpers that get the right people into the right roles and bring newcomers up to speed. Catch me up gives anyone, including leadership, a 30-second briefing on any incident. The other three skills suggest a severity, suggest who to involve, and nudge when key roles are empty. All of them only suggest; a person decides.

## 2. Requirements covered
- Section 12.3 A (SK01, SK02, SK03, SK04); Section 12.4 (SK03 card).
- Section 12.2 (G1-G12, restated in section 8); Section 12.5 (SE1, SE11, plus SE3, SE6, SE10 as they apply); Section 12.6.
- Section 3.3 (skill rows); Section 4 (severity definitions); Section 5.4 A (FR-17 to FR-20) and FR-21 (owning team and on-call contact); FR-12 (Declare form); FR-38 (only Commanders change severity); E3, E33, E34.
- Assumptions A1, A2, A13 to A17 (Section 15).

## 3. Who can do what
| Skill | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| SK03 Catch me up | Yes | Yes | Yes |
| SK01 Severity advisor | Yes | Yes | No |
| SK02 Who to pull in | Yes | Yes | No |
| SK04 Staffing check | Yes | Yes | No |

Using the advice is a separate matter from seeing it. Only a Commander can change severity or assign roles on an existing incident (Section 3.3), so a Responder sees advice from SK01 and SK02 on the incident page but cannot apply it (see section 5). On the Declare form, a Responder may set severity because declaring allows it.

## 4. Skill cards

**Sample record used in all worked examples (assumed to exist in the sample data; see Open points).**
- *Checkout payments failing:* SEV1 · Critical, status Identified, systems Payments (Payments Team) and Database/Storage (Platform Team). Declared 14:10. Priya Nair is Commander; Meera Iyer is Communications lead; Karan Shah is Scribe. Customer impact: "Customers cannot complete payments; browsing is unaffected." Note by Karan at 14:20: "Error rate spiked after the 14:02 deploy." Latest update 14:32 by Meera: cause identified as a failed database change, rolling back; next update by 15:00. Actions: "Roll back the faulty database change" (Karan, High, In progress); "Confirm payments are processing after the rollback" (Meera, High, To do, due 14:40, overdue); "Tell the support team about the problem" (Priya, Done); "Confirm which systems are affected" (Meera, Done); follow-up "Review how database changes are approved" (Arjun Mehta, To do). The time "now" in examples is 14:45.
- *Search results slow for some users:* SEV3 · Minor, Resolved, system Search (Discovery Team), declared 10:05, resolved 10:50 (about 45 minutes), no cause recorded.

### SK03 Catch me up (Must)
| Field | Content |
|---|---|
| **Name** | Catch me up |
| **Job** | Gives a short briefing so someone joining late, taking command or returning from a break knows where things stand. |
| **When it's offered** | One prominent button at the top of every incident page. Also shown automatically (once, dismissible) to a person who has just taken command. |
| **What it uses** | The whole incident record: header facts, roles, systems, impact, updates, notes, actions, timeline. |
| **What it gives back** | A briefing readable in about 30 seconds, in the fixed order below. |
| **Who can use it** | Commander, Responder, Viewer. |
| **Rules** | Current state first, history second. Always shows severity (label and colour). Always says if no Commander is assigned. Names open and overdue actions. People by name and role. Never makes up missing details. Changes nothing. |

**Output format** (always these seven labelled lines, in this order, at most 130 words in total, one to two sentences per line):
1. **What's wrong** 2. **How bad** (severity label) 3. **Where we are** (status) 4. **What's been found or tried** 5. **Who's doing what** (Commander first; "⚠ No commander" if none; "Unassigned" for empty roles) 6. **What's still open** (counts of open incident actions and follow-ups; overdue items named) 7. **Last update** (author, time, "x min ago", next update due if set).

> **Catch me up: Checkout payments failing** (Drafted by assistant)
> **What's wrong:** Customers cannot complete payments; browsing is unaffected.
> **How bad:** 🔴 SEV1 · Critical.
> **Where we are:** Identified. The 14:32 update says the cause is a failed database change and the team is rolling it back.
> **Found or tried:** A note at 14:20 says the error rate rose after the 14:02 deploy. Rollback is in progress.
> **Who's doing what:** Priya Nair is Commander. Meera Iyer is Communications lead and is confirming payments after the rollback. Karan Shah is Scribe and is rolling back the database change.
> **Still open:** 2 incident actions (1 in progress, 1 to do) and 1 follow-up. Overdue: "Confirm payments are processing after the rollback" (Meera Iyer, due 14:40).
> **Last update:** 14:32 by Meera Iyer, 13 min ago. Next update due by 15:00. Not known yet: how many orders were affected.

**Good output looks like:** Severity visible in the first two lines; one fact per sentence; every statement traceable to something in the record; names with roles; reads in about 30 seconds.
**Bad output (must never happen):** Leaving out severity; leaving out that no Commander is assigned; a cause nobody recorded; a guess at how many customers are affected; naming a person as the reason for the problem; more than 130 words; a result that differs in structure from run to run.
**Behaviour when information is missing:** Every line is still shown. Empty lines say what is missing. Brand-new incident example:
> **What's wrong:** Payments are failing at checkout (from the description). **How bad:** SEV2 · Major. **Where we are:** Investigating. **Found or tried:** No findings recorded yet. **Who's doing what:** ⚠ No commander. Communications lead: Unassigned. Scribe: Unassigned. **Still open:** No actions yet. **Last update:** No update posted yet. Not known yet: customer impact.

### SK01 Severity advisor (Should)
| Field | Content |
|---|---|
| **Name** | Severity advisor (button: "Suggest severity") |
| **Job** | Suggests a severity from SEV1 to SEV4 with a one-line reason, using the Section 4 definitions. |
| **When it's offered** | Declare form, beside the severity choice. Incident page, beside the customer-impact text; a quiet hint "Impact changed: Suggest severity?" appears after the impact text is edited. It never opens by itself. |
| **What it uses** | Title, description, customer impact, affected systems. On an existing incident also the current severity. |
| **What it gives back** | One suggested level, one reason line, what it relied on, and anything not known. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Advice only. The person's choice stands (SE11). Reason must cite only what is in the incident and the Section 4 wording. Never changes severity by itself. No repeated nagging. |

**Output format:** (a) **Suggested:** colour, level and label, e.g. "SEV2 · Major"; (b) **Why:** one sentence, at most 30 words; (c) **Based on:** the fields read (a short list); (d) **Not known yet:** facts that would change the advice (omitted if none); (e) when a level is already chosen and differs: **Current:** level, plus the line "This is advice only; your choice stands."

> **Suggested:** 🟠 SEV2 · Major
> **Why:** Customers cannot complete payments, an important feature, but nothing recorded says most customers are affected or that the whole service is down.
> **Based on:** title, description, customer impact, systems (Payments, Database/Storage).
> **Not known yet:** how many customers are affected.
> **Current:** 🔴 SEV1 · Critical. This is advice only; your choice stands.

Second example (Search results slow for some users, declared with "some users", "workaround: none stated"): Suggested 🟡 SEV3 · Minor. Why: "Search is slow for some users, which fits limited impact." Not known yet: whether a workaround exists.

**Good looks like:** One level, one reason, matches the Section 4 wording, honest about what is unknown, calm when it disagrees.
**Bad (never):** Picking a level and applying it; several levels at once; a reason that mentions facts not in the incident; telling the Commander they are wrong; showing again after the person kept their choice, unless the impact text has changed again.
**When information is missing:** Title only: "Suggested: SEV3 · Minor. Why: Not enough information to judge; the description and impact are empty. Not known yet: what customers see, how many are affected." (It leans to the lower level and says so; the person decides.)

### SK02 Who to pull in (Should)
| Field | Content |
|---|---|
| **Name** | Who to pull in (button: "Suggest people") |
| **Job** | Shows which owning teams and on-call contacts to involve, and who could fill open Communications lead or Scribe roles. |
| **When it's offered** | Incident page, People section. |
| **What it uses** | Affected systems with owning team and on-call contact; the four incident roles and who holds them; the people list with account roles; who already has actions on this incident. |
| **What it gives back** | Two short lists: teams to involve, and open roles with up to two suggested people each. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Names only people allowed to hold the role (A2). Never assigns anyone. Does not guess who is free or available. Contact details are shown exactly as stored. |

**Output format:** (1) **Teams to involve:** one line per affected system: system, owning team, on-call person, contact detail. (2) **Open roles:** one line per open role (Communications lead, Scribe): up to two names, each with a one-phrase reason taken from the record, then "Availability is not known." (3) **Commander:** one line, only if none is assigned ("No Commander. Any person with the Commander account role can take command."). At most 12 lines.

> **Teams to involve**
> Payments: Payments Team. On call: [name and contact detail as stored for Payments].
> Database/Storage: Platform Team. On call: [name and contact detail as stored for Database/Storage].
> **Open roles:** none; every role has a holder.

Variant (just declared by Meera, nothing assigned): "Scribe: Karan Shah (no role yet on this incident); Arjun Mehta (Commander, no role yet on this incident). Communications lead: Karan Shah (no role yet on this incident). Availability is not known."

**Good looks like:** The sample Payments and Database/Storage owners named correctly; open roles clearly listed; reasons are facts.
**Bad (never):** Suggesting a Viewer for a role; saying someone "is free" or "is the best person"; inventing an on-call name or contact; assigning a role.
**When information is missing:** A system without an on-call contact shows "On-call contact: Not known yet". No open roles: "All roles have a holder."

### SK04 Staffing check (Could)
| Field | Content |
|---|---|
| **Name** | Staffing check |
| **Job** | Nudges when a key role has been empty for a while, or one person holds every role. |
| **When it's offered** | A banner on the incident page for active incidents, shown to Commanders and Responders. |
| **What it uses** | The incident roles, who holds them, and when each gap began. |
| **What it gives back** | A one- or two-sentence nudge with one suggested step. |
| **Who can use it** | Commander, Responder (Viewers do not see the banner). |
| **Rules** | A nudge only; changes nothing. Does not repeat the existing "⚠ Commander needed" banner; if that banner is showing it adds only the other gaps. Blame-free. Dismissible. |

**Output format:** Banner of at most two sentences: what is missing, then the step.
> No Scribe or Communications lead has been assigned for 10 minutes. A Commander can assign them in the People section.

Other: "Priya Nair holds every role on this incident. Consider sharing roles in the People section." (Used only if there are at least two possible holders.)
**Good looks like:** Short, calm, names the gap, links to People section. **Bad (never):** Assigning a role; blaming the Commander; reappearing after Dismiss for the same gap; showing on a Resolved incident.
**When information is missing:** If the time a gap began is unknown, treat it as since declaration.

## 5. User flows
**Flow A, Catch me up (any role).**
1. Open an incident page. 2. Select **Catch me up** at the top. 3. A working indicator shows; the briefing appears in the review panel tagged "Drafted by assistant". 4. Read it. Choose **Copy text**, **Try again** or **Discard**. 5. Nothing is saved and nothing is added to the timeline (a skill-use record is kept).
*Taking command:* after "Take command", the briefing opens once in the panel. Closing it has no side effect.
*Failure:* if the assistant is unavailable, the message in section 7 appears; the incident page is unaffected. *Alternative:* if the incident changes while the panel is open, "Incident has changed since this was drafted: refresh?" appears (SE6).

**Flow B, Suggest severity (Commander or Responder, Declare form).**
1. Fill title, description and systems. 2. Select **Suggest severity**. 3. The panel shows the suggestion. 4. **Use this** sets the severity choice on the form (nothing is submitted); **Edit** lets the person change the level or the reason line first; **Try again** gets another suggestion; **Discard** leaves the form as it was. 5. The person submits the form as normal; the declaration entry is written by the Declare module, and the timeline adds "Meera chose the suggested severity from Severity advisor" only if Use this was selected (section 10).
*On the incident page:* a Commander's **Use this** opens the normal severity change with the level pre-selected; the Commander confirms it there. A Responder sees the advice with the line "Only a Commander can change severity" and **Copy text** instead of Use this.

**Flow C, Suggest people (Commander or Responder).** 1. In People, select **Suggest people**. 2. The panel lists teams and open roles. 3. A Commander selects **Use this** beside a name; the normal role picker opens with that person pre-selected; the Commander confirms. A Responder sees names only, with "Ask a Commander to assign". 4. **Discard** closes the panel.

**Flow D, Staffing banner.** 1. The banner appears. 2. **Open People** scrolls to People; **Dismiss** hides it for that person until the gap changes. 3. Nothing is recorded on the timeline.

## 6. Screens and content
- **Catch me up:** large button at the top of the incident page, beside the severity and status header, visible without scrolling. On a phone it is full width, above the header details.
- **Suggest severity:** small button beside the severity choice on the Declare form; small button beside the impact text on the incident page.
- **Suggest people:** small button in the People section header.
- **Staffing banner:** under the header, above the sections; one line on a phone with the buttons stacked below.
- **Review panel:** opens beside (laptop) or under (phone) the thing it helps; shows the "Drafted by assistant" tag, the result, a help hint, then the choices. For information-only results (SK03, SK02) the choices are **Copy text**, **Try again**, **Discard**; for SK01 on the Declare form: **Use this**, **Edit**, **Try again**, **Discard**.
- **Mobile:** single column, panel is full width, all choices at least thumb-sized, no sideways scrolling.

## 7. Wording
- Buttons: "Catch me up", "Suggest severity", "Suggest people", "Use this", "Edit", "Try again", "Discard", "Copy text" (proposed), "Open People" (proposed), "Dismiss" (proposed).
- Tag: "Drafted by assistant". After a person's change is saved: "assistant-drafted".
- Hints (proposed): Catch me up: "Reads everything recorded on this incident and gives a short briefing. It does not change anything or add facts." Suggest severity: "Reads the title, description, impact and systems. It only advises; you choose." Suggest people: "Reads the affected systems and roles. It does not assign anyone or know who is free."
- Not enough information: "Not known yet", "No findings recorded yet", "No update posted yet", "Unassigned".
- Disagreement line: "This is advice only; your choice stands."
- Changed incident: "Incident has changed since this was drafted: refresh?"
- Unavailable (proposed): "The assistant isn't available right now. You can carry on without it."
- Working (proposed): "Working on it…"
- Not allowed (proposed): "Your role can't use this helper." (only if reached by a direct route)
- Responder on incident page (proposed): "Only a Commander can change severity." / "Ask a Commander to assign."

## 8. Business rules
1. Every skill in this module only suggests; none changes severity, status, roles or any record by itself (G1).
2. Output uses only facts in the incident; unknowns say "Not known yet" (G2).
3. All output shows "Drafted by assistant" until a person accepts it (G3).
4. Every result can be edited (where it is editable text), discarded, or repeated with Try again (G4, SE2).
5. When output is accepted and changes something, the timeline names the person and the skill (G5). Information-only results leave no timeline entry.
6. Viewers can use only SK03 here; SK01, SK02, SK04 are not shown to them and are refused if attempted (G6, SE10).
7. If a skill is slow or unavailable, every manual route (declaring, choosing severity, assigning roles) works as before (G7, SE3).
8. Wording is calm, plain and blame-free; it never says anyone caused a problem (G8).
9. Each skill always uses the same structure as its output format above (G9).
10. Passwords, keys and customer personal details are not repeated in any output; the person is warned if the input contained them (G10).
11. A working indicator is shown from the moment a skill is selected; results should appear fast enough for mid-incident use (G11).
12. Each skill works on every incident and every affected system, from every place it is offered (G12).
13. Catch me up always states the severity and always states when no Commander is assigned.
14. Catch me up is at most 130 words and always has the seven lines in the fixed order.
15. The Severity advisor never re-offers advice the person has discarded or overridden until the impact text changes again (SE11).
16. SK02 only suggests people who are allowed to hold the role: Commander role to Commander accounts only; Communications lead and Scribe to Commanders or Responders (A2).
17. SK04 shows at most one banner per incident per person and does not duplicate "⚠ Commander needed".

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Incident just declared, almost empty | Skill says what is missing and still gives a minimal, honest result | Must |
| SE2 | Output wrong or misleading | Edit, Try again or Discard; nothing applied without confirmation | Must |
| SE3 | Skill slow or unavailable | Friendly message; manual route fully available | Must |
| SE6 | Incident changes while panel is open | "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people use the same skill at once | Each sees their own result; only what is accepted is logged | Should |
| SE8 | Same skill used repeatedly | Allowed; previous result stays until discarded | Should |
| SE10 | Viewer tries SK01, SK02 or SK04 | Not shown; refused if attempted | Must |
| SE11 | Advisor disagrees with the Commander | Advice only; choice stands; no repeated nagging | Must |
| SC1 | Catch me up with no Commander | Line 5 starts "⚠ No commander" (also E3) | Must |
| SC2 | Catch me up on a Resolved incident | Works; "Where we are" says Resolved with resolved time and duration (SE16 spirit) | Should |
| SC3 | Responder uses Suggest severity on incident page | Advice shown; cannot be applied; "Only a Commander can change severity." (new, please confirm) | Must |
| SC4 | One person holds all roles (E34) | Catch me up lists them truthfully; SK04 may nudge | Should |
| SC5 | Description or impact contains a password or personal detail | Warning shown; output leaves it out (G10, SE5) | Should |
| SC6 | Declare form severity left blank | SK01 still works; form value changes only on Use this | Must |

## 10. Timeline entries this module writes
- Catch me up, Suggest people (when only viewed), Staffing check: no timeline entry. A skill-use record (who, which skill, when, which incident, accepted or not) is kept.
- Suggest severity, accepted on the Declare form: the declaration entry is unchanged; one extra entry reads "Meera chose the suggested severity (SEV2) from Severity advisor". (proposed)
- Suggest severity, accepted by a Commander on an incident: the normal entry "SEV3 → SEV2 by Priya", followed by "using Severity advisor". (proposed)
- Suggest people, accepted by a Commander: the normal entry "Karan assigned as Scribe by Priya", followed by "suggested by Suggest people". (proposed)
- Discarded or ignored output: nothing on the timeline; the skill-use record notes "not accepted".

## 11. Connections to other modules
- **Module 06 (Incident Page & People):** hosts Catch me up button, People section and staffing banner; reads roles (FR-17); role assignment stays with Module 06.
- **Module 05 (Declare Incident):** hosts Suggest severity on the form; the form's required rules are unchanged.
- **Module 10 (Status & Severity):** the Commander's severity change is made there; SK01 only pre-selects.
- **Modules 07, 08, 09, 03:** read-only sources for Catch me up (impact, systems, notes, updates, actions, timeline). **Module 01:** severity wording and system contacts. **Module 15:** panel, tag, role gating, fallback, sensitive-information check.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-16-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 (SK03, G6) Given Meera is signed in, When she selects Catch me up on Checkout payments failing, Then a seven-line briefing shows SEV1 · Critical, Identified, who is doing what, 2 open incident actions with the overdue one named, last update 14:32, tagged "Drafted by assistant".
- T2 (SK03, SE10) Given Neha (Viewer), When she opens the same incident, Then Catch me up is shown and works; Suggest severity, Suggest people and the staffing banner are not shown.
- T3 (SK03, SE1) Given a brand-new incident with no Commander, When anyone selects Catch me up, Then it says "⚠ No commander", "No findings recorded yet", "No update posted yet" and invents nothing.
- T4 (SK03) Given Arjun takes command, When the command is taken, Then the briefing opens once; closing it changes nothing.
- T5 (SK01, SE11) Given a Commander has set SEV1, When Suggest severity advises SEV2, Then the panel shows "This is advice only; your choice stands." and the severity stays SEV1 until the Commander uses it.
- T6 (SK01, G1) Given the Declare form, When the person selects Use this, Then only the form's severity field changes; no incident exists until they submit.
- T7 (SK01, SE11) Given the person discarded the advice, When they reopen the page without editing the impact, Then no new advice appears; after the impact is edited the hint appears again.
- T8 (SK01, G6) Given a Responder on the incident page, When they view the advice, Then Use this is not offered and the line "Only a Commander can change severity." appears.
- T9 (SK02) Given Checkout payments failing, When a Commander selects Suggest people, Then Payments Team and Platform Team with their stored on-call contacts are named.
- T10 (SK02, A2) Given a Scribe role is open, When names are suggested, Then no Viewer is named; no one is assigned until the Commander confirms.
- T11 (SK04) Given no Scribe for 10 minutes, When a Responder opens the page, Then the banner names the gap; after Dismiss it does not return for that gap.
- T12 (SE3, G7) Given skills are unavailable, When any button is selected, Then the friendly message shows and declaring, severity change and role assignment still work.
- T13 (SE6) Given the panel is open, When Priya changes status, Then "Incident has changed since this was drafted: refresh?" appears.
- T14 (G10, SE5) Given the description contains a password-like text, When Suggest severity runs, Then a warning appears and the text is not repeated.

## 13. Done when
- [ ] Catch me up on the live SEV1 incident shows status, who's doing what, open actions and last update; Neha (Viewer) can use it.
- [ ] Suggest severity gives a level and a one-line reason; the form value changes only if the person accepts.
- [ ] Suggest people names the Payments/Platform owners.
- [ ] Catch me up on a brand-new, empty incident says what is not known yet.
- [ ] Catch me up always shows severity and "⚠ No commander" when relevant, within about 130 words.
- [ ] The Commander's severity choice stands when the advisor disagrees, with no repeated nagging.
- [ ] Viewers see only Catch me up; Responders cannot apply severity or role advice.
- [ ] With skills unavailable, the incident page and Declare form work as before.

## 14. Not part of this module
- Auto-assigning roles or changing severity.
- Formal commander handover (Section 11); chat; sending anything outside the app.
- Any skill outside this module's four.

## 15. Assumptions and Open points
**Assumptions:** A13 skills are reusable assistant helpers; A14 skills only suggest; A15 Viewers get only Catch me up, Timeline narrative and Leadership summary; A16 first three skills are Draft update, Catch me up, Write-up drafter; A17 skill output stays in the app. Also A1 (any Commander-account user may change severity and roles) and A2 (only Commander accounts hold the Commander role).

**Open points**
None yet. Questions found while writing (all proposed answers are marked above):
1. The sample data does not fix roles, actions or update times for the live incident; the worked examples assume them. Module 01 should confirm.
2. How long is "a while" for the staffing check? Proposed 10 minutes.
3. Information-only results (SK03, SK02) show Copy text instead of Use this and Edit. Module 15 says every output has the four choices; confirm this variation.
4. Should a Responder see severity advice on the incident page, given they cannot change it? Proposed yes, advice only.
5. Should accepted severity or role advice add the extra "using ..." timeline wording? Proposed yes.
