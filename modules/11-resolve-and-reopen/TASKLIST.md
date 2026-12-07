# Task list: Module 11, Resolve & Reopen

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 58 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M11-01** Confirm Module 03 is done: a timeline entry can be added in set wording, and edited/withdrawn entries display correctly. _Refs: FR-35 to FR-37._ _Done when: a test entry with set wording shows on an incident timeline._
- [ ] **M11-02** Confirm Module 08 is done: the count of posted updates (withdrawn excluded) is available, and the update box can receive focus. _Refs: E24._ _Done when: a test incident shows its correct update count and the update box can be focused from another screen._
- [ ] **M11-03** Confirm Module 09 is done: Incident actions and Follow-ups are told apart, with To do / In progress / Done and withdrawn. _Refs: E22, E23._ _Done when: the live sample incident shows one Incident action In progress and one Follow-up._
- [ ] **M11-04** Confirm Module 10 is done: the status control and step indicator hand "Resolved" to this module, and backward moves work. _Refs: FR-41._ _Done when: choosing Resolved in the status control opens a hand-off point for this module._
- [ ] **M11-05** Confirm the Module 13 basics are in place: double-submit protection, "Not sent", and live refresh. _Refs: E4, N11-1, N11-7._ _Done when: a double-clicked test action produces one result and a cut connection shows "Not sent"._
- [ ] **M11-06** Confirm decision D1 (edit or withdraw on a Resolved incident). Default: allowed for notes, updates and actions by any Commander or Responder (D5); status, severity, roles, title and systems stay locked. _Refs: D1, D5, A7, E26._ _Done when: the decision is recorded as default or as the user's choice, and Step 5 follows it._
- [ ] **M11-07** Confirm decision D4 (skipping forward status steps). Default: yes, Commander only, so Resolved can be chosen from any earlier status. _Refs: D4._ _Done when: the decision is recorded and Step 1 follows it._
- [ ] **M11-08** Confirm decision D6 (reopen). Default: a reason is required; duration runs from first declared to latest resolved. _Refs: D6, FR-44._ _Done when: the decision is recorded and Steps 1 and 7 follow it._
- [ ] **M11-09** Raise question: ask the caller to reword SPEC rule 9, Flow E, A7/E26 and the open point "may an open incident action be marked Done without reopening" (SPEC says no), because they conflict with the D1 default (allowed). _Refs: D1, E26._ _Done when: the question is recorded under "Open points" in SPEC.md and the caller has been told._

## B. Build tasks

### Step 1: Resolve a clean incident (thin slice)

- [ ] **M11-10** Show the resolve panel when a Commander chooses Resolved, with an optional reason line (up to 300 characters) and a "Resolve incident" button; allow it from any earlier status. _Refs: FR-41, D4, Flow A._ _Done when: a Commander reaches the panel from Investigating and from Monitoring._
- [ ] **M11-11** On "Resolve incident", set status to Resolved, record resolved time and duration automatically, write the timeline entry, and move the card from Active to Past incidents on every open dashboard. _Refs: FR-41, FR-11, D6._ _Done when: the incident shows Resolved with a duration, one timeline entry exists, and a second open dashboard moves the card without refresh._

### Step 2: Commander-only, on every route

- [ ] **M11-12** Hide "Resolve incident" and "Reopen incident" from Responders and Viewers. _Refs: FR-38, Section 3._ _Done when: Meera and Neha see neither control on any incident._
- [ ] **M11-13** Refuse resolve and reopen from non-Commanders by any other route with "Only a Commander can do this."; allow any Commander account to resolve, even when no Commander is assigned. _Refs: FR-38, A1, N11-4._ _Done when: a direct-link attempt by Meera is refused with that message and Arjun can resolve an incident he is not assigned to._

### Step 3: Open-action warning

