# Task list: Module 10, Status & Severity Changes

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 62 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M10-01** Confirm Module 01 is done: severity names, definitions and colours, the status list, and sample incidents including a SEV3 one for the demo change. _Refs: Module 01._ _Done when: all four severity definitions and a SEV3 incident are in the sample data._
- [ ] **M10-02** Confirm Module 02 is done: the app knows who is a Commander. _Refs: Module 02._ _Done when: Priya and Arjun count as Commanders, Meera and Neha do not._
- [ ] **M10-03** Confirm Module 03 is done: timeline entries in standard wording. _Refs: Module 03._ _Done when: a test entry with a name and reason displays._
- [ ] **M10-04** Confirm Module 06 is done: the header has places for the severity badge, step indicator and Commander-only buttons. _Refs: Module 06._ _Done when: the three places show on the incident page._
- [ ] **M10-05** Confirm Module 13 is done or stubbed for live updating and no stale buttons (essential for Step 7). _Refs: Module 13, E9._ _Done when: the team knows what exists and what is a stand-in._
- [ ] **M10-06** Confirm the Module 08 "add a short update?" prompt is available, or agree a stand-in. _Refs: Module 08, FR-29._ _Done when: Step 6 has a prompt or stand-in to call._
- [ ] **M10-07** Confirm Module 11 (resolve and reopen) is done; it is needed to finish Step 8. _Refs: Module 11._ _Done when: Module 11 can take over when Resolved is chosen._ _Blocked by: Module 11 (built after this module)._
- [ ] **M10-08** Confirm D4 (skip forward status steps). Default: yes, Commander only, logged; without it forward changes allow only the next step. _Refs: D4, E29._ _Done when: the default is accepted or another answer is written down._
- [ ] **M10-09** Confirm D1 (Resolved) as it touches this module. Default: status and severity stay locked while resolved. _Refs: D1, A7, E26._ _Done when: the lock rule is written down in one place._
- [ ] **M10-10** Confirm D6 (reopen reason and duration) belongs to Module 11; here only the locked state and the "Reopen incident" button place are needed. _Refs: D6._ _Done when: the team knows what this module must and must not do._
- [ ] **M10-11** Raise question: confirm SPEC open points 2 to 4 (a reason on severity changes, the timeline wording "Status: A → B by name" and "Severity: SEV3 → SEV1 by name", and the "Highest so far" display). _Refs: SPEC Open points 2-4._ _Done when: each answer is recorded under Open points._

## B. Build tasks

### Step 1: Show severity and status

- [ ] **M10-12** Show the severity badge with colour and text label ("SEV1 · Critical") everywhere it appears, including compact places such as cards and chips. _Refs: Section 9, SPEC rule 15._ _Done when: no place shows colour without the label._
- [ ] **M10-13** Show the status step indicator: four steps in order, passed steps marked, current step highlighted and named in text. _Refs: FR-39, Section 9._ _Done when: the current step is clear without relying on colour._
- [ ] **M10-14** Record the highest severity reached (starting at the declared level) and show "Highest so far: SEV1 · Critical" when the current level is lower. Store it as its own value. _Refs: E10, SPEC rule 7._ _Done when: the value never falls when severity is lowered._

### Step 2: Change severity

- [ ] **M10-15** Add "Change severity" (Commanders only) opening a panel with four levels, each with colour, label and definition, the current one marked "(current)", an optional reason with counter, "Change severity" and "Cancel". _Refs: FR-40, SPEC Flow C._ _Done when: the panel shows all four levels with definitions._
- [ ] **M10-16** On save update the badge for everyone, write "Severity: SEV3 → SEV2 by Arjun" (plus reason) and update the highest reached; choosing the current level changes nothing and writes nothing. _Refs: FR-40, E10, SPEC rules 5-6._ _Done when: the change is on the timeline and a repeat of the same level writes no entry._

### Step 3: Change status forward

- [ ] **M10-17** Add "Change status" (Commanders only) opening a panel with the other steps as large choices, an optional reason, "Change status" and "Cancel"; allow skipping forward steps per D4. _Refs: FR-39, M10-6, D4._ _Done when: Priya can move Identified to Monitoring and Investigating to Monitoring._
- [ ] **M10-18** Write the timeline entry "Status: Investigating → Identified by Priya" plus the reason, and show "That is already the current status." when the same step is chosen. _Refs: FR-39, SPEC rules 5-6._ _Done when: both behaviours work and the same-step choice writes nothing._

### Step 4: Move status backward

