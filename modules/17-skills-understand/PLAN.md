# Plan: Module 17, Skills: Understand What's Broken

| | |
|---|---|
| **Phase** | 7 (skills; build after Module 15) |
| **Effort** | M overall (Impact writer S; Seen this before? M; Tidy note M; Need ideas? S) |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
When this module is done, a Commander or Responder can turn rough symptoms into a plain customer-impact sentence, see earlier similar resolved incidents with their lessons, tidy a hurried note without losing the original, and get a short list of useful questions. Nothing on the incident changes until a person accepts, no cause is ever stated that nobody recorded, and Viewers see none of it.

## 2. Before you start
- [ ] **Module 15 finished:** review panel, tag, role gating, fallback, changed-incident notice, use record, sensitive-information check.
- [ ] **Module 05 finished:** Declare form with description, customer impact, and the duplicate warning (SK06 complements it, never replaces it).
- [ ] **Module 07 finished:** What's Broken section with impact field, notes (original stays viewable), and the "don't paste passwords" reminder.
- [ ] **Modules 11 and 12 finished enough to read:** Resolved incidents and finished write-ups (SK06 searches them). Module 03 keeps originals of edited notes.
- [ ] **Sample data (Module 01):** the resolved "Search results slow for some users" with a finished write-up; the live "Checkout payments failing" with its note and update. SPEC Open points 1 and 4: confirm what the finished write-up says, including whether a cause is stated. Also create two test notes with competing theories and one rough note ("pymt svc 500s after 14:02 deploy, db migr maybe?? rollback started").
- [ ] **Decisions open, with defaults:**
  - D1 (edits on a Resolved incident): default allowed for notes, updates and actions; status, severity, roles, title, systems stay locked. Decides what Step 8 allows (SU5); impact edits follow Module 11's lock.
  - D5 (who may edit notes): default any Commander or Responder. Affects Tidy note on existing notes (Step 6).
  - D2 (withdrawn items with sensitive text): default originals viewable to Commanders only. Affects what "View original" may show.
  - D8: does not apply here; these skills use Use this and Edit because they fill a field or note.
  - D10 (demo switch) and D12 (slow and unavailable messages): defaults as stated in the shared decisions.

## 3. Build steps
Build one skill at a time and show it before starting the next.

**Step 1: Impact statement writer on the Declare form** (S)
Do: Add "Suggest impact" beside customer impact. Output: one sentence (at most 25 words) and "Not known yet" items, customer point of view, no system names, no causes. Use this fills the field only (not submitted); Edit, Try again, Discard work.
Uses: SK05 card, Flow A, rules 1, 9, 13.
Check: T1 (description "payments erroring"), T2 (no claim that browsing is fine).

**Step 2: Impact writer on the incident page, with record and gating** (S)
Do: Same button beside the impact text on the incident page. Use this saves as a normal impact edit with the skill name on the timeline. Add empty-description wording ("Impact: Not known yet. Add what you see...").
Uses: SK05, section 10, SU2, A12.
Check: T14. Edit the impact by hand while a panel is open and confirm the changed-incident notice (SU2).

**Step 3: Quality check, Impact writer** (S)
Do: Run it on the live incident, the resolved one, and an empty form. Compare to Good/Bad lists: no cause, no internal names, no "all customers" claim, no more than 25 words.
Check: T1, T2, T14; every Bad item absent. (No Must skills in this module; the check still runs because the demo uses it.)

**Step 4: Seen this before? first slice** (M)
Do: Add the button beside the description on Declare and in What's Broken. Search only Resolved incidents (titles, descriptions, systems, notes, write-ups). Show up to three matches: title with a link, severity, date, duration, why similar, what was found, the fix, lessons in the old words, "Not stated" for empty fields. Show "No similar past incidents" or "Not enough detail to compare yet".
Uses: SK06 card, rules 12, 16, SU3, SE15.
Check: T3 (new Search incident finds the Search sample), T4 (Checkout payments failing finds none).

**Step 5: Seen this before? actions and edge cases** (S)
Do: "Open that incident" with a way back and typed text kept. Use this adds the matches as a note ("Karan added a note drafted with Similar past incidents"); Discard adds nothing. Two matches that disagree on cause are listed separately and neither called the answer. Never alters severity, systems or status.
Uses: Flow B, SU4, rule 17, section 10.
Check: T5; SU4 with two test past incidents.