- [ ] **M11-14** At confirm, count Incident actions that are To do or In progress (ignore follow-ups, Done and withdrawn) and show "N urgent actions are still open: Resolve anyway?" (singular for one) with the list (title, owner, priority) and "Resolve anyway" / "Go back". _Refs: FR-41, E22, E23._ _Done when: the live sample incident shows the warning for one action, and "Go back" changes nothing._
- [ ] **M11-15** Re-count open actions at the moment of confirming, ask again if the number changed, and on "Resolve anyway" freeze the open-action list, leave the actions open, and write the timeline entry naming them. _Refs: E22, N11-2, rules 5 and 12._ _Done when: adding an action while the panel is open updates the number and asks again, and the timeline names the open actions._

### Step 4: No-update prompt and quick-resolve hint

- [ ] **M11-16** Show "No update has been posted. Add a final update?" with "Add final update" (closes the panel and focuses the update box) while "Resolve anyway" still works; both notices can show together. _Refs: E24, A9, Flow B2._ _Done when: an incident with no updates shows the prompt and can still be resolved without one._
- [ ] **M11-17** Show the hint "This was resolved quickly. If it was a false alarm, you can say so in the write-up summary." when resolved in under 10 minutes (SPEC figure; confirm it), with no special status. _Refs: E29, rule 8._ _Done when: a 6-minute resolve shows the hint and resolves normally._

### Step 5: Locked resolved state

- [ ] **M11-18** Show the Resolved header: all four steps passed, "Resolved at [exact time] (x min ago)", duration, "Reopened N times" only when N is 1 or more, commander, and the line "This incident is resolved. Status and severity are locked unless it is reopened." _Refs: Section 6, E26._ _Done when: the header reads correctly for a freshly resolved incident._
- [ ] **M11-19** Hide status, severity, role, title and systems controls and refuse them by any route with "This incident is resolved. Ask a Commander to reopen it."; keep write-up and follow-up controls, and (D1 default) edit and withdraw on notes, updates and actions; if the user chooses "locked", hide and refuse those too. _Refs: E26, A7, D1, Flow E._ _Done when: Meera sees no status or severity controls, a direct attempt is refused, and a follow-up can still be added._

### Step 6: Write-up prompt and hand-off facts

- [ ] **M11-20** After resolving, show "Incident resolved. Next step: complete the write-up." with "Start write-up" and "Later" to people who can edit the write-up; "Later" dismisses only the banner, and everyone sees "Write-up not yet completed" until Final. _Refs: FR-43, Flow C, rule 14._ _Done when: Arjun sees the banner, Neha sees only the quiet line, and "Later" keeps the quiet line._
- [ ] **M11-21** Mark actions open at resolve with "Open when resolved" in the Actions section, keep that frozen list separate from live status, and publish resolved time, duration, reopen count and the frozen list for Module 12. _Refs: E22, Section 11._ _Done when: an action completed later still shows the marker, and Module 12 can read all four facts._

### Step 7: Reopen

- [ ] **M11-22** Show "Reopen incident" to Commanders on a Resolved incident; its panel "Reopen this incident?" has a required "Reason" box, "Reopen incident" and "Cancel", and an empty reason shows "Please add a reason for reopening." _Refs: FR-44, E25, D6, Flow D._ _Done when: an empty reason is refused and nothing changes._
- [ ] **M11-23** On confirm, set status to Investigating, keep severity and declared time, add one to the reopen count, return the incident to Active, write "Reopened by [name]: [reason]. Reopened [N] time(s)." and show "Reopened by [name], [time ago]. Reopened N times." _Refs: FR-44, E25, N11-6, rules 10 and 11._ _Done when: the sample resolved incident reopens with the timeline showing resolved then reopened with the reason._
- [ ] **M11-24** Provide an "incident reopened since the write-up was finalised" signal for Module 12; the write-up itself stays. _Refs: N11-3._ _Done when: reopening an incident with a Final write-up sets the signal and keeps the write-up._

### Step 8: Simultaneous and failed attempts

