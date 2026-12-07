# Task list: Module 04, Incident Dashboard

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 56 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M04-01** Confirm Module 01 is done: both sample incidents, severity labels and colours, status order, systems. _Refs: PLAN section 2._ _Done when: both sample incidents can be read._
- [ ] **M04-02** Confirm Module 02 is done: who is signed in and their role (Declare button, header). _Refs: PLAN section 2._ _Done when: the role can be asked for the Declare button._
- [ ] **M04-03** Confirm Module 03 is done: the latest-activity time of an incident and the exact-time display rule. _Refs: PLAN section 2._ _Done when: both can be read by this module._
- [ ] **M04-04** Confirm Module 13 will be available before Step 7 (live updating); Steps 1 to 6 do not need it. _Refs: FR-11._ _Done when: the Module 13 status is known and Step 7 is planned for it._
- [ ] **M04-05** Confirm no decision from D1 to D11 changes this module, and that D12 (update reminder window) is owned by Module 08, so the overdue marker here only reads "next update due". _Refs: PLAN section 2._ _Done when: this is confirmed with no change to the module._
- [ ] **M04-06** Confirm the proposed defaults: Active and Past stacked on one page; "most recently updated" means the latest timeline entry; past rows show date resolved plus duration. _Refs: SPEC open points 1 to 3._ _Done when: the user agrees, or the defaults are noted as used._
- [ ] **M04-07** Raise question: confirm that searching active incidents is not wanted (only past incidents are searchable). _Refs: SPEC open point 4._ _Done when: the user answers and it is recorded under SPEC "Open points"._
- [ ] **M04-08** Confirm that sample values from Module 01 are used for next update due, duration and reopen count until Modules 08 and 11 supply them. _Refs: PLAN section 2._ _Done when: the Dashboard reads these values from one place that Modules 08 and 11 can later feed._

## B. Build tasks

### Step 1: Page with the live incident card
- [ ] **M04-09** Build the Dashboard with the title "Incidents", the heading "Active incidents ([count])" and the live sample as a card: severity badge (colour plus text label), title, status name, systems and Commander. _Refs: FR-6, FR-7; rules 1, 4, 5._ _Done when: "Checkout payments failing" shows each of those fields._
- [ ] **M04-10** Show "Declared [x] ago" with the exact time on hover or tap, and the latest update in short with author and "x min ago". _Refs: FR-7; SPEC 7._ _Done when: the card shows both, and a refresh keeps the card._

### Step 2: Past incidents list
- [ ] **M04-11** Add "Past incidents ([count])" below Active, with one row per resolved incident: severity badge, title, date resolved and duration. _Refs: FR-8; rules 1, 3, 6._ _Done when: the resolved sample shows SEV3 · Minor, its date and its duration._
- [ ] **M04-12** Use the duration format from SPEC section 7 and make each row open the incident. _Refs: Flow C._ _Done when: a row opens the incident and the duration is in the agreed format._

### Step 3: Card detail
- [ ] **M04-13** Add the four-step status indicator with the current step highlighted, plus the status name in text. _Refs: SPEC 6 card list._ _Done when: Identified is highlighted on the live card and the name is also written._
- [ ] **M04-14** Add "+N more" after three systems, a cut-off with "…" for very long titles, and a "⚠ No commander" that stands out. _Refs: N2, N3, N4; E5 link._ _Done when: six systems show "+3 more", a long title does not break the layout, and an incident with no Commander shows the warning._
- [ ] **M04-15** Add "Reopened N times" where it applies, "No update posted yet", and the latest update cut with "…" (skipping a withdrawn update). _Refs: rules 4, 12; N5._ _Done when: each case shows the right wording and severity, title and Commander are never hidden._

### Step 4: Sort order
- [ ] **M04-16** Sort Active by severity (SEV1 first), then latest timeline activity, newest first. _Refs: rule 2; FR-6._ _Done when: a SEV1 is above a SEV2, and two SEV2 incidents order by activity._
- [ ] **M04-17** Sort Past by most recently resolved and keep every card the same compact size. _Refs: rule 3; E37._ _Done when: ten active incidents stay in order with the same card layout._