- [ ] **M10-19** Allow a Commander to move to any earlier step and log "Status moved back: Monitoring → Investigating by Priya" with the reason. _Refs: FR-39, A6, E11._ _Done when: the backward move is allowed and logged as moved back._
- [ ] **M10-20** Make the step indicator move back for everyone viewing. _Refs: E11, E9._ _Done when: a second window shows the earlier step._

### Step 5: Permissions and refusal

- [ ] **M10-21** Hide "Change status" and "Change severity" from Responders and Viewers. _Refs: FR-38, FR-4._ _Done when: Meera and Neha see only the badge and the indicator._
- [ ] **M10-22** Refuse any other route with "Only an Incident Commander can change status or severity." and change nothing. _Refs: FR-38, M10-1._ _Done when: a forced attempt by Meera is refused._
- [ ] **M10-23** Make sure a Commander who is not this incident's Commander can change both, and that it works when the incident has no Commander. _Refs: A1, M10-2, M10-3._ _Done when: Arjun can change status on Priya's incident and on a Commander-less one._

### Step 6: Prompt for a short update

- [ ] **M10-24** After any status or severity change call Module 08's prompt ("Status is now Monitoring. Add a short update?" or the severity version). _Refs: FR-29, A9._ _Done when: the prompt appears after each kind of change._
- [ ] **M10-25** Make "Skip" leave everything as is, with nothing waiting on the prompt and no return of the prompt. _Refs: A9, M10-4._ _Done when: after Skip the change stands and no update is required._

### Step 7: Live updates, stale panels and failures

- [ ] **M10-26** Update other people's screens (header, step indicator, Dashboard order) without refresh. _Refs: E9, FR-11, SPEC rule 10._ _Done when: Neha's indicator changes when Arjun changes status._
- [ ] **M10-27** Refresh an open panel to the new current value with "Status was just changed by [name]." and read the live value at the moment of saving. _Refs: E9, M10-5._ _Done when: Priya's open panel shows the notice and the new current step._
- [ ] **M10-28** Make a double-click record one change, and a failed save show "Not saved. Your reason is still here. Please try again." while keeping the old value and the typed reason. _Refs: E4, M10-8._ _Done when: one entry per double-click and the reason survives a failure._
- [ ] **M10-29** Make simultaneous changes follow last save wins, with both logged in true order. _Refs: E8, SPEC rule 11._ _Done when: both changes appear in the timeline._

### Step 8: Resolved hand-off and locked state

- [ ] **M10-30** When "Resolved" is chosen, change the button to "Continue to resolve" and pass control to Module 11; this module never resolves by itself. _Refs: FR-39, SPEC rule 3._ _Done when: choosing Resolved starts the Module 11 flow._ _Blocked by: Module 11 (stand-in: show the button and a placeholder hand-off)._
- [ ] **M10-31** While Resolved replace the controls with the Resolved step and "Status and severity are locked while resolved. Reopen to change them.", leaving the place for the Commander-only "Reopen incident" button owned by Module 11. _Refs: E26, A7, SPEC Flow G._ _Done when: the resolved sample shows the line and no change controls._

### Step 9: Reserved severity advice button and phone layout

- [ ] **M10-32** Leave a "Suggest severity" place in the severity panel (Commander and Responder per SPEC section 3; hidden if skills are absent); the Commander's choice always stands and is never nagged about. _Refs: SK01, M10-7, SPEC rule 9._ _Done when: the panel works with no skills present._
- [ ] **M10-33** Build the phone layout: one column, the indicator may show "Step 2 of 4" and expand on tap, panels as full-width sheets with large choices. _Refs: M10-9, E39._ _Done when: both panels can be completed on a phone-size window._

## C. Test tasks

**After Step 1**
- [ ] **M10-34** Run T6: sign in as Neha. _Refs: T6, FR-38, E32._ _Done when: she sees severity and status with no controls._
- [ ] **M10-35** Run T14: look at every screen that shows severity. _Refs: T14, Section 9._ _Done when: the label text appears with the colour everywhere._

**After Step 2**
- [ ] **M10-36** Run T1: Arjun changes SEV3 to SEV2 on an active incident. _Refs: T1, FR-40, E10._ _Done when: the badge shows "SEV2 · Major" and the timeline shows "Severity: SEV3 → SEV2 by Arjun"._
- [ ] **M10-37** Run T4: change severity SEV3 → SEV1 → SEV2. _Refs: T4, E10._ _Done when: three entries exist and "Highest so far: SEV1 · Critical" shows._

**After Step 3**
- [ ] **M10-38** Run T2: Priya moves Identified to Monitoring with the reason "Fix applied". _Refs: T2, FR-39._ _Done when: the indicator highlights Monitoring and the timeline logs it with the reason._
- [ ] **M10-39** Run T9: Arjun, who is not this incident's Commander, changes status. _Refs: T9, A1._ _Done when: the change is allowed._

