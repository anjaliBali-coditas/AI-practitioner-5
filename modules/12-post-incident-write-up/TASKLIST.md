# Task list: Module 12, Post-Incident Write-up

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 60 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M12-01** Confirm Module 03 is done: timeline entries and the full timeline with its order toggle are available. _Refs: FR-35 to FR-37._ _Done when: the live incident's timeline shows with the order toggle._
- [ ] **M12-02** Confirm Module 09 is done: follow-up actions exist and the "add action" form can be fixed to Type Follow-up. _Refs: Flow 5, A7._ _Done when: a follow-up can be added to the resolved sample._
- [ ] **M12-03** Confirm Module 11 is done: resolved time, duration, reopen count, the frozen list of open actions at resolve, and the write-up prompt are available. _Refs: E22, Section 11._ _Done when: all four facts can be read for a resolved incident._
- [ ] **M12-04** Confirm Module 10 is done: highest severity reached is available. _Refs: E10._ _Done when: a test incident that went SEV3 to SEV1 to SEV2 reports SEV1 as highest._
- [ ] **M12-05** Confirm the Module 13 and 14 building blocks exist: "Not sent", live refresh, counters, status tags and empty-state patterns. _Refs: Section 11._ _Done when: each pattern can be seen on a test screen._
- [!] **M12-06** Confirm Module 15's review panel exists before the skill buttons are wired (Step 9); until then leave the spot empty. _Refs: Section 11._ _Done when: the panel opens for a stand-in skill._ _Blocked by: Module 15._
- [ ] **M12-07** Confirm decision D7 (sample write-up vs the demo). Default: the finished sample write-up has a team-written root cause, and the "Draft write-up" helper reads only notes and updates (so it says "Not stated: please complete"). _Refs: D7._ _Done when: the decision is recorded and Step 1's sample content follows it._
- [ ] **M12-08** Confirm decision D1 for this module. Default: no change here, because the write-up is always editable by Commander and Responder whatever D1 decides. _Refs: D1, A7._ _Done when: the decision is noted as having no effect on this module._
- [ ] **M12-09** Confirm decision D8 (information-only skill panel). Default: Copy text, Try again, Discard; it affects Step 9 only. _Refs: D8._ _Done when: the decision is recorded for Step 9._
- [ ] **M12-10** Confirm the SPEC open points on Final. Default: Final needs a Summary and Root cause ("Not known yet" is acceptable); Final needs a Resolved incident; Final never returns to Draft; earlier text stays viewable; "people involved" means anyone who held a role or posted an update, note or action; 10 minutes for the false-alarm hint. _Refs: SPEC section 15._ _Done when: each default is recorded or replaced by the user's choice._
- [ ] **M12-11** Prepare the sample data: the resolved "Search results slow for some users" with its finished write-up and one follow-up, and a test incident whose severity went SEV3 to SEV1 to SEV2. _Refs: Scenarios 1, 7, 8._ _Done when: both incidents open with the expected data._
- [ ] **M12-12** Raise question: Module 15 is built after this module, so Step 9's skill wiring cannot finish before it. Default: set this module Done without the wiring (cut line) and finish Step 9 when Module 15 arrives. _Refs: PLAN section 7._ _Done when: the question is under "Open points" in SPEC.md and the answer is recorded._

## B. Build tasks

### Step 1: Read-only write-up with facts (thin slice)

- [ ] **M12-13** Add the Write-up section to the incident page with the facts panel (declared time, resolved time, duration, reopened N times, current and highest severity, systems with owning team, people involved, update count, urgent actions open at resolve), computed from the record each time and live. _Refs: FR-45, FR-47, E10, rule 1._ _Done when: the resolved sample shows every fact correctly (duration about 45 minutes)._
- [ ] **M12-14** Show the full timeline with the usual order toggle and the finished sample write-up as plain text with no edit controls for a Viewer. _Refs: rule 14, D7._ _Done when: Neha sees the finished write-up and the timeline with no controls._

### Step 2: Active-incident view

- [ ] **M12-15** On an unresolved incident show "Incident still active. This write-up may change as things develop.", "Not resolved yet" and "Running: [time]". _Refs: E27, Flow 1._ _Done when: the live "Checkout payments failing" write-up shows all three._
- [ ] **M12-16** Handle an incident with no updates or notes (facts correct, "Updates: 0", "Write-up not started.") and keep facts live. _Refs: N12-6, Section 6._ _Done when: a new incident shows correct facts and the empty wording._

### Step 3: Form and Save draft

- [ ] **M12-17** For Commanders and Responders add the five fields (Summary, Root cause, Customer impact, What went well, What could be better) with labels, placeholders, counters, over-limit blocking that keeps the text, and "Don't paste passwords or customer personal data". _Refs: FR-46, N12-3._ _Done when: over-limit text blocks saving, nothing is lost, and the reminder shows._
- [ ] **M12-18** Pre-fill Customer impact once from the incident on first open; make "Save draft" set status to Draft, show "Draft saved.", write "Write-up saved as Draft by [name]." and allow blank fields. _Refs: FR-48, rules 4, 8._ _Done when: Meera saves a Draft and the status and timeline show it._