### Step 5: Role-aware actions and empty states
- [ ] **M04-18** Show the prominent "Declare incident" button to Commander and Responder only, with no change controls for Viewers, and keep cards and rows read-only so they only open the incident. _Refs: FR-10; rules 7, 11; N7._ _Done when: Meera sees the button, Neha does not, and no card changes anything._
- [ ] **M04-19** Add "No active incidents 🎉" (with the Declare button for Commander and Responder, text only for Viewers) and "No past incidents yet." _Refs: E36._ _Done when: both empty states show with the right role handling._

### Step 6: Search and severity filter on Past
- [ ] **M04-20** Add the search box (title or system name, ignoring capitals) and the severity filter, usable together, on Past only. _Refs: FR-9 (Should); rule 8._ _Done when: "search" finds the sample and the SEV1 filter hides it._
- [ ] **M04-21** Show "No past incidents match. Clear the search to see all." and a "Clear search" button. _Refs: FR-9._ _Done when: an empty result shows the message and Clear restores the list._

### Step 7: Live changes without refresh
- [!] **M04-22** Make both lists change on their own when someone declares, updates, changes status or severity, resolves or reopens. _Refs: FR-11; rule 10._ _Done when: Neha's open Dashboard changes with no refresh when Arjun changes the live incident._ _Blocked by: Module 13._
- [!] **M04-23** Move resolved incidents to Past and reopened ones back to Active in their sorted place, and keep "x min ago" counting. _Refs: N8; FR-6._ _Done when: resolving shows the incident under Past with a duration, and reopening returns it to Active._ _Blocked by: Module 13, Module 11._
- [!] **M04-24** Keep the tapped card stable while the list re-sorts, and keep showing the last known view if the connection is lost. _Refs: N1; SPEC 5 failure paths._ _Done when: a card tapped during a re-sort opens the right incident and a lost connection leaves no blank screen._ _Blocked by: Module 13._

### Step 8: Update overdue marker
- [ ] **M04-25** Show "Update overdue" when the next update due time has passed with no newer update, without hiding severity, title or Commander. _Refs: E17 (Should); rules 9, 12._ _Done when: the live sample card shows the marker after its due time._
- [!] **M04-26** Clear the marker when a new update is posted. _Refs: FR-28; rule 9._ _Done when: the marker disappears after Priya posts an update._ _Blocked by: Module 08._

### Step 9: Phone layout
- [ ] **M04-27** Make the page a single column: full-width Declare button, stacked cards (badge and title first, then commander and status), wrapping systems. _Refs: SPEC 6 phone._ _Done when: all key facts show with no sideways scrolling._
- [ ] **M04-28** Lay out past rows with badge and title on one line, date and duration beneath, and stack the search and filter above the list. _Refs: SPEC 6 phone; E39._ _Done when: past rows and filters read cleanly on a phone-size window._

## C. Test tasks

**After Step 1**
- [ ] **M04-29** Run scenario 3 (Card fields): view the live incident card. _Refs: FR-7._ _Done when: it shows the title, "SEV1 · Critical", Identified, Payments and Database/Storage, "Commander: Priya Nair", time since declared and the latest update in short._
- [ ] **M04-30** Run scenario 14 (Refresh): refresh the Dashboard. _Refs: E41._ _Done when: the same incidents appear._

**After Step 2**
- [ ] **M04-31** Run scenario 5 (Past incident): view Past incidents. _Refs: FR-8._ _Done when: "Search results slow for some users" shows SEV3 · Minor, its date and its duration._

**After Step 3**
- [ ] **M04-32** Run scenario 4 (No commander): view an incident with no Commander. _Refs: FR-7, E3._ _Done when: its card shows "⚠ No commander"._

**After Step 4**
- [ ] **M04-33** Run scenario 1 (Order of cards): declare a SEV2 next to the live SEV1. _Refs: FR-6._ _Done when: SEV1 is first, SEV2 second._
- [ ] **M04-34** Run scenario 2 (Same severity, recency): with two SEV2 incidents, give one a new update. _Refs: FR-6, E37._ _Done when: it moves above the other._
- [ ] **M04-35** Run scenario 12 (Many incidents): create ten active incidents. _Refs: E37._ _Done when: they stay in severity-then-recency order and each card has the same layout._

