# Task list: Module 01, Foundation & Sample Data

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 52 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M01-01** Confirm no other module is needed first (this is the first module built) and that the wording (SPEC 4.2, 7) and sample content (SPEC 4.4, 10) are at hand. _Refs: PLAN section 2._ _Done when: nothing is waiting on another module and the source wording is ready to copy._
- [ ] **M01-02** Ask the user to decide how data is kept so it survives a refresh and is shared between windows, then record it in the root CLAUDE.md "Technology decisions". _Refs: E41, N1._ _Done when: a dated line exists in root CLAUDE.md._
- [ ] **M01-03** Confirm D7 (resolved sample write-up): default is a team-written root cause in the Final write-up, with no sample note or update stating a cause. _Refs: SPEC open point 1._ _Done when: the user agrees, or the default is noted as used._
- [ ] **M01-04** Confirm D11 (demo sign-in): default is lowercase first name with the shared demo password "demo1234". _Refs: A11, SPEC open point 2._ _Done when: the user agrees, or the default is noted as used._
- [ ] **M01-05** Confirm D12 numbers that touch this module: customer-impact limit 500, title 120, description 2000. _Refs: SPEC 4.3._ _Done when: the three limits are agreed or the defaults are noted as used._
- [ ] **M01-06** Raise question: is there a need to reset the sample data between demos? Not in the requirements, so not built. _Refs: SPEC open point 3._ _Done when: the user answers and the answer is recorded under SPEC "Open points"._

## B. Build tasks

### Step 1: The fixed lists in one place
- [ ] **M01-07** Define the account roles, incident roles, status order, action status, action priority, action type and write-up status in one place. _Refs: SPEC 4.1; rules 5, 6._ _Done when: every list reads exactly as in SPEC 4.1 and no second copy exists._
- [ ] **M01-08** Define the four severity labels with their colour and definition in one place, plus the "Unassigned" wording. _Refs: SPEC 4.2, 7; rule 4._ _Done when: "SEV1 · Critical" to "SEV4 · Low" are read from this one place only._

### Step 2: Five people and six systems
- [ ] **M01-09** Load the five people with account role and sign-in name, and the shared demo password per D11. No way to add, edit or remove any person. _Refs: SPEC 4.4; rules 1, 7; A3, A11._ _Done when: five people are listed with the right roles and nothing offers to change them._
- [ ] **M01-10** Load the six systems with owning team and on-call contact (name and how to reach them). No way to add, edit or remove any system. _Refs: SPEC 4.4; rules 2, 7._ _Done when: all six systems show team and contact and nothing offers to change them._

### Step 3: Keeping data across refresh
- [!] **M01-11** Set up the way records are kept so anything saved is still there after a refresh or in a second window. _Refs: E41; rule 10; N1._ _Done when: a temporary test record is still there after a refresh._ _Blocked by: M01-02._
- [!] **M01-12** Add the rule "load the starting data once, on first open only", then remove the temporary test record. _Refs: Flow B; rule 10._ _Done when: reopening never resets or duplicates data, and a second window shows the same data._ _Blocked by: M01-02._

### Step 4: The live incident, core record
- [ ] **M01-13** Create "Checkout payments failing": SEV1, Identified, Payments and Database/Storage, the given description and customer impact, reported by Meera. _Refs: SPEC 4.4 (Incident 1); rule 3._ _Done when: the header facts match SPEC 4.4._
- [ ] **M01-14** Add the roles (Priya Commander, Meera Communications lead, Karan Scribe, Meera and Karan Responders), set next update due relative to first open, and store the title, description and impact limits with the incident definition. _Refs: SPEC 4.3, 4.4._ _Done when: roles read correctly, next update due is ahead of first open, and the limits are readable by Module 05._

### Step 5: The live incident, updates, notes and actions
- [ ] **M01-15** Add three updates (the latest ends with a next update due time) and two notes in the given wording. _Refs: SPEC 4.4, 10._ _Done when: three updates and two notes exist with the right authors._
- [ ] **M01-16** Add the five actions with the exact owners, priorities, types, statuses and due times (one overdue, one follow-up with no due time). _Refs: FR-30, FR-31, FR-34._ _Done when: the action header count reads "2 open · 2 in progress · 1 done"._

