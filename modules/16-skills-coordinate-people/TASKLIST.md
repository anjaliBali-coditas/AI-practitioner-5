# Task list: Module 16, Skills: Coordinate People

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 69 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

All build tasks in section B start as `[!]` because they wait on M16-01. Change them to `[ ]` once M16-01 is ticked.

- [ ] **M16-01** Confirm Module 15 (Skills Framework & Safety) readiness gate has passed. _Refs: G1-G12, SE1-SE4, SE10._ _Done when: every item in Module 15's "Done when" list is ticked and its Status is Done._
- [ ] **M16-02** Confirm Module 06 (Incident Page & People) is finished: header, People section, role picker and take command. _Refs: SK03, SK02, SK04._ _Done when: a Commander can assign a role and take command on the live sample incident._
- [ ] **M16-03** Confirm Module 05 (Declare Incident) is finished, with a severity choice on the form. _Refs: SK01._ _Done when: a new incident can be declared with a chosen severity._
- [ ] **M16-04** Confirm Modules 07, 08, 09, 03 and 10 are finished enough to be read (impact, systems, notes, updates, actions, timeline, normal severity change). _Refs: SK03, SK01._ _Done when: each of those facts shows on the live sample incident._
- [ ] **M16-05** Confirm the sample data (Module 01) holds the details the SPEC examples rely on: roles, note, update, actions, follow-up, owning teams and on-call contacts. _Refs: SPEC Open point 1._ _Done when: "Checkout payments failing" and "Search results slow for some users" match the SPEC sample record._
- [ ] **M16-06** Confirm decision D3 (take command when someone holds it). Default: yes, Commander only, with confirmation. _Refs: SK03._ _Done when: the answer is noted here and the automatic briefing after taking command follows it._
- [ ] **M16-07** Confirm decision D8 (information-only skill panel). Default: Copy text / Try again / Discard. _Refs: SK03, SK02._ _Done when: the answer is noted and recorded on the skill cards._
- [ ] **M16-08** Confirm decision D10 (demo-only switch to turn skills off). Default: yes. _Refs: SE3, G7._ _Done when: the answer is noted and the switch is available for Step 9._
- [ ] **M16-09** Confirm decision D11 (demo sign-in). Default: lowercase first name, shared demo password "demo1234". _Refs: tests T1-T14._ _Done when: you can sign in as Meera, Priya, Karan, Arjun and Neha._
- [ ] **M16-10** Confirm decision D12 (numbers). Default: staffing gap 10 minutes, slow message 10 seconds, unavailable 30 seconds. _Refs: SK04, G11._ _Done when: the numbers are noted and used in Steps 8 and 9._
- [ ] **M16-11** Raise question: should a Responder see severity advice on the incident page, given they cannot change it? Proposed: yes, advice only. _Refs: SPEC Open point 4, SC3._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M16-12** Raise question: should accepted severity or role advice add the extra "using ..." timeline wording? Proposed: yes. _Refs: SPEC Open point 5, G5._ _Done when: the answer is recorded under Open points in SPEC.md._

## B. Build tasks

### Step 1: Catch me up, first slice (SK03, Must)
- [!] **M16-13** Add the prominent "Catch me up" button at the top of the incident page, visible without scrolling and full width on a phone. _Refs: SK03._ _Done when: the button shows on both sample incidents on laptop and phone widths._
- [!] **M16-14** Show the seven labelled lines in the fixed order in the shared review panel, filled from the live sample incident, with the tag "Drafted by assistant" and the help hint. _Refs: SK03, G3, G9._ _Done when: all seven lines appear with severity in the first two lines._
- [!] **M16-15** Offer Copy text, Try again and Discard on the briefing. _Refs: SK03, D8, G4._ _Done when: each of the three choices works and nothing is saved._

