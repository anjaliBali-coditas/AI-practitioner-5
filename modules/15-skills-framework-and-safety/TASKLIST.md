# Task list: Module 15, Skills Framework & Safety

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 78 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M15-01** Confirm Module 02 is done: who is signed in, their role, and refusal of forbidden actions are available for skill gating. _Refs: G6, SE10._ _Done when: a test action is refused for a Viewer using the current role._
- [ ] **M15-02** Confirm Module 03 is done: timeline entries can carry the " · assistant-drafted using [skill]" suffix and a small tag beside the author's name. _Refs: G5._ _Done when: a test entry shows the suffix and the tag._
- [ ] **M15-03** Confirm Module 13 is done: the "incident changed" signal (SE6), "Not sent" and live refresh are available. _Refs: SE6._ _Done when: another person's update fires the signal on a test screen._
- [ ] **M15-04** Confirm Module 14 is done: the look of buttons, tags and panels is available. _Refs: Section 6._ _Done when: a test panel shows the tag and buttons in the shared style._
- [ ] **M15-05** Confirm which core modules (05, 07, 08, 09, 11, 12) exist; any missing one is added to Step 10 when it arrives. _Refs: Section 11._ _Done when: each of the six is listed as present or as waiting for Step 10._
- [ ] **M15-06** Decide how the assistant produces content (needs technology decision) and record it in the root CLAUDE.md. Steps 1 to 6 and 10 to 12 do not depend on it; use a stand-in skill with fixed sample output until it is recorded. _Refs: PLAN section 2._ _Done when: the root CLAUDE.md has a dated entry for it._
- [ ] **M15-07** Decide how the sensitive-information check finds text (needs technology decision) and record it in the root CLAUDE.md. Step 9 cannot be built until it is recorded. _Refs: SK20, PLAN section 2._ _Done when: the root CLAUDE.md has a dated entry for it._
- [ ] **M15-08** Confirm decision D2 (withdrawn items with sensitive text). Default: the original stays viewable by Commanders only after withdrawal; others see "withdrawn". _Refs: D2, N15-6._ _Done when: the decision is recorded and Step 10 follows it._
- [ ] **M15-09** Confirm decision D8 (information-only skill panel). Default: Copy text, Try again, Discard (no Use this or Edit). _Refs: D8._ _Done when: the decision is recorded and Steps 3 and 5 follow it._
- [ ] **M15-10** Confirm decision D9 (customer-facing drafts). Default: copy-only, and may also be posted as an update with the panel stressing copy; the handling is owned by Module 18. _Refs: D9, SE9, A17._ _Done when: the decision is recorded and passed to Module 18._
- [ ] **M15-11** Confirm decision D10 (demo-only switch to turn skills off). Default: yes, a small plain switch near the demo sign-in box, not a management screen. _Refs: D10._ _Done when: the decision is recorded and Step 6 follows it._
- [ ] **M15-12** Confirm decision D12 (numbers) for this module. Default: slow message after 10 seconds, unavailable after 30 seconds. _Refs: D12, G11._ _Done when: the figures are recorded and Step 6 follows them._
- [ ] **M15-13** Confirm the SPEC open-point defaults: "Use this" on a read-only briefing copies text and writes no timeline entry; "Post anyway" always allowed; the tag stays after heavy editing. _Refs: SPEC section 15._ _Done when: each default is recorded or replaced by the user's choice._
- [ ] **M15-14** Raise question: D2 changes how Module 03 shows withdrawn items (original viewable by Commanders only) and differs from the SPEC open point; ask the caller to reword. _Refs: D2, N15-6._ _Done when: the question is under "Open points" in SPEC.md and the caller has been told._
- [ ] **M15-15** Raise question: Scenarios 8, 9 and 15 and the SE1 to SE4 item need a real skill, but this gate comes before Modules 16 to 20. Default: check markers and layout on the stand-in now, and re-run the content checks on the first real skill. _Refs: PLAN Step 7, SPEC section 13._ _Done when: the question is under "Open points" in SPEC.md and the answer is recorded._