- [ ] **M11-25** Make two Commanders resolving (or reopening) together, or a double-click, produce one change and one timeline entry; the second sees "This incident was already resolved by [name]." (or "reopened"). _Refs: N11-1, rule 13, E4._ _Done when: two simultaneous resolves leave one timeline entry and one clear message._
- [ ] **M11-26** On a failed send, show "Not sent", keep the incident unresolved (or Resolved when reopening) and keep the typed reason text. _Refs: N11-7, Module 13._ _Done when: with the connection cut, the reason text is still in the box and the status is unchanged._

### Step 9: Past list, live view and skills-off

- [ ] **M11-27** Give Module 04 the duration and "reopened N times" for the Past incidents list, and confirm others see resolve and reopen live. _Refs: Section 6, Section 11._ _Done when: the Past list shows duration and reopen count, and an open Viewer window updates without refresh._
- [ ] **M11-28** Leave a clear spot beside the write-up prompt for the resolution announcement helper (SK11) and a post-resolve spot for Suggest follow-ups (SK14), with no skill code; confirm resolve and reopen behave identically with skills off. _Refs: G7, Section 11._ _Done when: the spots exist and resolve and reopen work the same with skills unavailable._

### Step 10: Full pass and hand-off check

- [ ] **M11-29** Run all 13 scenarios with a Viewer, a Responder and two Commanders on the sample incidents. _Refs: Section 12._ _Done when: all scenarios in section C pass._
- [ ] **M11-30** Check every SPEC "Done when" item and confirm Module 12 can read every fact it needs. _Refs: Section 13, Section 11._ _Done when: section D items can be ticked._

## C. Test tasks

### After Step 1

- [ ] **M11-31** Scenario 2: resolve with only the follow-up open (re-run after Step 3). _Refs: FR-41, E23._ _Done when: no warning shows and the incident resolves._

### After Step 2

- [ ] **M11-32** Scenario 5: as Meera, try to resolve or reopen through a direct link. _Refs: permission, FR-38._ _Done when: she is refused with "Only a Commander can do this."_
- [ ] **M11-33** Scenario 6: as Neha, open a Resolved incident. _Refs: permission, E32._ _Done when: she sees duration and reopen count but no Reopen, Resolve or write-up edit controls._

### After Step 3

- [ ] **M11-34** Scenario 1: as Arjun, resolve "Checkout payments failing" with one incident action In progress. _Refs: FR-41, FR-42, E22._ _Done when: the one-action warning shows, "Resolve anyway" resolves, duration is recorded and the action is still In progress._

### After Step 4

- [ ] **M11-35** Scenario 3: as a Commander, resolve an incident with no posted updates. _Refs: E24._ _Done when: the no-update prompt shows and "Resolve anyway" still works._
- [ ] **M11-36** Scenario 10: resolve an incident after 6 minutes. _Refs: E29._ _Done when: it resolves normally and the false-alarm hint shows._

### After Step 5

- [ ] **M11-37** Scenario 4: as Meera, look for status or severity controls on a Resolved incident, then try the change another way. _Refs: E26, FR-4, permission._ _Done when: no controls appear and the attempt is refused._
- [ ] **M11-38** Scenario 11: as Meera, add a follow-up on a Resolved incident. _Refs: A7, E26._ _Done when: the follow-up is accepted._

### After Steps 6 and 7

- [ ] **M11-39** Scenario 12: as a Commander, resolve while Neha's dashboard is open. _Refs: FR-43, FR-11._ _Done when: the write-up prompt appears and the card moves to Past without refresh._
- [ ] **M11-40** Scenario 7: as Priya, reopen "Search results slow for some users" with a reason. _Refs: FR-44, E25._ _Done when: status is Investigating, the timeline shows resolved then reopened with the reason, and the header reads "Reopened 1 time"._
- [ ] **M11-41** Scenario 8: as Priya, confirm a reopen with an empty reason. _Refs: FR-44._ _Done when: "Please add a reason for reopening." shows and nothing changes._