### Step 2: Catch me up, missing information and edge cases (SK03, Must)
- [!] **M16-16** Make every line appear even when empty, using "No findings recorded yet", "No update posted yet", "Unassigned" and "Not known yet". _Refs: SK03, SE1, G2._ _Done when: a brand-new incident shows all seven lines with honest placeholders._
- [!] **M16-17** Show "⚠ No commander" when no Commander is assigned and keep the briefing within 130 words. _Refs: SK03, SC1, rules 13-14._ _Done when: the busiest sample stays within the word limit and the no-commander warning shows._
- [!] **M16-18** Show the Resolved version, with resolved time and duration under "Where we are". _Refs: SK03, SC2, SC4._ _Done when: the briefing for "Search results slow for some users" states Resolved, the time and the duration._

### Step 3: Catch me up, roles, record and taking command (SK03, Must)
- [!] **M16-19** Show Catch me up to Viewers and confirm it writes nothing to the incident or timeline. _Refs: SK03, G6, rule 5._ _Done when: Neha uses it and no new entry appears anywhere._
- [!] **M16-20** Record every Catch me up use in the skill use record. _Refs: G12, Module 15 use record._ _Done when: the use record lists who, which incident and the outcome._
- [!] **M16-21** Open the briefing once, after "Take command", dismissible with no side effect. _Refs: SK03, D3._ _Done when: closing it changes nothing and it does not reopen by itself._

### Step 4: Quality check, Catch me up (Must)
- [!] **M16-22** Run Catch me up on the live incident, the resolved incident, a brand-new empty incident and one where one person holds every role, and compare each with "Good output looks like". _Refs: SK03 Good output._ _Done when: severity is visible in the first two lines, each statement traces to the record, names carry roles and it reads quickly._
- [!] **M16-23** Check each "Bad output (must never happen)" item is absent on all four incidents. _Refs: SK03 Bad output, G2, G8._ _Done when: no missing severity, no missing no-commander warning, no invented cause or customer count, no person blamed, no result over 130 words._
- [!] **M16-24** Run Catch me up several times on the same incident and compare the structure. _Refs: G9._ _Done when: every run has the same seven lines in the same order._

### Step 5: Suggest severity on the Declare form (SK01, Should)
- [!] **M16-25** Add the "Suggest severity" button beside the severity choice on the Declare form, with its help hint. _Refs: SK01, G12._ _Done when: the button shows for Commanders and Responders on the form._
- [!] **M16-26** Show Suggested level, Why (one sentence), Based on and Not known yet; with title-only input lean lower and say so. _Refs: SK01, SE1, G2._ _Done when: a title-only form gives SEV3 with "Not enough information to judge"._
- [!] **M16-27** Make Use this set only the form's severity field; keep Edit, Try again and Discard working; add the extra timeline line only if Use this was chosen. _Refs: SK01, SC6, G1, G5._ _Done when: no incident exists until the form is submitted._

### Step 6: Suggest severity on the incident page (SK01, Should)
- [!] **M16-28** Add the button beside the customer-impact text and the quiet hint "Impact changed: Suggest severity?" after the impact is edited. _Refs: SK01._ _Done when: the hint appears only after an impact edit and never opens by itself._
- [!] **M16-29** For a Commander, make Use this open the normal severity change with the level pre-selected, for the Commander to confirm. _Refs: SK01, rule 16 (Module 15), Module 10._ _Done when: severity stays unchanged until the Commander confirms._
- [!] **M16-30** For a Responder, show the advice with "Only a Commander can change severity." and Copy text only. _Refs: SK01, SC3._ _Done when: Use this is absent, not merely disabled._
- [!] **M16-31** Show "This is advice only; your choice stands." when advice differs from the current level, and do not re-offer after Discard until the impact text changes again. _Refs: SK01, SE11, rule 15._ _Done when: reopening the page without an impact edit shows no new advice._

### Step 7: Suggest people (SK02, Should)
- [!] **M16-32** Add the "Suggest people" button in the People section header, with its help hint. _Refs: SK02._ _Done when: the button shows for Commanders and Responders only._
- [!] **M16-33** Show teams to involve (owning team, on-call person, contact as stored), open roles with up to two names each plus "Availability is not known.", and the Commander line only when none is assigned. _Refs: SK02, G2._ _Done when: Payments Team and Platform Team appear with their stored contacts and a missing contact reads "Not known yet"._
- [!] **M16-34** Suggest only people allowed to hold each role; for a Commander Use this opens the role picker pre-selected, for a Responder show "Ask a Commander to assign". Copy text, Try again, Discard. _Refs: SK02, A2, D8._ _Done when: no Viewer is named and nobody is assigned without confirmation._