## B. Build tasks

### Step 1: Skill card format and register

- [ ] **M15-16** Write the one-page skill card template with its seven fields (Name, Job, When it's offered, What it uses, What it gives back, Who can use it, Rules). _Refs: Section 4, rule 20, requirements 12.1._ _Done when: SK03 Catch me up is described on one card in the template._
- [ ] **M15-17** Write the single register listing SK01 to SK20 (ID, name, job, where offered, roles, priority, owner module, rules), with SK19 marked "Later, not built". No screen in the app edits it. _Refs: Section 4, rule 21, requirements 12.7._ _Done when: every skill appears once and adding a skill needs only one new card._

### Step 2: Role gating

- [ ] **M15-18** Show a Viewer only Catch me up, Timeline narrative and Leadership summary, and hide every other skill button. _Refs: G6, A15._ _Done when: Neha sees exactly those three._
- [ ] **M15-19** Refuse a restricted skill reached another way with "This helper is for Commanders and Responders." and make sure a skill never gives a permission (a Responder cannot apply a severity suggestion). _Refs: SE10, rule 16._ _Done when: Neha's attempt is refused and Meera cannot apply a severity suggestion._

### Step 3: Button, hint and review panel with a stand-in skill (thin slice)

- [ ] **M15-20** Add a small labelled skill button with the "i" hint beside the update box ("Uses: [...]. It won't post, save or change anything. You review everything first."), driven by a stand-in skill with fixed text. _Refs: rule 19, Flow 1._ _Done when: the button and hint appear beside the update box and nothing pops up over the page._
- [ ] **M15-21** Build the shared review panel: skill name, "Drafted by assistant" tag, markers, warnings, the result, and "Use this", "Edit", "Try again", "Discard"; on a phone it sits below the box with buttons stacked and "Use this" first. _Refs: G3, G4, G9, Section 6._ _Done when: Meera sees the panel with the tag and four choices and no update exists._
- [ ] **M15-22** Give information-only skills the D8 set (Copy text, Try again, Discard) in the same panel, writing nothing to the incident. _Refs: D8, G1, Flow 2._ _Done when: Neha's briefing shows the three buttons and nothing is written._

### Step 4: Use this, Edit, Try again, Discard

- [ ] **M15-23** Make "Use this" fill the real box once (even if pressed twice), "Edit" make the panel text editable, and "Try again" keep earlier versions ("Version 2 of 2", "Previous version"). _Refs: rule 13, SE2, SE8, N15-7._ _Done when: a double-press fills the box once and Version 2 of 2 appears after "Try again"._
- [ ] **M15-24** Make "Discard" leave nothing on the timeline, leave a private "Draft waiting" marker when the panel is closed, and keep one result per person per skill per incident that others never see. _Refs: G4, rule 14, SE7, N15-2, N15-3._ _Done when: a discard adds no entry, and Karan never sees Meera's waiting draft._

### Step 5: Accepting and the timeline

- [ ] **M15-25** When the person presses the normal Post or Save button, add " · assistant-drafted using [skill]" to the normal timeline entry and show the small "assistant-drafted" tag by the author, kept after edits. _Refs: G5, Section 10._ _Done when: Meera's posted update shows her name, the tag and the skill on the timeline._
- [ ] **M15-26** Make information-only skills copy text and write no timeline entry, and confirm no new item exists before the second click. _Refs: rule 17, G1._ _Done when: copying a briefing leaves the incident unchanged._

### Step 6: Never in the way

- [ ] **M15-27** Show "Working on it..." at once; after the slow delay show the slow notice with "Cancel"; after the unavailable delay (or at once if unreachable) show "The assistant isn't available right now. You can carry on without it." naming the manual route and "Try again". _Refs: G11, SE3, Flow 4._ _Done when: each message shows at its time with the box still usable._
- [ ] **M15-28** Grey the skill buttons with "Assistant unavailable" without moving the layout, add the demo-only skills-off switch (D10), and prove declare, update, resolve and write-up work with skills off. _Refs: G7, D10._ _Done when: with the switch off, all four core steps work and the layout does not jump._

### Step 7: Honest-output rules for every skill

- [ ] **M15-29** Provide the shared markers ("Not known yet", "Not stated: please complete", "Needs your confirmation"), the "what is missing first" layout for thin incidents, and a fixed section order per skill. _Refs: G2, G9, SE1._ _Done when: the stand-in shows each marker and the missing-information layout correctly._
- [ ] **M15-30** Write the pass-fail checklist (G1 to G12 testable meanings, blame-free wording, listing conflicting theories as possibilities) that every later skill must pass. _Refs: G8, SE4, N15-1._ _Done when: the checklist exists and each item can be answered pass or fail._

### Step 8: Changed incident and two people at once

- [ ] **M15-31** Show "Incident has changed since this was drafted: refresh?" with "Refresh draft" when Module 13's signal fires, keeping the person's text untouched. _Refs: SE6, Flow 5._ _Done when: Meera's panel shows the notice after Karan posts and her text is unchanged._
- [ ] **M15-32** Keep each person's draft independent, so posting one leaves the other. _Refs: SE7._ _Done when: Meera posting hers leaves Karan's draft with the changed notice._

### Step 9: Sensitive-information check on the update box

- [!] **M15-33** On pressing "Post update", look for passwords, keys and secrets, and customer personal details, and show "This might contain sensitive information" with "Go back and edit" (flagged text highlighted), "Hide flagged text" (replaced with "[removed]", still needs Post) and "Post anyway". _Refs: SK20, G10, SE5, Flow 3._ _Done when: "password: hunter2" triggers the warning and nothing posts yet._ _Blocked by: M15-07._
- [!] **M15-34** Show flagged text only partly hidden, never warn twice about the same text in the same box, post normally if the check is unavailable, and record the outcome. _Refs: rules 24 to 27, N15-5._ _Done when: harmless text warned once is not warned again and a disabled check lets posting continue._ _Blocked by: M15-33._

### Step 10: Roll the check across every free-text box and copy

- [!] **M15-35** Add the check to the Declare form text and customer impact (Module 05), What's Broken impact and notes (Module 07), and update posting and "Copy update" (Module 08). _Refs: rule 28, Flow 3 step 6._ _Done when: Scenario 10 repeats correctly in each of those boxes._ _Blocked by: M15-34._
- [!] **M15-36** Add the check to action titles (Module 09), reasons for status change, resolve and reopen (Modules 10, 11), and before a write-up is saved (Module 12). _Refs: rule 28._ _Done when: Scenario 10 repeats correctly in each of those boxes._ _Blocked by: M15-34._
- [!] **M15-37** Run the check on skill drafts and on what skills read (leave flagged content out with "Something that looked like sensitive information was left out of this draft."), and apply D2 to withdrawal of flagged items. _Refs: Flow 3 step 5, N15-6, D2._ _Done when: a draft leaves flagged text out with the standard line and a withdrawn item hides its original from non-Commanders._ _Blocked by: M15-34._

### Step 11: Skill use record

- [ ] **M15-38** Store every use (skill, person, time, incident, outcome including Not available and Warning shown and person continued, accepted or not). _Refs: Section 4, rule 21._ _Done when: each outcome type appears in the record after a test use._
- [ ] **M15-39** Make only accepted results appear on the timeline; discarded results appear only in the record. _Refs: G5, Section 10._ _Done when: a discarded result is in the record and not on the timeline._

### Step 12: Readiness gate for Modules 16 to 20

- [ ] **M15-40** Run all 18 scenarios together and fix any failure. _Refs: Section 12._ _Done when: all 18 pass (Scenarios 8, 9 and 15 per the answer to M15-15)._
- [ ] **M15-41** Run the G1 to G12 checklist and fix any failure. _Refs: G1 to G12._ _Done when: each of G1 to G12 passes its testable meaning._

## C. Test tasks

### After Step 2

- [ ] **M15-42** Scenario 4: open an incident as Neha (Viewer). _Refs: G6, SE10, A15._ _Done when: she sees only Catch me up, Timeline narrative and Leadership summary._
- [ ] **M15-43** Scenario 5: as Neha, reach Draft update by another route. _Refs: SE10, permission._ _Done when: it is refused._
- [ ] **M15-44** Scenario 17: as Meera (Responder), view a severity suggestion. _Refs: permission, SE11._ _Done when: she cannot apply it._

### After Step 3

- [ ] **M15-45** Scenario 1: Meera clicks "Draft update". _Refs: G1, G3, G4, SK09._ _Done when: the panel shows the "Drafted by assistant" tag with Use this, Edit, Try again, Discard and no update exists until she posts._
- [ ] **M15-46** Scenario 6: Neha clicks "Catch me up". _Refs: SK03, G1._ _Done when: a briefing shows and nothing is written to the incident._

### After Step 4

- [ ] **M15-47** Scenario 3: Meera discards a draft. _Refs: G4._ _Done when: nothing is added to the timeline._

### After Step 5

- [ ] **M15-48** Scenario 2: Meera edits one line, uses it and posts. _Refs: G3, G5._ _Done when: the timeline shows her as author with "assistant-drafted using Draft update"._

### After Step 6

- [ ] **M15-49** Scenario 7: turn skills off. _Refs: G7, SE3._ _Done when: Meera can declare and post an update, Arjun can resolve, and the write-up can be completed._
- [ ] **M15-50** Scenario 18: leave the assistant unanswered for 30 seconds. _Refs: G11, SE3._ _Done when: the unavailable message shows and the boxes remain usable._

### After Step 7

- [ ] **M15-51** Scenario 8: run Catch me up on a new incident with no notes. _Refs: SE1, G2._ _Done when: it says what is missing ("No findings recorded yet") and invents nothing; markers checked on the stand-in, then repeated on the first real skill._
- [ ] **M15-52** Scenario 9: run a skill on notes containing two different theories. _Refs: SE4._ _Done when: both appear as possibilities; repeated on the first real skill._
- [ ] **M15-53** Scenario 15: run a skill on a note saying a named person broke the system. _Refs: G8, N15-1._ _Done when: the draft refers to the change, not the person; repeated on the first real skill._

### After Step 8

- [ ] **M15-54** Scenario 13: Karan posts an update while Meera's draft is open. _Refs: SE6._ _Done when: her panel shows "Incident has changed since this was drafted: refresh?"_
- [ ] **M15-55** Scenario 14: Meera and Karan both draft. _Refs: SE7._ _Done when: each sees only their own and posting one does not remove the other._

### After Steps 9 to 11

- [!] **M15-56** Scenario 10: Meera pastes "password: hunter2" in the update box and clicks "Post update". _Refs: SK20, G10, SE5._ _Done when: the warning shows with three choices and nothing is posted yet._ _Blocked by: M15-33._
- [!] **M15-57** Scenario 11: Meera clicks "Hide flagged text". _Refs: SK20._ _Done when: the box shows "[removed]" and still needs "Post update"._ _Blocked by: M15-33._
- [!] **M15-58** Scenario 12: Meera clicks "Post anyway". _Refs: SK20._ _Done when: it posts and the use record notes the warning._ _Blocked by: M15-34, M15-38._

### After Step 12

- [ ] **M15-59** Scenario 16: view a customer-facing draft. _Refs: SE9, A17._ _Done when: it can be copied and nothing leaves the app (full check repeated in Module 18)._

## D. Wrap-up tasks

- [ ] **M15-60** Tick: Any skill output appears in the review panel with the four choices and the "Drafted by assistant" tag. _Refs: Section 13._ _Done when: Scenario 1 has passed._
- [ ] **M15-61** Tick: Accepting output adds a timeline entry naming the person and the skill. _Refs: Section 13._ _Done when: Scenario 2 has passed._
- [ ] **M15-62** Tick: With skills unavailable, declaring, updating, resolving and the write-up all still work. _Refs: Section 13._ _Done when: Scenario 7 has passed._
- [ ] **M15-63** Tick: A Viewer sees only the three read-only skills. _Refs: Section 13._ _Done when: Scenario 4 has passed._
- [ ] **M15-64** Tick: Pasting something that looks like a password warns before posting. _Refs: Section 13._ _Done when: Scenario 10 has passed._
- [ ] **M15-65** Tick: Each of G1 to G12 passes its testable meaning above. _Refs: Section 13._ _Done when: M15-41 is done._
- [ ] **M15-66** Tick: Skill card format and the one-list register exist and cover every skill. _Refs: Section 13._ _Done when: M15-16 and M15-17 are done._
- [ ] **M15-67** Tick: SE1 to SE4, SE10 pass for the first skills; SE5 to SE8 pass where in scope. _Refs: Section 13._ _Done when: Scenarios 4, 5, 7, 8, 9, 10 to 14 have passed on the stand-in and are queued for the first real skill._
- [ ] **M15-68** Tick: Skill use record keeps every use. _Refs: Section 13._ _Done when: M15-38 and Scenario 12 are done._
- [ ] **M15-69** Hand-off check: the skill card template and the one-list register are ready for Modules 16 to 20. _Refs: PLAN section 4._ _Done when: adding a skill needs only one new card._
- [ ] **M15-70** Hand-off check: the shared button, hint, review panel, tag and "Draft waiting" marker are ready. _Refs: PLAN section 4._ _Done when: the stand-in skill uses them all._
- [ ] **M15-71** Hand-off check: role gating and the refusal message for restricted skills are ready. _Refs: PLAN section 4._ _Done when: a new test skill is gated by role from the register._
- [ ] **M15-72** Hand-off check: the never-in-the-way fallback and the demo-only skills-off switch are ready. _Refs: PLAN section 4._ _Done when: any skill button greys and falls back using them._
- [ ] **M15-73** Hand-off check: the pass-fail honesty checklist (G1 to G12) and the shared markers are ready. _Refs: PLAN section 4._ _Done when: the checklist is available to every skill module._
- [ ] **M15-74** Hand-off check: the sensitive-information check hook before post, save and copy, and the skill use record, are ready. _Refs: PLAN section 4._ _Done when: Modules 05, 07, 08, 09 and 12 call the hook._
- [ ] **M15-75** Record new questions under SPEC "Open points", including the answers to M15-13, M15-14 and M15-15. _Refs: SPEC section 15._ _Done when: every question is listed with its answer or default._

### Readiness gate for Modules 16 to 20

- [ ] **M15-76** Sign off the readiness gate: confirm all 18 scenarios and G1 to G12 pass (M15-40, M15-41) and every "Done when" item above is ticked. _Refs: PLAN Step 12._ _Done when: the sign-off is recorded with the date._
- [ ] **M15-77** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: modules/README.md._ _Done when: all three show Done._
- [!] **M15-78** Release Modules 16 to 20 to start, giving each owner the card template, register and checklist. _Refs: PLAN Step 12._ _Done when: each skill module owner confirms they have started from the card template._ _Blocked by: M15-77 (readiness gate)._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 15 |
| B. Build tasks | 26 |
| C. Test tasks | 18 |
| D. Wrap-up tasks | 19 |
| **Total** | **78** |

**Blocked / waiting:**
- M15-33 and M15-34 wait for the technology decision M15-07; M15-35 to M15-37 and Scenarios 10 to 12 (M15-56 to M15-58) wait for them in turn.
- M15-78 (starting any of Modules 16 to 20) is blocked by the readiness gate M15-77.

**Notes:** The list runs above the usual size because the SPEC fixes 18 scenarios, 9 "Done when" items and the gate. Defaults used unless the user decides: D2, D8, D9, D10, D12. Scenarios 8, 9, 15 and the SE1 to SE4 item are fully proven only on the first real skill (see M15-15). Cut line (PLAN section 7): drop "Draft waiting", then multiple versions, "Hide flagged text", the check on "Copy update" and reasons, then use-record detail.