### Step 4: Mark as final

- [ ] **M12-19** Enable "Mark as final" only when the incident is Resolved, with the hint "Available once the incident is resolved." otherwise. _Refs: Flow 3, rule 3._ _Done when: the button is disabled on the live incident and enabled on a resolved one._
- [ ] **M12-20** Refuse a blank Summary or Root cause with the plain messages (status stays Draft); otherwise set Final, show "Finalised by [name] at [time].", and write "Write-up marked as Final by [name]."; the app never fills Root cause. _Refs: rules 5, 6._ _Done when: a blank Root cause is refused and a complete write-up becomes Final._

### Step 5: Edit a Final write-up with history

- [ ] **M12-21** Make "Save changes" keep status Final, add an edit-history line (who, when) and write "Write-up edited by [name] after it was marked Final." _Refs: E28, rule 7._ _Done when: Meera's edit shows her name and time in the history and on the timeline._
- [ ] **M12-22** Keep previous text viewable from the edit history and never delete earlier text. _Refs: FR-48, SPEC section 15._ _Done when: the earlier root cause text can be opened from the history._

### Step 6: Flags and notices

- [ ] **M12-23** List the urgent actions still open at resolve (read from Module 11, never recomputed) with "N urgent actions were still open when this incident was resolved.", kept even if later completed. _Refs: E22, rule 9._ _Done when: the flagged action stays listed after it is completed._
- [ ] **M12-24** Show "Incident reopened since this write-up was finalised" while keeping Final status, show the false-alarm hint for resolves under 10 minutes, and show highest severity separately from current. _Refs: E25, E29, E10, N12-2, rules 2 and 12._ _Done when: the notice, the hint and "SEV2 current, SEV1 highest" each show in their test case._

### Step 7: Follow-up section

- [ ] **M12-25** List all follow-ups (title, owner, priority, due, status), always including open ones, with "No follow-ups yet. Add things that would help prevent a repeat." when none. _Refs: Flow 5, rule 10._ _Done when: the sample's open follow-up is listed._
- [ ] **M12-26** Make "Add follow-up" open the normal action form fixed to Follow-up, with new ones appearing here and in Actions at once. _Refs: A7, FR-46._ _Done when: Meera adds a follow-up and sees it in both places._

### Step 8: Role protection and concurrency

- [ ] **M12-27** Give Viewers plain text and no controls, and refuse any save attempt with "You can read this write-up but not change it." _Refs: Flow 6, rule 11, N12-4._ _Done when: a Viewer's save by any route is refused with that message._
- [ ] **M12-28** Make two saves at once keep the last save and log both, never overwrite a person's own typing with live updates, show "Not sent" with the text kept on failure, and show an "Updated by [name]" notice above the form. _Refs: N12-1, E8, Module 13._ _Done when: Priya's and Meera's saves are both logged and typing is untouched during a live change._

### Step 9: Hosting places for skills

- [ ] **M12-29** Add the skill button row (Draft write-up, Timeline narrative, Leadership summary, Suggest follow-ups), limited by role and greyed with "Assistant unavailable" when skills are off, with the spot left empty of wiring. _Refs: Section 6, G7._ _Done when: Viewers see only Timeline narrative and Leadership summary and the form works with the row greyed._
- [!] **M12-30** Wire the row to Module 15's review panel (accepted content only fills the form, with "Needs your confirmation"), hook the pre-save sensitive-information check, and add the " (assistant-drafted using ...)" suffix to write-up timeline entries. _Refs: N12-5, Section 10, D8._ _Done when: a stand-in result fills the form only after "Use this" and nothing is saved until "Save draft"._ _Blocked by: M12-06._

### Step 10: Print view (Could)

- [ ] **M12-31** Build a clean page with facts, written sections, follow-ups and timeline, labelled Draft or Final, with no buttons or skills. _Refs: FR-49, Flow 7._ _Done when: the page shows only content and the correct label._
- [ ] **M12-32** Add the "Print view" button for all roles and check it as a Viewer. _Refs: Section 3._ _Done when: Neha opens Print view and nothing interactive shows._

### Step 11: Full pass

- [ ] **M12-33** Run all 13 scenarios on the sample incidents, including a phone-sized window. _Refs: Section 12._ _Done when: all scenarios in section C pass._
- [ ] **M12-34** Check against demo steps 12 and 14 and every SPEC "Done when" item. _Refs: Section 13._ _Done when: section D items can be ticked._

## C. Test tasks

### After Step 1

- [ ] **M12-35** Scenario 1: as Neha, open the write-up of "Search results slow for some users". _Refs: FR-45, FR-47, permission, E32._ _Done when: she sees declared and resolved times, about 45 minutes, SEV3, highest severity, systems, people, update count, full timeline and the finished write-up with no edit controls._

### After Step 2

- [ ] **M12-36** Scenario 5: as Karan, open the write-up of "Checkout payments failing" (re-check after Step 4). _Refs: FR-45, E27._ _Done when: "Incident still active" shows and "Mark as final" is unavailable._

### After Step 3