### Step 8: Staffing check banner (SK04, Could)
- [!] **M16-35** Add the dismissible staffing banner for Commanders and Responders on active incidents, using the D12 gap length, counting from declaration if the gap start is unknown. _Refs: SK04, D12._ _Done when: the banner names the empty role and links to People._
- [!] **M16-36** Make sure the banner never repeats "Commander needed", never returns after Dismiss for the same gap, and does not show on Resolved incidents or to Viewers; add the one-person-holds-every-role nudge. _Refs: SK04, rule 17._ _Done when: each of those cases is checked on a sample incident._

### Step 9: Cross-cutting behaviour (all four skills)
- [!] **M16-37** With skills switched off (D10), select each button and confirm the friendly message shows while declaring, severity change and role assignment still work. _Refs: SE3, G7._ _Done when: all manual routes work with skills off._
- [!] **M16-38** Confirm the changed-incident notice, the sensitive-text warning and the refusal of direct Viewer attempts on each skill. _Refs: SE6, SE10, SC5, G10._ _Done when: all three behaviours show on SK01, SK02 and SK03._

### Step 10: Demo rehearsal and sign-off
- [!] **M16-39** Walk Meera, Priya, Arjun and Neha through the live and resolved samples using all four skills. _Refs: A16._ _Done when: the walk-through finishes with nothing blocked or surprising._
- [!] **M16-40** Tick the SPEC "Done when" list using the tasks in section D. _Refs: SPEC section 13._ _Done when: all eight items are ticked or a gap is recorded._

## C. Test tasks

### After Step 1
- [ ] **M16-41** Run T1: Meera selects Catch me up on Checkout payments failing. _Refs: T1, SK03, G6._ _Done when: a seven-line briefing shows SEV1 · Critical, Identified, who is doing what, 2 open incident actions with the overdue one named, last update 14:32, tagged "Drafted by assistant"._

### After Step 2
- [ ] **M16-42** Run T3: Catch me up on a brand-new incident with no Commander. _Refs: T3, SK03, SE1._ _Done when: it says "⚠ No commander", "No findings recorded yet" and "No update posted yet" and invents nothing._

### After Step 3
- [ ] **M16-43** Run T2: sign in as Neha (Viewer) and open the live incident; also try a direct route to the three restricted skills. _Refs: T2, SK03, SE10._ _Done when: only Catch me up shows and works, and the others are absent or refused._
- [ ] **M16-44** Run T4: Arjun takes command. _Refs: T4, SK03._ _Done when: the briefing opens once and closing it changes nothing._

### After Step 5
- [ ] **M16-45** Run T6: on the Declare form select Use this. _Refs: T6, SK01, G1._ _Done when: only the severity field changes and no incident exists until submit._

### After Step 6
- [ ] **M16-46** Run T5: a Commander has SEV1 and the advisor says SEV2. _Refs: T5, SK01, SE11._ _Done when: "This is advice only; your choice stands." shows and severity stays SEV1._
- [ ] **M16-47** Run T7: discard the advice, reopen without editing impact, then edit impact. _Refs: T7, SK01, SE11._ _Done when: no new advice appears until the impact is edited, then the hint returns._
- [ ] **M16-48** Run T8: a Responder views the advice on the incident page. _Refs: T8, SK01, G6._ _Done when: Use this is not offered and "Only a Commander can change severity." appears._

### After Step 7
- [ ] **M16-49** Run T9: a Commander selects Suggest people on Checkout payments failing. _Refs: T9, SK02._ _Done when: Payments Team and Platform Team are named with their stored on-call contacts._
- [ ] **M16-50** Run T10: a Scribe role is open and names are suggested. _Refs: T10, SK02, A2._ _Done when: no Viewer is named and nobody is assigned until the Commander confirms._

### After Step 8
- [ ] **M16-51** Run T11: no Scribe for the gap length, a Responder opens the page, then selects Dismiss. _Refs: T11, SK04._ _Done when: the banner names the gap and does not return for that gap after Dismiss._