### Step 6: The resolved incident and its write-up
- [ ] **M01-17** Create "Search results slow for some users": SEV3, Search, reported by Karan, Arjun as Commander, roles as given, declared three days before first open, resolved shortly after, never reopened. _Refs: SPEC 4.4 (Incident 2); rule 3._ _Done when: the record matches SPEC 4.4 with zero reopenings._
- [ ] **M01-18** Add three updates, two notes, one open follow-up ("Add an alert for slow search responses") and a Final write-up with a team-written root cause (D7); keep every sample note and update free of any stated cause. _Refs: open point 1; D7._ _Done when: the write-up is Final, and no sample note or update states a cause._

### Step 7: Pre-loaded timelines
- [ ] **M01-19** Load the live incident timeline using the SPEC 10 wording, each entry naming the person and sitting at its relative time. _Refs: SPEC 10; rule 9._ _Done when: entries appear in the SPEC 10 order, including the later action entries from SPEC 4.4._
- [ ] **M01-20** Load the resolved incident timeline (declared, command, updates, notes, status steps, resolved, follow-up, write-up Draft then Final). _Refs: SPEC 10; rule 9._ _Done when: every sample update, note, action and status change has a matching entry._
- [!] **M01-21** Re-check both timelines against Module 03's standard wording patterns and fix any drift. _Refs: SPEC 10; rule 9._ _Done when: all sample entries use the exact Module 03 wording._ _Blocked by: Module 03._

### Step 8: Times relative to first open
- [ ] **M01-22** Store the sample times as offsets from the moment of first open, fixed once at first open and never recalculated. _Refs: rule 8; N3._ _Done when: next update due sits ahead of first open and declared times sit before it._
- [ ] **M01-23** Open the app, wait, then refresh. _Refs: rule 8._ _Done when: "declared ... ago" keeps moving forward and does not reset._

### Step 9: Safety net and no-empty-first-screen check
- [!] **M01-24** Confirm that if the starting data were missing the app shows the empty Dashboard state, never a broken screen. _Refs: Flow A alternative path._ _Done when: an empty data set shows the Dashboard empty state with no error._ _Blocked by: Module 04._
- [!] **M01-25** Confirm a normal first open is never empty, and that resolving the live sample moves it to Past incidents with no error. _Refs: N2._ _Done when: first open shows the live incident, and resolving it causes no error._ _Blocked by: Module 11._

### Step 10: Hand-over walk-through
- [ ] **M01-26** Walk the "Done when" list against what Modules 02, 03 and 04 will read from this module. _Refs: SPEC 11, 13._ _Done when: each of those modules can get everything SPEC 11 promises._
- [ ] **M01-27** Confirm open points 1 to 3 are answered or marked as defaults. _Refs: SPEC 15._ _Done when: each open point has an answer or a "default used" note._

## C. Test tasks

**After Step 1**
- [ ] **M01-28** Run scenario 7 (Same severity wording everywhere): check the Dashboard, Declare form, Incident page and Write-up as they appear. _Refs: Sec 4, Sec 9._ _Done when: each shows "SEV1 · Critical" etc. with the same colour, from the one source._

**After Step 2**
- [ ] **M01-29** Run scenario 1 (Five people): view the demo list on a fresh first open. _Refs: Sec 10, A3._ _Done when: five people appear with the roles in rule 1 (re-run on the sign-in screen once Module 02 exists)._
- [ ] **M01-30** Run scenario 2 (Six systems): view Payments and Database/Storage on the live incident, and the other four where systems are listed. _Refs: Sec 10, FR-21._ _Done when: every system shows owner team and on-call contact (re-run once Modules 05 and 06 exist)._
- [ ] **M01-31** Run scenario 10 (No user management) as each role. _Refs: A3, Sec 11._ _Done when: no way to add or remove people or systems exists._

