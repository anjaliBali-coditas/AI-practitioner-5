# Plan: Module 20, Skills: Document What Happened

| | |
|---|---|
| **Phase** | 7 (skills; build after Module 15) |
| **Effort** | M overall (Write-up drafter M; Timeline narrative S; Leadership summary S) |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
When this module is done, a Commander or Responder can press "Draft write-up" and get the write-up form pre-filled from the record, with the root cause left as "Not stated: please complete" unless someone recorded one, and judgement fields marked "Needs your confirmation". Anyone, including a Viewer, can also get a short timeline story and a one-paragraph leadership summary. Nothing is saved or finalised until a person does it.

## 2. Before you start
- [ ] **Module 15 finished:** review panel, tag, role gating, fallback, changed-incident notice, use record, sensitive-information check.
- [ ] **Module 12 finished:** write-up screen with the six-field form, auto facts, Save as Draft, Mark as Final, "Incident still active" notice, and edit logging.
- [ ] **Module 03 finished:** timeline with withdrawn entries marked; local-time display with zone (E19).
- [ ] **Modules 09, 11, 06 available to read:** actions and follow-ups, open-action flag at resolve (E22), incident-page header for the Leadership summary button. Module 19's "Suggest follow-ups" is also offered on the write-up (this module only reads its results).
- [ ] **Sample data (Module 01):** resolved "Search results slow for some users" (three updates, follow-up "Add a warning when search responses get slow", no recorded cause); the live "Checkout payments failing"; test incidents with two competing causes in notes, one withdrawn note, one reopened, one declared moments ago, and one resolved with an open incident action. SPEC Open points 1 and 5.
- [ ] **Decisions open, with defaults:**
  - D7 (conflict on the resolved sample's write-up): default the finished sample write-up has a team-written root cause, while Draft write-up reads only notes and updates, so it still says "Not stated". Drives Steps 1, 3 and 4.
  - D8 (information-only panels): default Copy text, Try again, Discard for SK16 and SK18. The SPEC also lets staff on the write-up screen use Use this to insert into Summary (Open point 2); build Copy text first.
  - D6 (reopen): default reason required; duration from first declared to latest resolved. Used for SD6 and durations (Step 8).
  - D2 (withdrawn sensitive items): default originals viewable by Commanders only; the narrative never quotes withdrawn entries (Step 6).
  - D1 (edits on Resolved): default notes, updates, actions editable; the write-up is always available.
  - D10 (demo switch) and D12 (slow and unavailable messages): defaults as given.

## 3. Build steps
Write-up drafter first, since it is a Must and part of the first three skills; then the two read-only skills.

**Step 1: Draft write-up, first slice (no saving)** (M)
Do: Add "Draft write-up" above the form. It opens the panel with the six fields in form order and markers, tagged "Drafted by assistant", built from the resolved Search sample. Summary is time-ordered facts; Customer impact is the impact text unchanged; Root cause says "Not stated: please complete". Use this is not wired yet.
Uses: SK17 card, Flow A steps 1-3, rule 13.
Check: T1, T2 (form and write-up unchanged while the panel is open).

**Step 2: Use this, replace confirmation and saving trail** (M)
Do: Use this copies the draft only into empty form fields; for a field with text, show "Replace what's there?" with the existing text and replace only on a yes. The person clears markers and uses the normal Save as Draft; the timeline entry names the person and "pre-filled with Draft write-up". Final write-up present: warn first. A saved Draft edited by hand: only empty fields offered.
Uses: Flow A steps 5-8, rule 16, SD2, SD7, section 10.
Check: T6, T7.

**Step 3: Draft write-up, missing information and competing causes** (M)
Do: Handle: no recorded cause; competing causes listed as possibilities with source and time, none chosen; just-declared incident giving a very short result with "Not known yet"; active incident notice "Incident still active"; resolved very quickly without calling it a false alarm; open incident actions at resolve mentioned as a fact under What could be better; withdrawn items not used.
Uses: SE1, SE4, SD1, SD3, SD4, SD5, rules 13, 14, 17, 21.
Check: T3, T4, T8.

**Step 4: Quality check, Write-up drafter (Must)** (M)
Do: Draft on the resolved Search sample, the live Checkout incident, a test incident with two causes, a brand-new incident, and one where a note blames a named person. Compare to "Good output looks like" and "Bad output (must never happen)": every sentence traceable to the record, no cause inferred from timing, no lessons invented, no person named as the reason, no overwriting, no saving or finalising, markers kept, time order. Run repeatedly for the same structure.
Check: T1, T3, T4, T8 and rule 13; every Bad item absent. Fix before moving on.

**Step 5: Gating and fallback for the drafter** (S)
Do: Draft write-up hidden for Viewers and refused if attempted. With skills off (D10), the write-up is completed and saved by hand. Resolved incident keeps it available.
Uses: SE3, SE10, SE16, G6, G7.
Check: T5, T13, T15.

**Step 6: Timeline narrative ("Tell the story")** (S)
Do: Add the button at the top of the Timeline section and on the write-up screen, for all roles. A short story, at most 150 words, oldest first, each sentence opening with a time, ending with the current state, ending with "Times are shown in [zone]." Uses only timeline events; causes told as "The 14:32 update says..."; withdrawn entries left out and counted; copy only; no timeline entry. Declaration-only case: "Nothing else has been recorded yet."
Uses: SK16 card, Flow B, rules 18, 20, SD5; D2, D8.
Check: T9, T10.

**Step 7: Leadership summary** (S)
Do: Add the button in the incident header next to "Catch me up" and on the write-up screen, for all roles. One paragraph of 3 to 5 sentences, at most 90 words, starting with the severity mark and title; impact, duration, cause only if recorded ("The cause has not been recorded."), prevention only from existing follow-ups; unknowns "Not known yet". Copy text; no timeline entry.
Uses: SK18 card, Flow C.
Check: T11, T12.

**Step 8: Cross-cutting and reopened incidents** (S)
Do: Changed-incident notice on all three; two people drafting each get their own, only the saved one logged; sensitive text left out with a warning; reopened incident told as one story with "reopened N times" and duration per D6; confirm Viewers see only Tell the story and Leadership summary.
Uses: SE5, SE6, SE7, SE8, SD6.
Check: T14, T16, T5.

**Step 9: Demo rehearsal and sign-off** (S)
Do: Meera drafts and saves the write-up on the resolved sample; Neha reads the story and summary on the live incident; tick Done-when.

## 4. What this module must expose to others
- A "pre-fill" hand-off into the six write-up fields that respects existing text and markers (Module 12).
- Timeline wording for saved and finalised pre-filled write-ups (Module 03).
- "Tell the story" and "Leadership summary" slots on the timeline section, incident header and write-up screen.
- A way for the Demo and polish phases to find results for the sample incidents.

## 5. Test plan
| After step | Scenarios | Pass means |
|---|---|---|
| 1 | T1, T2 | Six fields shown; nothing saved |
| 2 | T6, T7 | No silent overwrite; timeline names person and skill |
| 3 | T3, T4, T8 | No invented cause; theories listed; minimal draft honest |
| 4 | T1, T3, T4, T8 plus Good/Bad lists | No Bad item on any sample |
| 5 | T5, T13, T15 | Viewer refused; hand-written write-up still works |
| 6 | T9, T10 | Story in time order; withdrawn note not quoted, counted |
| 7 | T11, T12 | One paragraph; cause honest |
| 8 | T14, T16 | Change notice; two drafts independent |

## 6. Risks and watch-outs
- **Resolved sample conflict** (D7). A team-written root cause exists but the draft must read "Not stated". Reduce: use the D7 default and tell the demo presenter why.
- **Inferring a cause from timing ("after the deploy").** Reduce: Step 4 test with the live note; the draft quotes it as a note, never as the cause.
- **Invented lessons in "What went well".** Reduce: only plain facts such as time to first update; always marked "Needs your confirmation".
- **Narrative leaking withdrawn or sensitive text.** Reduce: Step 6 test with a withdrawn note; D2 default.
- **Panel too wide for a phone.** Reduce: check single-column layout with all six fields.
- **Overwriting typed work.** Reduce: test each field both empty and filled.

## 7. Cut line
Drop in this order: 1) Use this inserting the narrative into Summary (keep Copy text), 2) Leadership summary on the write-up screen (keep the header button), 3) Leadership summary (SK18, Should), 4) Timeline narrative (SK16, Should). SK19 is not built. **Never drop:** Write-up drafter (Must) with "Not stated: please complete" for an unrecorded cause, "Needs your confirmation" markers, no silent overwrite, no saving by the skill, and the fallback that keeps the hand-written write-up working.

## 8. Progress tracker
- [ ] Step 1: Draft write-up, first slice
- [ ] Step 2: Use this, replace confirmation and saving trail
- [ ] Step 3: Draft write-up, missing information and competing causes
- [ ] Step 4: Quality check, Write-up drafter
- [ ] Step 5: Gating and fallback for the drafter
- [ ] Step 6: Timeline narrative
- [ ] Step 7: Leadership summary
- [ ] Step 8: Cross-cutting and reopened incidents
- [ ] Step 9: Demo rehearsal and sign-off
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