**After Step 4**
- [ ] **M10-40** Run T3: Priya moves Monitoring back to Investigating with a reason. _Refs: T3, FR-39, E11, A6._ _Done when: it is allowed and logged as moved back._

**After Step 5**
- [ ] **M10-41** Run T5: as Meera look for the controls, then force a change. _Refs: T5, FR-38, FR-4._ _Done when: no controls show and the forced change is refused with nothing changed._

**After Step 6**
- [ ] **M10-42** Run T8: Arjun changes status, then presses "Skip". _Refs: T8, FR-29, A9._ _Done when: the prompt appears and nothing else is required after Skip (post once as well)._

**After Step 7**
- [ ] **M10-43** Run T7: open two windows (Arjun and Neha), Arjun changes status. _Refs: T7, E9, FR-11._ _Done when: Neha's indicator updates without refresh._
- [ ] **M10-44** Run T12: Priya and Arjun change severity at once. _Refs: T12, E8._ _Done when: last save wins and both appear in the timeline._

**After Step 8**
- [ ] **M10-45** Run T10: open a Resolved incident as each role. _Refs: T10, E26, A7._ _Done when: controls are locked for everyone and a Commander sees "Reopen incident"._ _Blocked by: Module 11 (stand-in: check the locked line and the reserved button place on the resolved sample)._
- [ ] **M10-46** Run T11: Priya picks Resolved. _Refs: T11, FR-39._ _Done when: the change goes through the Module 11 open-action check._ _Blocked by: Module 11 (stand-in: check "Continue to resolve" appears and hands over)._

**After Step 9**
- [ ] **M10-47** Run T13: the advisor suggests SEV1 and Arjun keeps SEV2. _Refs: T13, SE11, M10-7._ _Done when: SEV2 stays and no repeated prompt appears._ _Blocked by: Module 16 (stand-in: check the reserved place is empty and severity changes work without it)._
- [ ] **M10-48** Run T15: use a phone-size window. _Refs: T15, E39._ _Done when: both panels can be completed in one column._

## D. Wrap-up tasks

- [ ] **M10-49** Tick: Arjun changes SEV3 → SEV2 and the timeline shows it with his name. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-50** Tick: Status can go forward and backward; each is logged, with optional reason. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-51** Tick: Meera (Responder) cannot change either. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-52** Tick: Neha's screen updates without refresh when Arjun changes status. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-53** Tick: Highest severity reached is recorded and handed to the Write-up. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-54** Tick: Both changes prompt for a short update that can be skipped. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-55** Tick: Status is shown as a step indicator with the current step highlighted; severity always shows colour and label. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M10-56** Hand-off check: current status, current severity and highest severity reached are readable by the Dashboard, header, write-up and skills. _Refs: PLAN section 4._ _Done when: each module reads the same values._
- [ ] **M10-57** Hand-off check: every change triggers the Module 08 update prompt. _Refs: PLAN section 4._ _Done when: both status and severity changes call it._
- [ ] **M10-58** Hand-off check: Module 11 receives the hand-off when Resolved is chosen and can set status on resolve and reopen. _Refs: PLAN section 4._ _Done when: Module 11 can set status through this module._ _Blocked by: Module 11._
- [ ] **M10-59** Hand-off check: severity labels and colours appear in one consistent way wherever they show. _Refs: PLAN section 4._ _Done when: one shared definition is used by every place._
- [ ] **M10-60** Hand-off check: the "Suggest severity" place is reserved. _Refs: PLAN section 4._ _Done when: the place exists and nothing breaks without Module 16._
- [ ] **M10-61** Record any new questions under "Open points" in SPEC.md. _Refs: CLAUDE.md._ _Done when: every new question is written down or "none" is confirmed._
- [ ] **M10-62** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: CLAUDE.md._ _Done when: all three show Done and the PLAN progress tracker is ticked._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 11 |
| B. Build tasks | 22 |
| C. Test tasks | 15 |
| D. Wrap-up tasks | 14 |
| **Total** | **62** |

**Blocked / waiting:**
- M10-07, M10-30, M10-45, M10-46 and M10-58 wait for Module 11 (stand-ins named on each task).
- M10-47 waits for Module 16 (stand-in named on the task).

**Notes:** The PLAN has no "needs technology decision" step. The task count is above the usual range because every test, done-when item and hand-off has its own task. Cut line if short of effort: "Highest so far" display (M10-14 display part), reason on severity changes, the "Suggest severity" place (M10-32), then the compact phone indicator.
