# Task list: Module 17, Skills: Understand What's Broken

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 70 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

All build tasks in section B start as `[!]` because they wait on M17-01. Change them to `[ ]` once M17-01 is ticked.

- [ ] **M17-01** Confirm Module 15 (Skills Framework & Safety) readiness gate has passed. _Refs: G1-G12, SE1-SE4, SE10._ _Done when: every item in Module 15's "Done when" list is ticked and its Status is Done._
- [ ] **M17-02** Confirm Module 05 (Declare Incident) is finished, with description, customer impact and the duplicate warning. _Refs: SK05, SK06, FR-14._ _Done when: a new incident can be declared and the duplicate warning still works._
- [ ] **M17-03** Confirm Module 07 (What's Broken) is finished, with impact field, notes whose originals stay viewable, and the "Don't paste passwords or customer personal data" reminder. _Refs: SK05-SK08, E40._ _Done when: all three show on the live sample incident._
- [ ] **M17-04** Confirm Modules 11, 12 and 03 are finished enough to read: Resolved incidents, finished write-ups and kept originals of edited notes. _Refs: SK06, FR-50._ _Done when: the resolved sample and its write-up can be opened and an edited note shows its original._
- [ ] **M17-05** Confirm the sample data holds what the examples need: the resolved "Search results slow for some users" with a finished write-up (and what it says about cause), the live Checkout incident note and update, two notes with competing theories, and one rough note. _Refs: SPEC Open points 1 and 4._ _Done when: each item exists and the write-up wording is fixed._
- [ ] **M17-06** Confirm decision D1 (edits on a Resolved incident). Default: allowed for notes, updates and actions; status, severity, roles, title and systems stay locked. _Refs: SU5._ _Done when: the answer is noted and decides what Step 8 allows._
- [ ] **M17-07** Confirm decision D5 (who may edit or withdraw). Default: any Commander or Responder. _Refs: SK08, SU1._ _Done when: the answer is noted for Tidy note on existing notes._
- [ ] **M17-08** Confirm decision D2 (withdrawn items with sensitive text). Default: original viewable by Commanders only. _Refs: FR-50, FR-51._ _Done when: the answer is noted and decides who sees "View original" on withdrawn notes._
- [ ] **M17-09** Confirm decision D10 (demo-only switch to turn skills off). Default: yes. _Refs: SE3, G7._ _Done when: the answer is noted and the switch is available for Step 8._
- [ ] **M17-10** Confirm decision D12 (numbers). Default: slow skill message 10 seconds, unavailable 30 seconds. _Refs: G11._ _Done when: the numbers are noted._
- [ ] **M17-11** Raise question: does accepting "Seen this before?" and "Need ideas?" add the text as a note? Proposed: yes; fallback is view-only. _Refs: SPEC Open point 2._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M17-12** Raise question: should "Seen this before?" also search the notes of past incidents, or only titles, descriptions, systems and write-ups? Proposed: all of them. _Refs: SPEC Open point 3._ _Done when: the answer is recorded under Open points in SPEC.md._

## B. Build tasks

### Step 1: Impact statement writer on the Declare form (SK05, Should)
- [!] **M17-13** Add the "Suggest impact" button beside Customer impact on the Declare form, with its help hint. _Refs: SK05, G12._ _Done when: the button shows for Commanders and Responders and does not block submitting._
- [!] **M17-14** Show one customer-point-of-view sentence of at most 25 words, with no system names or causes, and up to three "Not known yet" items. _Refs: SK05, rules 9, 13, G2, G8._ _Done when: "payments erroring" gives a plain sentence and a "Not known yet" list._
- [!] **M17-15** Make Use this fill only the impact field (nothing submitted) and keep Edit, Try again and Discard working. _Refs: SK05, Flow A, G1, G4._ _Done when: the field is unchanged until Use this is selected._

### Step 2: Impact writer on the incident page, with record and gating (SK05, Should)
- [!] **M17-16** Add the same button beside the impact text on the incident page. _Refs: SK05, G12._ _Done when: the button shows on the live sample for Commanders and Responders only._
- [!] **M17-17** Make Use this save as a normal impact edit, with the person and skill name on the timeline. _Refs: SK05, section 10, G5, A12._ _Done when: the timeline shows the impact edit and "Impact statement writer"._
- [!] **M17-18** Show "Impact: Not known yet. Add what you see in the description, then try again." when the description is empty and there is no impact. _Refs: SK05, SE1._ _Done when: no sentence is invented for an empty form._
- [!] **M17-19** Show the changed-incident message when the impact is edited by hand while the panel is open, and replace the new text only after the person confirms. _Refs: SU2, SE6._ _Done when: Use this does not overwrite the hand edit silently._

### Step 3: Quality check, Impact writer
- [!] **M17-20** Run Suggest impact on the live incident, the resolved incident and an empty form, and compare with "Good output looks like". _Refs: SK05 Good output._ _Done when: each sentence is plain, present tense and readable aloud by support staff._
- [!] **M17-21** Check each "Bad output (must never happen)" item is absent. _Refs: SK05 Bad output, G2, G8._ _Done when: no cause, no internal names, no "all customers" claim, no unaffected claim without a record, none over 25 words._

### Step 4: Seen this before? first slice (SK06, Should)
- [!] **M17-22** Add the "Seen this before?" button beside the description on the Declare form and in the What's Broken section. _Refs: SK06, G12._ _Done when: both entry points show it to Commanders and Responders only._
- [!] **M17-23** Search only Resolved incidents (titles, descriptions, systems, notes, write-ups) and show up to three matches, most similar first. _Refs: SK06, rules 12, 16._ _Done when: no active incident ever appears._
- [!] **M17-24** For each match show title with link, severity, date, duration, why similar, what was found, the fix and the lessons in the old words, with "Not stated" for empty fields. _Refs: SK06, SU3, G2._ _Done when: no gap in the old write-up is filled in._
- [!] **M17-25** Show "No similar past incidents" when nothing matches and "Not enough detail to compare yet. Add a description or a system." when input is too thin. _Refs: SK06, SE15, SE1._ _Done when: both messages appear in the right cases._

### Step 5: Seen this before? actions and edge cases (SK06, Should)
- [!] **M17-26** Add "Open that incident" with a way back, keeping any typed text. _Refs: SK06, Flow B._ _Done when: returning from the opened incident restores the form text._
- [!] **M17-27** Make Use this add the matches as a note and Discard add nothing. _Refs: SK06, section 10, G1, G5._ _Done when: the timeline shows "added a note drafted with Similar past incidents" only after Use this._
- [!] **M17-28** List two matches that disagree on cause separately, call neither the answer, and never change severity, systems or status. _Refs: SK06, SU4, SE4, rule 17._ _Done when: two test past incidents are both listed and the incident header is unchanged._

### Step 6: Note tidy-up (SK08, Could)
- [!] **M17-29** Add the "Tidy note" button beside the note box once text exists, under the sensitive-data reminder. _Refs: SK08, E40._ _Done when: the button appears only when the box has text._
- [!] **M17-30** Show "Your note" and "Tidied" together (stacked on a phone), tidied at most 1.5 times the original, with "Changed: wording only." and "This note is already clear." when nothing to do. _Refs: SK08, rule 9._ _Done when: the rough sample note gives a readable version of the right length._
- [!] **M17-31** Make Use this replace the box text and keep the original so the posted note shows "View original". _Refs: SK08, Flow D, rule 15, FR-50, FR-51._ _Done when: the posted note shows the tidied text and the original opens._
- [!] **M17-32** Make Tidy note work on an existing note as an edit ("edited by ... at ..."), with the original still viewable. _Refs: SU1, E15, D5._ _Done when: an edited note keeps both versions._

### Step 7: Investigation prompts, "Need ideas?" (SK07, Could)
- [!] **M17-33** Add the "Need ideas?" button in the What's Broken header with its help hint. _Refs: SK07._ _Done when: the button shows for Commanders and Responders only._
- [!] **M17-34** Show three to five questions of at most 15 words, skipping questions the record already answers, with no causes or fixes. _Refs: SK07, G2._ _Done when: "What changed recently?" is skipped on the Checkout sample because the 14:02 deploy is noted._
- [!] **M17-35** Show competing theories neutrally with one comparison question, and for an empty incident show "No findings recorded yet" plus the three general questions. _Refs: SK07, SE4, SE1, rule 14._ _Done when: no theory is chosen and the empty case shows three general questions._
- [!] **M17-36** Make Use this add the questions as a note "Questions to consider", editable first. _Refs: SK07, Flow C, G5._ _Done when: nothing changes on the incident until Use this and the timeline names the skill._

### Step 8: Gating, fallback, sensitive text, change notice (all four skills)
- [!] **M17-37** Hide all four buttons from Viewers and refuse direct attempts with "This helper is for Commanders and Responders." _Refs: SE10, G6._ _Done when: Neha sees no button and a direct attempt produces nothing._
- [!] **M17-38** With skills off (D10), check notes, impact edits and declaring work as before and the friendly unavailable message shows. _Refs: SE3, G7._ _Done when: every manual route works with skills off._
- [!] **M17-39** Warn about password-like text before use and leave it out of results. _Refs: SE5, G10, SK20._ _Done when: the flagged text is not repeated outside the note._
- [!] **M17-40** Show the changed-incident notice when another person adds to the incident, and limit use on a Resolved incident to where editing is allowed (D1). _Refs: SE6, SU5._ _Done when: the notice shows and locked fields stay locked on the resolved sample._

### Step 9: Demo rehearsal and sign-off
- [!] **M17-41** Run the demo path: "payments erroring" to an impact sentence, a Search incident to its lessons, and a rough note tidied. _Refs: SPEC section 13._ _Done when: all three paths finish without surprises._
- [!] **M17-42** Tick the SPEC "Done when" list using the tasks in section D. _Refs: SPEC section 13._ _Done when: all eight items are ticked or a gap is recorded._

## C. Test tasks

### After Step 1
- [ ] **M17-43** Run T1: Declare form with description "payments erroring", Meera selects Suggest impact. _Refs: T1, SK05, G1._ _Done when: a plain sentence of at most 25 words with "Not known yet" items appears and the field is unchanged until Use this._
- [ ] **M17-44** Run T2: record does not say browsing is fine. _Refs: T2, SK05, G2._ _Done when: the sentence does not claim browsing is unaffected._

### After Step 2
- [ ] **M17-45** Run T14: Use this on the incident page, then save. _Refs: T14, SK05, G5._ _Done when: the timeline shows the impact edit and the skill name._

### After Step 4
- [ ] **M17-46** Run T3: a new incident on the Search system, select Seen this before?. _Refs: T3, SK06._ _Done when: "Search results slow for some users" appears with severity, duration, what was found, fix and lessons, or "Not stated" where empty._
- [ ] **M17-47** Run T4: Seen this before? on Checkout payments failing. _Refs: T4, SK06, SE15._ _Done when: "No similar past incidents" is shown._

### After Step 5
- [ ] **M17-48** Run T5: a match is shown, then Discard. _Refs: T5, SK06, G1._ _Done when: the incident has no new note._

### After Step 6
- [ ] **M17-49** Run T8: tidy a typed rough note and post it. _Refs: T8, SK08, FR-50._ _Done when: the posted note shows the tidied text and "View original" shows the typed text._
- [ ] **M17-50** Run T9: tidy a note containing "maybe". _Refs: T9, SK08, G2._ _Done when: the tidied note still says "may" or "not confirmed"._

### After Step 7
- [ ] **M17-51** Run T6: notes name two theories, use Need ideas?. _Refs: T6, SK07, SE4._ _Done when: both are listed as possibilities and none is chosen._
- [ ] **M17-52** Run T7: Need ideas? on an empty incident. _Refs: T7, SK07, SE1._ _Done when: the three general questions appear with "No findings recorded yet"._

### After Step 8
- [ ] **M17-53** Run T10: Neha (Viewer) opens What's Broken, then tries a direct attempt. _Refs: T10, SE10, G6._ _Done when: none of the four buttons appear and the attempt is refused._
- [ ] **M17-54** Run T11: skills unavailable, use each button. _Refs: T11, SE3, G7._ _Done when: the friendly message appears and notes, impact edits and declaring still work._
- [ ] **M17-55** Run T12: a note with password-like text, select Tidy note. _Refs: T12, SE5, G10._ _Done when: a warning appears before use and the text is not repeated outside the note._
- [ ] **M17-56** Run T13: a panel is open and another person adds a note. _Refs: T13, SE6._ _Done when: "Incident has changed since this was drafted: refresh?" appears._

## D. Wrap-up tasks

### Done-when items
- [ ] **M17-57** Tick: Impact writer turns "payments erroring" into a clear customer-impact sentence for review. _Refs: SPEC 13._ _Done when: T1 passed._
- [ ] **M17-58** Tick: Seen this before? on a search-related incident points to the resolved "Search results slow" incident and its lessons. _Refs: SPEC 13._ _Done when: T3 passed._
- [ ] **M17-59** Tick: Note tidy-up keeps the original viewable. _Refs: SPEC 13._ _Done when: T8 passed._
- [ ] **M17-60** Tick: Nothing changes on the incident until the person accepts. _Refs: SPEC 13._ _Done when: T1, T5 and Discard on each skill leave the incident unchanged._
- [ ] **M17-61** Tick: "No similar past incidents" appears when nothing matches. _Refs: SPEC 13._ _Done when: T4 passed._
- [ ] **M17-62** Tick: Conflicting theories are listed, not resolved. _Refs: SPEC 13._ _Done when: T6 passed._
- [ ] **M17-63** Tick: No result states a cause that nobody recorded. _Refs: SPEC 13._ _Done when: Step 3 quality check and T2, T9 passed._
- [ ] **M17-64** Tick: Viewers see none of these four skills; with skills unavailable, notes, impact and declaring still work. _Refs: SPEC 13._ _Done when: T10 and T11 passed._

### Hand-off checks
- [ ] **M17-65** Check the buttons sit in the Declare form (impact, description) and the What's Broken header and note box. _Refs: PLAN 4, Modules 05, 07._ _Done when: all entry points are present on a phone and a laptop._
- [ ] **M17-66** Check a posted note keeps a saved link to its original text ("View original"). _Refs: PLAN 4, Module 03._ _Done when: the history in Module 03 shows the original._
- [ ] **M17-67** Check the timeline wording for accepted impact edits and notes matches SPEC section 10. _Refs: PLAN 4, G5._ _Done when: all four accepted cases show the person and skill._
- [ ] **M17-68** Check Seen this before? can read finished write-ups and Resolved incidents. _Refs: PLAN 4, Modules 11, 12._ _Done when: the Search sample is found through its write-up._

### Close-out
- [ ] **M17-69** Record any new questions under "Open points" in SPEC.md. _Refs: SPEC 15._ _Done when: every question raised during the build is listed with its answer or "not decided"._
- [ ] **M17-70** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: root CLAUDE.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 12 |
| B. Build tasks | 30 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 14 |
| **Total** | **70** |

**Drop order:** 1) Investigation prompts (SK07, Could), 2) Note tidy-up (SK08, Could), 3) Seen this before? (SK06, Should), 4) Impact statement writer (SK05, Should). Never drop: nothing changes without acceptance, no invented causes, Viewer refusal, and the fallback that keeps impact, notes and declaring working.

**Blocked / waiting:**
- All of section B until M17-01 (Module 15 gate) is ticked.

**Notes:** Skills only suggest; a person confirms. D8 does not apply here because these skills fill a field or note. This module has no Must skills, so the only dedicated quality check is Step 3. Count exceeds the usual range because every PLAN step, test scenario and Done-when item needs its own task.
