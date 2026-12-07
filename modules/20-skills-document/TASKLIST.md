# Task list: Module 20, Skills: Document What Happened

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 75 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

All build tasks in section B start as `[!]` because they wait on M20-01. Change them to `[ ]` once M20-01 is ticked.

- [ ] **M20-01** Confirm Module 15 (Skills Framework & Safety) readiness gate has passed. _Refs: G1-G12, SE1-SE4, SE10._ _Done when: every item in Module 15's "Done when" list is ticked and its Status is Done._
- [ ] **M20-02** Confirm Module 12 (Post-Incident Write-up) is finished: six-field form, auto facts, Save as Draft, Mark as Final, "Incident still active" notice and edit logging. _Refs: SK17, E27, E28._ _Done when: a write-up can be written, saved and marked Final by hand._
- [ ] **M20-03** Confirm Module 03 (Timeline & Audit Trail) is finished, with withdrawn entries marked and local time shown with the zone. _Refs: SK16, E19._ _Done when: a withdrawn entry shows struck through and times show the zone._
- [ ] **M20-04** Confirm Modules 09, 11 and 06 can be read: actions and follow-ups, the open-action flag at resolve, and the incident header (and that Module 19's "Suggest follow-ups" is also offered on the write-up). _Refs: SK17, SK18, E22._ _Done when: each is readable on the sample incidents._
- [ ] **M20-05** Confirm the sample data holds the resolved Search incident (three updates, follow-up "Add a warning when search responses get slow", no recorded cause), the live Checkout incident, and test incidents: two competing causes, one withdrawn note, one reopened, one declared moments ago, one resolved with an open incident action. _Refs: SPEC Open points 1 and 5._ _Done when: every incident exists._
- [ ] **M20-06** Confirm decision D7 (resolved sample write-up). Default: the finished sample write-up has a team-written root cause, while Draft write-up reads only notes and updates and so still says "Not stated". _Refs: SPEC Open point 1, G2._ _Done when: the answer is noted and the demo presenter knows why._
- [ ] **M20-07** Confirm decision D8 (information-only skill panel). Default: Copy text / Try again / Discard for the story and summary; Use this into Summary comes later. _Refs: SK16, SK18._ _Done when: the answer is noted and recorded on the skill cards._
- [ ] **M20-08** Confirm decision D6 (reopen). Default: reason required; duration from first declared to latest resolved. _Refs: SD6._ _Done when: the answer is noted and used in Step 8._
- [ ] **M20-09** Confirm decision D2 (withdrawn items with sensitive text). Default: original viewable by Commanders only; the story never quotes withdrawn entries. _Refs: SD5, SK16._ _Done when: the answer is noted and used in Step 6._
- [ ] **M20-10** Confirm decision D1 (edits on a Resolved incident). Default: notes, updates and actions editable; the write-up always available. _Refs: SE16._ _Done when: the answer is noted._
- [ ] **M20-11** Confirm decision D10 (demo-only switch to turn skills off). Default: yes. _Refs: SE3, G7._ _Done when: the answer is noted and the switch is available for Step 5._
- [ ] **M20-12** Confirm decision D12 (numbers). Default: slow skill message 10 seconds, unavailable 30 seconds. _Refs: G11._ _Done when: the numbers are noted._
- [ ] **M20-13** Confirm decision D11 (demo sign-in). Default: lowercase first name, shared demo password "demo1234". _Refs: tests T1-T16._ _Done when: you can sign in as Meera, Karan, Priya and Neha._
- [ ] **M20-14** Raise question: should Use this on the narrative insert text into an empty Summary for Commanders and Responders on the write-up screen? Proposed: yes. _Refs: SPEC Open point 2, SK16._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M20-15** Raise question: what may "What went well" show when nothing was recorded? Proposed: only plain facts such as time to first update and time to resolve. _Refs: SPEC Open point 3, rule 14._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M20-16** Raise question: are the button label "Tell the story" and the timeline wording for saved pre-filled write-ups acceptable? _Refs: SPEC Open point 4, section 10._ _Done when: the answer is recorded under Open points in SPEC.md._

## B. Build tasks

### Step 1: Draft write-up, first slice (SK17, Must)
- [!] **M20-17** Add the "Draft write-up" button above the write-up form, beside Save as Draft. _Refs: SK17, G12._ _Done when: the button shows for Commanders and Responders on the write-up screen._
- [!] **M20-18** Open the review panel with the six fields in form order, each with its marker, tagged "Drafted by assistant", with the help hint. _Refs: SK17, Flow A steps 1-3, G3, G9._ _Done when: all six fields show on the resolved Search sample._
- [!] **M20-19** Fill Summary as time-ordered facts, Customer impact as the impact text unchanged, and Root cause as "Not stated: please complete" when none is recorded; leave Use this unwired. _Refs: SK17, rule 13, G2._ _Done when: no cause appears and nothing is saved._

### Step 2: Use this, replace confirmation and saving trail (SK17, Must)
- [!] **M20-20** Make Use this copy the draft only into empty form fields. _Refs: SK17, rule 16, G1._ _Done when: fields with typed text are untouched._
- [!] **M20-21** For a field that already has text, show "Replace what's there?" with the existing text and replace only on a yes. _Refs: SK17, rule 16._ _Done when: declining leaves the text exactly as it was._
- [!] **M20-22** Make the normal Save as Draft write a timeline entry naming the person and "pre-filled with Draft write-up", with markers cleared by the person. _Refs: SK17, section 10, G5._ _Done when: the entry shows the person and the skill._
- [!] **M20-23** Warn first when a Final write-up exists, and when a saved Draft was edited by hand offer only empty fields. _Refs: SD2, SD7._ _Done when: nothing is replaced without a yes in either case._

### Step 3: Draft write-up, missing information and competing causes (SK17, Must)
- [!] **M20-24** Handle no recorded cause and competing causes: list possibilities with source and time and choose none. _Refs: SK17, SE4, rule 17._ _Done when: two notes with different causes both appear as possibilities._
- [!] **M20-25** Handle a just-declared incident (very short, mostly "Not known yet"), the "Incident still active" notice, and a very quick resolution without calling it a false alarm. _Refs: SE1, SD1, SD3._ _Done when: each case gives an honest short draft._
- [!] **M20-26** Mention open incident actions at resolve as a fact under What could be better, and do not use withdrawn items. _Refs: SD4, SD5, rule 21._ _Done when: the open-action test incident shows the fact and a withdrawn note is not used._

### Step 4: Quality check, Write-up drafter (Must)
- [!] **M20-27** Draft on the resolved Search sample, the live Checkout incident, the two-cause incident, a brand-new incident and one where a note blames a named person; compare with "Good output looks like". _Refs: SK17 Good output._ _Done when: every sentence traces to the record, blanks are honest, order is by time and tone is calm._
- [!] **M20-28** Check each "Bad output (must never happen)" item is absent on all five incidents. _Refs: SK17 Bad output, G2, G8, G1._ _Done when: no named cause, no invented lessons, no person blamed, no saving or finalising, no overwriting, no missing "Needs your confirmation" marker._
- [!] **M20-29** Check no cause is inferred from timing, and that "after the 14:02 deploy" is quoted as a note, not stated as the cause. _Refs: rule 13._ _Done when: the Checkout draft shows the note with its source and not as a cause._
- [!] **M20-30** Run each draft several times and compare structure. _Refs: G9._ _Done when: every run has the same fields in the same order._

### Step 5: Gating and fallback for the drafter (SK17, Must)
- [!] **M20-31** Hide Draft write-up from Viewers and refuse direct attempts with "This helper is for Commanders and Responders." _Refs: SE10, G6, A15._ _Done when: Neha sees no button and a direct attempt produces nothing._
- [!] **M20-32** With skills off (D10), check the write-up can be completed and saved by hand. _Refs: SE3, G7._ _Done when: Save as Draft and Mark as Final work and the friendly message shows._
- [!] **M20-33** Check Draft write-up stays available on a Resolved incident. _Refs: SE16, rule 19._ _Done when: a Responder can use it on the resolved sample._

### Step 6: Timeline narrative, "Tell the story" (SK16, Should)
- [!] **M20-34** Add "Tell the story" at the top of the Timeline section and on the write-up screen, for all roles. _Refs: SK16, Flow B._ _Done when: Viewers, Responders and Commanders all see it._
- [!] **M20-35** Tell a story of at most 150 words, oldest first, each sentence opening with a time, ending with the current state and "Times are shown in [zone]." _Refs: SK16, rule 18, E19._ _Done when: the Checkout story reads in true time order with the zone shown._
- [!] **M20-36** Use only timeline events, tell causes only as "The 14:32 update says...", leave out withdrawn entries and count them, and for a declaration-only incident say "Nothing else has been recorded yet." _Refs: SK16, rule 20, SD5, D2._ _Done when: a withdrawn note is not quoted and the count shows._
- [!] **M20-37** Offer Copy text, Try again and Discard, and write nothing to the incident or timeline. _Refs: SK16, D8, G1._ _Done when: using it adds no timeline entry._

### Step 7: Leadership summary (SK18, Should)
- [!] **M20-38** Add "Leadership summary" in the incident header next to "Catch me up" and on the write-up screen, for all roles. _Refs: SK18, Flow C._ _Done when: all three roles see it in both places._
- [!] **M20-39** Produce one paragraph of 3 to 5 sentences and at most 90 words, starting with the severity mark and title: impact, duration, cause only if recorded, prevention only from existing follow-ups. _Refs: SK18, G9._ _Done when: the Checkout summary matches the format._
- [!] **M20-40** Show "The cause has not been recorded." and "Not known yet: ..." for unknowns, offer Copy text, and write no timeline entry. _Refs: SK18, G2, D8._ _Done when: the Search sample says the cause has not been recorded._

### Step 8: Cross-cutting and reopened incidents
- [!] **M20-41** Show the changed-incident notice on all three skills, and give each of two people drafting their own draft with only the saved one logged. _Refs: SE6, SE7, SE8._ _Done when: both behaviours show on an active incident._
- [!] **M20-42** Warn about sensitive text and leave it out of outputs. _Refs: SE5, G10._ _Done when: a password-like string in a note is absent from every output._
- [!] **M20-43** Tell a reopened incident as one story with "reopened N times" and the duration per D6. _Refs: SD6, D6._ _Done when: the reopened test incident reads as one story._
- [!] **M20-44** Confirm Viewers see only "Tell the story" and "Leadership summary" on the write-up screen. _Refs: SE10, A15._ _Done when: no Draft write-up or edit controls show for Neha._

### Step 9: Demo rehearsal and sign-off
- [!] **M20-45** Meera drafts and saves the write-up on the resolved sample; Neha reads the story and summary on the live incident; then tick the SPEC "Done when" list using section D. _Refs: SPEC section 13._ _Done when: the walk-through finishes with nothing blocked and all eight items are ticked or a gap is recorded._

## C. Test tasks

### After Step 1
- [ ] **M20-46** Run T1: Meera selects Draft write-up on the resolved Search incident with no recorded cause. _Refs: T1, SK17._ _Done when: Summary, Customer impact, What went well, What could be better and Suggested follow-ups are pre-filled, Root cause says "Not stated: please complete" and judgement fields say "Needs your confirmation"._
- [ ] **M20-47** Run T2: the panel is open and nobody selects Use this. _Refs: T2, SK17, G1._ _Done when: the form and the write-up are unchanged._

### After Step 2
- [ ] **M20-48** Run T6: a Final write-up exists, then use Draft write-up. _Refs: T6, SK17, SD2._ _Done when: a warning shows and nothing is replaced without a yes._
- [ ] **M20-49** Run T7: Meera uses the draft and saves as Draft. _Refs: T7, SK17, G5._ _Done when: the timeline names Meera and Draft write-up._

### After Step 3
- [ ] **M20-50** Run T3: no note or update states a cause. _Refs: T3, SK17, G2._ _Done when: no cause appears anywhere in the draft._
- [ ] **M20-51** Run T4: two notes name different causes. _Refs: T4, SK17, SE4._ _Done when: Root cause lists both as possibilities and picks neither._
- [ ] **M20-52** Run T8: an incident declared minutes ago. _Refs: T8, SK17, SE1._ _Done when: the result is short, honest and shows "Not known yet" in most fields._

### After Step 5
- [ ] **M20-53** Run T5: Neha (Viewer) opens the write-up, then tries a direct attempt. _Refs: T5, SK17, G6._ _Done when: Draft write-up is not shown and the attempt is refused._
- [ ] **M20-54** Run T13: skills unavailable, use each button. _Refs: T13, SE3, G7._ _Done when: the friendly message shows and the write-up can be filled and saved by hand._
- [ ] **M20-55** Run T15: the incident is Resolved and a Responder opens the write-up. _Refs: T15, SE16._ _Done when: Draft write-up, Tell the story and Leadership summary all work._

### After Step 6
- [ ] **M20-56** Run T9: Neha selects Tell the story on Checkout payments failing. _Refs: T9, SK16._ _Done when: a short story in time order appears with the zone shown and nothing is saved or added to the timeline._
- [ ] **M20-57** Run T10: a withdrawn note exists, then tell the story. _Refs: T10, SK16, SD5._ _Done when: the note's text is not used and "1 entry was withdrawn" is noted._

### After Step 7
- [ ] **M20-58** Run T11: Neha selects Leadership summary on Checkout payments failing. _Refs: T11, SK18._ _Done when: one paragraph shows impact, duration, recorded cause and follow-ups, and "Not known yet" for orders affected._
- [ ] **M20-59** Run T12: no cause recorded, then make the summary. _Refs: T12, SK18, G2._ _Done when: it says "The cause has not been recorded."_

### After Step 8
- [ ] **M20-60** Run T14: a panel is open on an active incident and Priya changes severity. _Refs: T14, SE6._ _Done when: "Incident has changed since this was drafted: refresh?" appears._
- [ ] **M20-61** Run T16: Meera and Karan both draft and Karan saves. _Refs: T16, SE7._ _Done when: Meera's draft can still be discarded and only Karan's save is logged._

## D. Wrap-up tasks

### Done-when items
- [ ] **M20-62** Tick: On the resolved sample incident, Draft write-up pre-fills sections; Root cause says "Not stated: please complete" if none was recorded; judgement fields say "Needs your confirmation". _Refs: SPEC 13._ _Done when: T1 passed._
- [ ] **M20-63** Tick: Neha (Viewer) can use Timeline narrative and Leadership summary but not Draft write-up. _Refs: SPEC 13._ _Done when: T5, T9 and T11 passed._
- [ ] **M20-64** Tick: Nothing is saved until the person accepts. _Refs: SPEC 13._ _Done when: T2 passed and the Step 4 quality check found no saving by a skill._
- [ ] **M20-65** Tick: Timeline narrative reads as a short story in time order. _Refs: SPEC 13._ _Done when: T9 passed._
- [ ] **M20-66** Tick: Competing causes are listed, not resolved; no invented lessons. _Refs: SPEC 13._ _Done when: T4 passed and the Step 4 quality check found no invented lesson._
- [ ] **M20-67** Tick: Draft write-up never overwrites existing text without a yes. _Refs: SPEC 13._ _Done when: T6 passed and each field was tested empty and filled._
- [ ] **M20-68** Tick: Write-up and summary skills remain available on a Resolved incident. _Refs: SPEC 13._ _Done when: T15 passed._
- [ ] **M20-69** Tick: With skills unavailable, the write-up can still be completed by hand. _Refs: SPEC 13._ _Done when: T13 passed._

### Hand-off checks
- [ ] **M20-70** Check the pre-fill hand-off into the six write-up fields respects existing text and markers. _Refs: PLAN 4, Module 12._ _Done when: Module 12's form accepts the pre-fill without losing typed text._
- [ ] **M20-71** Check the timeline wording for saved and finalised pre-filled write-ups appears. _Refs: PLAN 4, Module 03, G5._ _Done when: both "saved as Draft" and "marked Final" entries name the skill._
- [ ] **M20-72** Check the "Tell the story" and "Leadership summary" slots exist on the timeline section, incident header and write-up screen. _Refs: PLAN 4._ _Done when: all slots show on a phone and a laptop._
- [ ] **M20-73** Check results for the sample incidents can be found for the demo and polish phases. _Refs: PLAN 4._ _Done when: the demo run-through reaches each sample result._

### Close-out
- [ ] **M20-74** Record any new questions under "Open points" in SPEC.md. _Refs: SPEC 15._ _Done when: every question raised during the build is listed with its answer or "not decided"._
- [ ] **M20-75** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: root CLAUDE.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 16 |
| B. Build tasks | 29 |
| C. Test tasks | 16 |
| D. Wrap-up tasks | 14 |
| **Total** | **75** |

**Drop order:** 1) Use this inserting the narrative into Summary (keep Copy text), 2) Leadership summary on the write-up screen (keep the header button), 3) Leadership summary (SK18, Should), 4) Timeline narrative (SK16, Should). SK19 is not built. Never drop Write-up drafter (SK17, Must) with "Not stated: please complete", "Needs your confirmation" markers, no silent overwrite, no saving by the skill, and the fallback that keeps the hand-written write-up working.

**Blocked / waiting:**
- All of section B until M20-01 (Module 15 gate) is ticked.

**Notes:** Skills only suggest; a person confirms. Write-up drafter is the third of the three priority skills. Count exceeds the usual range because every PLAN step, test scenario and Done-when item needs its own task.