**After Step 3**
- [ ] **M01-32** Run scenario 8 (Refresh keeps everything): add a note, then refresh. _Refs: E41._ _Done when: the note and all sample data are still there._ _Blocked by: M01-11._

**After Step 5**
- [ ] **M01-33** Run scenario 3 (Live incident complete): open Priya's incident. _Refs: Sec 10._ _Done when: it shows SEV1 · Critical, Identified, both systems, Priya as Commander, three updates, at least two notes, five actions._
- [ ] **M01-34** Run scenario 4 (Action mix). _Refs: Sec 10, FR-31, FR-34._ _Done when: one action is Done, two In progress, two To do (one overdue incident action, one follow-up)._
- [ ] **M01-35** Run scenario 5 (Next update due). _Refs: Sec 10._ _Done when: a next update due time exists ahead of now on first open._

**After Step 6**
- [ ] **M01-36** Run scenario 6 (Resolved incident complete): open the resolved sample. _Refs: Sec 10, FR-8._ _Done when: it shows SEV3 · Minor, its duration, a few updates, one open follow-up and a Final write-up._

**After Step 9**
- [ ] **M01-37** Run scenario 9 (No empty first screen): do a first open and look at the Dashboard. _Refs: module rule._ _Done when: the Dashboard is not empty._ _Blocked by: Module 04._

## D. Wrap-up tasks

**Tick every SPEC "Done when" item**
- [ ] **M01-38** Tick: Five sample people exist, one of each role plus a second Commander. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M01-39** Tick: Six sample systems each show owner team and on-call contact. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M01-40** Tick: The live SEV1 incident and the resolved SEV3 incident both open and look complete. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M01-41** Tick: Severity names, definitions and colours appear identically wherever shown. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M01-42** Tick: A page refresh loses nothing (E41). _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M01-43** Tick: Both sample timelines are pre-loaded in the standard wording. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._

**Hand-off checks (what this module exposes)**
- [ ] **M01-44** Check the five people with role and sign-in details can be read by Module 02. _Refs: PLAN section 4._ _Done when: Module 02 can read them._
- [ ] **M01-45** Check the severity, status, action and role lists, with severity colours, can be read by Modules 03 to 14. _Refs: PLAN section 4._ _Done when: another module can read each list._
- [ ] **M01-46** Check the six systems with owning team and on-call contact can be read by Modules 05 and 07. _Refs: PLAN section 4._ _Done when: those modules can read them._
- [ ] **M01-47** Check both sample incidents, with updates, notes, actions, roles and write-up, can be read by Modules 04 and 06 to 12. _Refs: PLAN section 4._ _Done when: those modules can read everything._
- [ ] **M01-48** Check the pre-loaded timelines in standard wording can be read by Module 03. _Refs: PLAN section 4._ _Done when: Module 03 shows them._
- [ ] **M01-49** Check the stored limits for title, description and customer impact can be read by Module 05. _Refs: PLAN section 4._ _Done when: Module 05 can read all three._
- [ ] **M01-50** Check the promise that saved data survives a refresh is met for Modules 13 and 14. _Refs: PLAN section 4._ _Done when: a saved item is still there after a refresh._

**Close-out**
- [ ] **M01-51** Record any new questions under the SPEC "Open points". _Refs: SPEC 15._ _Done when: every question raised during the work is listed there._
- [ ] **M01-52** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: PLAN section 8._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 6 |
| B. Build tasks | 21 |
| C. Test tasks | 10 |
| D. Wrap-up tasks | 15 |
| **Total** | **52** |

**Blocked / waiting**
- M01-11, M01-12: waiting for the technology decision (M01-02).
- M01-21: waiting for Module 03.
- M01-24, M01-37: waiting for Module 04.
- M01-25: waiting for Module 11.
- M01-32: waiting for M01-11.

**Notes:** Tests that need screens from later modules (scenarios 1, 2, 7, 9) are run on a temporary read-out first and re-run when those modules exist. The task count is above the usual range because every scenario, done-when item and hand-off needs its own task.