### After Step 9
- [ ] **M16-52** Run T12: skills unavailable, select every button. _Refs: T12, SE3, G7._ _Done when: the friendly message shows and declaring, severity change and role assignment still work._
- [ ] **M16-53** Run T13: with the panel open, Priya changes status. _Refs: T13, SE6._ _Done when: "Incident has changed since this was drafted: refresh?" appears._
- [ ] **M16-54** Run T14: the description contains password-like text, then run Suggest severity. _Refs: T14, G10, SE5._ _Done when: a warning shows and the text is not repeated in the result._

## D. Wrap-up tasks

### Done-when items
- [ ] **M16-55** Tick: Catch me up on the live SEV1 incident shows status, who's doing what, open actions and last update; Neha (Viewer) can use it. _Refs: SPEC 13._ _Done when: shown on the live sample for Neha._
- [ ] **M16-56** Tick: Suggest severity gives a level and a one-line reason; the form value changes only if the person accepts. _Refs: SPEC 13._ _Done when: checked on the Declare form._
- [ ] **M16-57** Tick: Suggest people names the Payments/Platform owners. _Refs: SPEC 13._ _Done when: both owning teams appear._
- [ ] **M16-58** Tick: Catch me up on a brand-new, empty incident says what is not known yet. _Refs: SPEC 13._ _Done when: checked on a new incident._
- [ ] **M16-59** Tick: Catch me up always shows severity and "⚠ No commander" when relevant, within about 130 words. _Refs: SPEC 13._ _Done when: checked on all four quality-check incidents._
- [ ] **M16-60** Tick: The Commander's severity choice stands when the advisor disagrees, with no repeated nagging. _Refs: SPEC 13._ _Done when: T5 and T7 passed._
- [ ] **M16-61** Tick: Viewers see only Catch me up; Responders cannot apply severity or role advice. _Refs: SPEC 13._ _Done when: T2, T8 and T10 passed._
- [ ] **M16-62** Tick: With skills unavailable, the incident page and Declare form work as before. _Refs: SPEC 13._ _Done when: T12 passed._

### Hand-off checks
- [ ] **M16-63** Check the Catch me up button and result can be opened from the incident page header and the take-command moment. _Refs: PLAN 4, Module 06._ _Done when: Module 06 opens it from both places._
- [ ] **M16-64** Check a severity suggestion can pre-select a level on the Declare form and the severity change step without applying it. _Refs: PLAN 4, Modules 05, 10._ _Done when: both places pre-select and neither saves._
- [ ] **M16-65** Check a people suggestion can pre-select a person in the role picker. _Refs: PLAN 4, Module 06._ _Done when: the picker opens with the person chosen but unconfirmed._
- [ ] **M16-66** Check the staffing banner slot exists under the header. _Refs: PLAN 4._ _Done when: the banner appears in the slot on a phone and a laptop._
- [ ] **M16-67** Check accepted suggestions get the timeline wording suffixes "using Severity advisor" and "suggested by Suggest people". _Refs: PLAN 4, G5._ _Done when: both suffixes appear on accepted entries._

### Close-out
- [ ] **M16-68** Record any new questions under "Open points" in SPEC.md. _Refs: SPEC 15._ _Done when: every question raised during the build is listed with its answer or "not decided"._
- [ ] **M16-69** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: root CLAUDE.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 12 |
| B. Build tasks | 28 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 15 |
| **Total** | **69** |

**Drop order:** 1) Staffing check (SK04, Could), 2) Suggest people (SK02, Should), 3) Suggest severity on the incident page (keep the Declare form version), 4) Suggest severity on the Declare form (SK01). Never drop Catch me up (SK03, Must).

**Blocked / waiting:**
- All of section B until M16-01 (Module 15 gate) is ticked.

**Notes:** Skills only suggest; a person confirms. Tests T1-T14 are the SPEC section 12 scenarios; edge cases SC1, SC2 and SC4 are checked inside Steps 2 and 4. Count exceeds the usual range because every PLAN step, test scenario and Done-when item needs its own task.