- [ ] **M12-37** Scenario 2: as Meera, open the write-up of a resolved incident, type a Summary and click "Save draft". _Refs: FR-48._ _Done when: status is Draft and the timeline shows it._

### After Step 4

- [ ] **M12-38** Scenario 4: with Root cause blank, click "Mark as final". _Refs: FR-46, rule 6._ _Done when: Meera is asked to complete it and status stays Draft._

### After Step 5

- [ ] **M12-39** Scenario 3: from a Draft, Meera clicks "Mark as final", then edits Root cause and saves. _Refs: FR-48, E28._ _Done when: status is Final and the edit history shows her name and time._

### After Step 6

- [ ] **M12-40** Scenario 6: view the write-up of an incident resolved with one incident action open. _Refs: E22._ _Done when: the action is listed as still open at resolve time._
- [ ] **M12-41** Scenario 8: view an incident whose severity went SEV3 to SEV1 to SEV2. _Refs: FR-47, E10._ _Done when: the facts show SEV2 current and SEV1 as highest reached._
- [ ] **M12-42** Scenario 11: view an incident resolved in 4 minutes. _Refs: E29._ _Done when: the false-alarm hint shows and "False alarm" can be typed in the summary._
- [ ] **M12-43** Scenario 13: reopen an incident after Final. _Refs: E25._ _Done when: the reopened notice shows._

### After Step 7

- [ ] **M12-44** Scenario 7: with one follow-up open, view the write-up and have Meera add another. _Refs: FR-46, A7._ _Done when: the open follow-up is listed and the new one appears._

### After Step 8

- [ ] **M12-45** Scenario 9: as a Viewer, try to save the write-up through any route. _Refs: FR-4, permission._ _Done when: every attempt is refused._
- [ ] **M12-46** Scenario 10: Priya and Meera save the same field together. _Refs: E8._ _Done when: the later save is shown and both are logged._

### After Step 9

- [ ] **M12-47** Scenario 12: turn skills off and complete the write-up end to end. _Refs: G7._ _Done when: the form works fully with the skill row greyed._

## D. Wrap-up tasks

- [ ] **M12-48** Tick: Resolved sample incident shows all auto facts correctly. _Refs: Section 13._ _Done when: Scenario 1 has passed._
- [ ] **M12-49** Tick: A Responder saves a Draft, then marks Final; editing afterwards is logged. _Refs: Section 13._ _Done when: Scenarios 2 and 3 have passed._
- [ ] **M12-50** Tick: Open follow-ups appear in the Follow-up section; open incident actions at resolve are flagged. _Refs: Section 13._ _Done when: Scenarios 6 and 7 have passed._
- [ ] **M12-51** Tick: Viewer can read but not edit. _Refs: Section 13._ _Done when: Scenarios 1 and 9 have passed._
- [ ] **M12-52** Tick: An unresolved incident shows the "incident still active" notice. _Refs: Section 13._ _Done when: Scenario 5 has passed._
- [ ] **M12-53** Tick: Customer impact is pre-filled and editable. _Refs: Section 13._ _Done when: a first-time open shows the incident's impact text and it can be edited without changing the incident's own text._
- [ ] **M12-54** Tick: Print view (Could) shows a clean page. _Refs: Section 13._ _Done when: M12-32 is done (or the item is cut under the cut line)._
- [ ] **M12-55** Hand-off check: the write-up form and status (Not started / Draft / Final) are available to Module 20 and for the past list to link to. _Refs: PLAN section 4._ _Done when: another module can read the status and open the write-up._
- [ ] **M12-56** Hand-off check for Module 11: the "write-up not yet completed" state is cleared when the write-up becomes Final. _Refs: PLAN section 4._ _Done when: the quiet line disappears after Final._
- [ ] **M12-57** Hand-off check for Modules 19 and 20: the host spot for Suggest follow-ups and Draft write-up, and the follow-up list, are ready. _Refs: PLAN section 4._ _Done when: both spots are visible on the write-up._
- [!] **M12-58** Hand-off check for Module 15: the free-text fields are covered by the sensitive-information check. _Refs: PLAN section 4._ _Done when: pasting "password: hunter2" into each field warns before saving._ _Blocked by: M12-30._
- [ ] **M12-59** Record new questions under SPEC "Open points", including the answers to M12-10 and M12-12. _Refs: SPEC section 15._ _Done when: every question is listed with its answer or default._
- [ ] **M12-60** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: modules/README.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 12 |
| B. Build tasks | 22 |
| C. Test tasks | 13 |
| D. Wrap-up tasks | 13 |
| **Total** | **60** |

**Blocked / waiting:**
- M12-06 and M12-30 wait for Module 15; M12-58 waits for M12-30.

**Notes:** The list runs above the usual size because the SPEC fixes 13 scenarios and 7 "Done when" items. Defaults used unless the user decides: D1 (no effect here), D7, D8, the SPEC open-point defaults. Module 15 is built after this module, so Status can be set Done before M12-30 and M12-58 only under the cut line (see M12-12). Cut line (PLAN section 7): drop Print view, then history text viewing, then skill row wiring, then phone polish.