**Step 6: Note tidy-up** (M)
Do: Add "Tidy note" beside the note box once text exists. Show "Your note" and "Tidied" together (stacked on phone). Tidied is at most 1.5 times the length; uncertainty kept; "Changed: wording only." Use this replaces the box text, and the original is saved so the posted note shows "View original". Works on an existing note as an edit (SU1). "This note is already clear." when nothing to do.
Uses: SK08 card, Flow D, rule 15, FR-50, FR-51; D5.
Check: T8, T9 (the word "maybe" stays uncertain), SU1.

**Step 7: Investigation prompts (Need ideas?)** (S)
Do: Button in the What's Broken header. Three to five questions of at most 15 words, skipping what the record already answers. Competing theories in notes produce one comparison question and a neutral list. Empty incident shows "No findings recorded yet" and the three general questions. Use this adds a note "Questions to consider" (editable first).
Uses: SK07 card, Flow C, rule 14, SE4.
Check: T6, T7.

**Step 8: Gating, fallback, sensitive text, change notice** (S)
Do: Viewers see none of the four and direct attempts are refused. With skills off (D10), notes, impact and declaring work as before. Password-like text is warned about and left out. Resolved incident: only where editing is allowed (D1, SU5).
Uses: SE3, SE5, SE6, SE10, G6, G7, G10.
Check: T10, T11, T12, T13.

**Step 9: Demo rehearsal and sign-off** (S)
Do: Run the demo path "payments erroring" to impact sentence; Search incident to lessons; tidy a rough note. Tick Done-when.

## 4. What this module must expose to others
- Buttons slotted into the Declare form (impact, description) and the What's Broken section header and note box.
- A saved link between a posted note and its original text ("View original"), relied on by the Module 03 history.
- Timeline wording for accepted impact edits and notes, as in SPEC section 10.
- Read access to finished write-ups and Resolved incidents for matching.

## 5. Test plan
| After step | Scenarios | Pass means |
|---|---|---|
| 1 | T1, T2 | Plain sentence, field unchanged until Use this |
| 2 | T14 | Timeline names the person and skill |
| 3 | T1, T2, T14 plus Good/Bad lists | No cause, no internal names |
| 4 | T3, T4 | Right match; "No similar past incidents" on payments |
| 5 | T5 | Discard leaves no note |
| 6 | T8, T9 | Original viewable; uncertainty kept |
| 7 | T6, T7 | Theories listed, none chosen; general questions when empty |
| 8 | T10, T11, T12, T13 | Viewer refused; fallback; sensitive text left out; change notice |

## 6. Risks and watch-outs
- **Sample write-up wording unknown** (SPEC Open point 4); the demo needs lessons from it. Reduce: fix the text in Module 01 before Step 4.
- **Matches read as answers.** Reduce: check the "lead, not an answer" wording on every match and that the old fix is never told to be applied.
- **Tidy-up quietly changes certainty.** Reduce: Step 6 test with several "maybe" and "not sure" notes.
- **"Use this" on Seen this before? and Need ideas? adds a note** (SPEC Open point 2). Reduce: confirm with the user; fallback is view-only.
- **Adds a button load to the What's Broken screen under stress.** Reduce: keep buttons small and grouped; check on a phone.

## 7. Cut line
Drop in this order: 1) Investigation prompts (SK07, Could), 2) Note tidy-up (SK08, Could), 3) Seen this before? (SK06, Should), 4) Impact statement writer (SK05, Should). **Never drop:** the rules that nothing changes without acceptance, no invented causes, Viewer refusal, and the fallback that keeps impact, notes and declaring working.

## 8. Progress tracker
- [ ] Step 1: Impact writer on the Declare form
- [ ] Step 2: Impact writer on the incident page
- [ ] Step 3: Quality check, Impact writer
- [ ] Step 4: Seen this before? first slice
- [ ] Step 5: Seen this before? actions and edge cases
- [ ] Step 6: Note tidy-up
- [ ] Step 7: Investigation prompts (Need ideas?)
- [ ] Step 8: Gating, fallback, sensitive text, change notice
- [ ] Step 9: Demo rehearsal and sign-off
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