### After Step 8

- [ ] **M11-42** Scenario 9: Priya and Arjun both click Resolve at once. _Refs: E4, E9._ _Done when: one resolve happens, one timeline entry exists, and the other sees it was already resolved._

### After Steps 9 and 10

- [ ] **M11-43** Scenario 13: turn skills off and resolve and reopen. _Refs: G7._ _Done when: both behave identically to when skills are on._

## D. Wrap-up tasks

- [ ] **M11-44** Tick: Resolving with an open Incident action warns; confirming resolves and records duration. _Refs: Section 13._ _Done when: Scenario 1 has passed._
- [ ] **M11-45** Tick: Only follow-ups open: no warning. _Refs: Section 13._ _Done when: Scenario 2 has passed._
- [ ] **M11-46** Tick: After resolving, status/severity cannot be changed by a Responder. _Refs: Section 13._ _Done when: Scenario 4 has passed._
- [ ] **M11-47** Tick: Commander reopens; incident is Investigating again, timeline shows reason and reopen count. _Refs: Section 13._ _Done when: Scenario 7 has passed._
- [ ] **M11-48** Tick: No-update prompt shows and can be bypassed. _Refs: Section 13._ _Done when: Scenario 3 has passed._
- [ ] **M11-49** Tick: Open incident actions at resolve are flagged for the write-up. _Refs: Section 13._ _Done when: the "Open when resolved" marker and frozen list are visible and Module 12 can read them._
- [ ] **M11-50** Tick: The write-up prompt appears after resolving. _Refs: Section 13._ _Done when: Scenario 12 has passed._
- [ ] **M11-51** Tick: Viewer and Responder cannot resolve or reopen, by any route. _Refs: Section 13._ _Done when: Scenarios 5 and 6 have passed._
- [ ] **M11-52** Hand-off check for Module 04: Active vs Past placement, duration and reopen count are available. _Refs: PLAN section 4._ _Done when: the dashboard shows all three correctly._
- [ ] **M11-53** Hand-off check for Module 12: resolved time, duration, reopen count, frozen list of open actions, the write-up prompt and the "reopened since finalised" signal are readable. _Refs: PLAN section 4._ _Done when: Module 12 reads each without recomputing._
- [ ] **M11-54** Hand-off check for Modules 18 and 19: the resolve-step spot for SK11 and the post-resolve spot for Suggest follow-ups exist. _Refs: PLAN section 4._ _Done when: both spots are visible and empty of skill code._
- [ ] **M11-55** Hand-off check for Modules 06, 07, 08 and 09: a single "is this incident resolved" answer is available to lock their controls. _Refs: PLAN section 4._ _Done when: each module's controls lock from that one answer._
- [ ] **M11-56** Hand-off check for Modules 16 and 20: the resolved state is readable. _Refs: PLAN section 4._ _Done when: a test read returns the resolved state of a resolved and a live incident._
- [ ] **M11-57** Record new questions under SPEC "Open points" (including the answers to M11-09 and the duration, reopen reason, Done-without-reopen, withdraw-without-reopen and 10-minute questions). _Refs: SPEC section 15._ _Done when: every open question is listed with its answer or default._
- [ ] **M11-58** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: modules/README.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 9 |
| B. Build tasks | 21 |
| C. Test tasks | 13 |
| D. Wrap-up tasks | 15 |
| **Total** | **58** |

**Blocked / waiting:** none.

**Notes:** C and D are fixed by the SPEC (13 scenarios, 8 "Done when" items, 5 hand-off checks), so the list runs above the usual size. Defaults used unless the user decides: D1, D4, D5, D6, 10-minute quick-resolve hint. Cut line (PLAN section 7): drop the quick-resolve hint, then the final-update prompt, then the "reopened since finalised" note.