**After Step 5**
- [ ] **M04-36** Run scenario 7 (Declare button by role): view the Dashboard as Meera, then as Neha. _Refs: FR-10, E32._ _Done when: Meera sees "Declare incident" and Neha does not._
- [ ] **M04-37** Run scenario 8 (Empty state): resolve every incident, then open the Dashboard as a Commander (or use a temporary empty set). _Refs: E36._ _Done when: "No active incidents 🎉" shows with the Declare button._

**After Step 6**
- [ ] **M04-38** Run scenario 6 (Search and filter): type "search", then pick SEV1. _Refs: FR-9._ _Done when: the sample matches the search and disappears under the SEV1 filter._

**After Step 7**
- [!] **M04-39** Run scenario 9 (Live change): Neha has the Dashboard open while Arjun changes the live incident's status. _Refs: FR-11, demo step 9._ _Done when: her card changes with no refresh._ _Blocked by: Module 13._
- [!] **M04-40** Run scenario 11 (Resolved moves): Arjun resolves the live incident. _Refs: FR-6, FR-8._ _Done when: it leaves Active and appears under Past with a duration._ _Blocked by: Module 11, Module 13._

**After Step 8**
- [!] **M04-41** Run scenario 10 (Overdue marker): let the live incident's next update due pass, then have Priya post an update. _Refs: E17, FR-28._ _Done when: "Update overdue" shows, then disappears after her update._ _Blocked by: Module 08._

**After Step 9**
- [ ] **M04-42** Run scenario 13 (Phone view): open the Dashboard in a phone-size window. _Refs: E39._ _Done when: a single column shows the Declare button and cards with all key facts, with no sideways scrolling._

## D. Wrap-up tasks

**Tick every SPEC "Done when" item**
- [ ] **M04-43** Tick: Live SEV1 incident is first; resolved SEV3 shows under Past with duration. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-44** Tick: Cards show every field listed in FR-7. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-45** Tick: Viewer has no Declare button. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-46** Tick: Empty state appears when there are no active incidents. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-47** Tick: Another person's change appears without a manual refresh. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-48** Tick: Search and severity filter work on past incidents (Should). _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-49** Tick: "Update overdue" marker appears and clears correctly (Should). _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M04-50** Tick: Phone-size layout is a single readable column. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._

**Hand-off checks (what this module exposes)**
- [ ] **M04-51** Check the "Declare incident" entry point on the Dashboard works for Module 05. _Refs: PLAN section 4._ _Done when: pressing it opens the declare screen._
- [ ] **M04-52** Check each card and row is a way into the incident page for Module 06. _Refs: PLAN section 4._ _Done when: each opens the right incident._
- [ ] **M04-53** Check nothing is written from the Dashboard: no timeline entries and no data changes. _Refs: PLAN section 4._ _Done when: using every Dashboard control leaves all incident records unchanged._
- [ ] **M04-54** Check the severity badge and four-step status indicator can be reused by Modules 06 and 10 (with Module 14). _Refs: PLAN section 4._ _Done when: another module shows the same badge and indicator without copying them._

**Close-out**
- [ ] **M04-55** Record any new questions under the SPEC "Open points". _Refs: SPEC 15._ _Done when: every question raised during the work is listed there._
- [ ] **M04-56** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: PLAN section 8._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 8 |
| B. Build tasks | 20 |
| C. Test tasks | 14 |
| D. Wrap-up tasks | 14 |
| **Total** | **56** |

**Blocked / waiting**
- M04-22, M04-24, M04-39: waiting for Module 13.
- M04-23, M04-40: waiting for Modules 11 and 13.
- M04-26, M04-41: waiting for Module 08.

**Notes:** No technology decision is listed in the PLAN for this module. Steps 1 to 6 can be built without Module 13; Step 7 is its own milestone. Tests 12 and 33-34 use temporary incidents until Module 05 exists. The task count is above the usual range because every scenario, done-when item and hand-off needs its own task.
