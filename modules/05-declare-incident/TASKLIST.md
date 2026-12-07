# Task list: Module 05, Declare Incident

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 62 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M05-01** Confirm Module 01 is done: severity names, definitions and colours; six systems with owning team; status "Investigating"; field limits. _Refs: PLAN section 2._ _Done when: all of these can be read from Module 01._
- [ ] **M05-02** Confirm Module 02 is done: the signed-in person and role, and Viewer refusal for the declare address. _Refs: PLAN section 2._ _Done when: the role can be asked for the declare form._
- [ ] **M05-03** Confirm Module 03 is done: the way to add timeline entries and the standard wording for "declared" and "took command". _Refs: PLAN section 2._ _Done when: an entry can be added in the standard wording._
- [ ] **M05-04** Confirm Module 13 behaviours (double-submit protection, "Not sent" with text kept, live check) will be available before Step 7; earlier steps do not need them. _Refs: E4, E21._ _Done when: the Module 13 status is known and Step 7 is planned for it._
- [ ] **M05-05** Confirm that until Module 06 exists, landing after declaring goes to a simple placeholder incident view. _Refs: SPEC open point 3._ _Done when: a placeholder view exists or is planned for this._
- [ ] **M05-06** Confirm D12 numbers for this module: title 120, description 2000, customer impact 500. _Refs: SPEC open point 1._ _Done when: the user agrees, or the defaults are noted as used._
- [ ] **M05-07** Confirm D10 (demo-only switch to turn skills off): default is yes, so the form must work fully with the assistant buttons off or failing; also note D3 does not apply here (Take command at declaration happens only when no one holds command). _Refs: G7._ _Done when: the user agrees, or the defaults are noted as used._
- [ ] **M05-08** Confirm the proposed defaults: no pre-selected severity; "similar" means sharing at least one system with a not-yet-resolved incident; landing on the new incident page; Cancel asks for confirmation only when something has been typed. _Refs: SPEC open points 2, 3, 4, 6._ _Done when: the user agrees, or the defaults are noted as used._
- [ ] **M05-09** Raise question: the took-command entry wording must match Module 06's wording ("[name] took command"); confirm against Module 03's catalogue. _Refs: SPEC open point 5._ _Done when: one wording is agreed and recorded under SPEC "Open points"._

## B. Build tasks

### Step 1: Smallest working declare
- [ ] **M05-10** Build the form with only the four required fields (title, what we see, severity as four choices, systems as a tick list) and the "Declare incident" and "Cancel" buttons. _Refs: FR-12; rules 2, 14._ _Done when: the form shows only those four fields plus the buttons._
- [ ] **M05-11** On submit, create the incident as Investigating, reported by the signed-in person, with the declared time, then send the person to the new incident. _Refs: FR-13; rule 5._ _Done when: the new incident exists with those facts and appears on the Dashboard._

### Step 2: First timeline entry
- [ ] **M05-12** On every declaration, add "Incident declared by [name] at [time], severity [X]." through Module 03. _Refs: FR-15; rule 8._ _Done when: the first timeline entry of a new incident reads correctly._
- [ ] **M05-13** Check the entry matches the standard catalogue wording and shows the time in each viewer's own zone. _Refs: SPEC 10._ _Done when: two viewers in different zones each see their own local time._

### Step 3: Severity definitions, counters and limits
- [ ] **M05-14** Show each severity as a large choice with colour, label and one-line definition from Module 01, with nothing pre-selected, plus the hint "Not sure? Pick your best guess. A Commander can change it any time." _Refs: E7; rule 4._ _Done when: all four levels show colour, label and definition._
- [ ] **M05-15** Add the counters ("0 / 120", "0 / 2000", "0 / 500") and cut over-long pasted text with "Your text was shortened to [limit] characters." _Refs: E5; rule 12; D12._ _Done when: 5,000 pasted characters stop at 2000 with the message and the layout holds._
- [ ] **M05-16** Add the optional Customer impact field and trim leading and trailing spaces from the title when saved. _Refs: N5._ _Done when: impact can be left empty, and a title with end spaces is saved trimmed._

### Step 4: Missing fields called out
- [ ] **M05-17** When anything required is missing or only spaces, create nothing and show "Please fix the items marked below." plus the plain message for each missing field. _Refs: E1; rules 2, 3; N4._ _Done when: an empty form lists all four plain messages and nothing is created._
- [ ] **M05-18** Mark each missing field, select the first one, and keep all typed text. _Refs: Flow D._ _Done when: with a title typed and no system chosen, only the system is called out and the title remains._

### Step 5: Commander status and "Take command now"
- [ ] **M05-19** For Commanders show "Take command now", ticked by default; if ticked, the Commander becomes the incident's Commander and "[name] took command" is added to the timeline. _Refs: FR-16; rule 9._ _Done when: Arjun's incident shows him as Commander with both entries on the timeline._
- [ ] **M05-20** For Responders show "No Commander yet. A Commander can take command after you declare."; with no Commander (Responder, or Commander unticked) show "⚠ Commander needed" on the new incident and hand the take-command entry point to Module 06. _Refs: rule 10; E3; N9._ _Done when: the banner shows in both no-Commander cases._

### Step 6: Duplicate warning that never blocks
- [ ] **M05-21** As soon as a ticked system is also affected by a not-yet-resolved incident, show "A similar active incident exists: [title]. Open it instead?" under the systems list, one line per incident, each with a link that opens in a new window. _Refs: FR-14; rules 6, 7; N2._ _Done when: ticking Payments names "Checkout payments failing" and the link keeps typed text safe._
- [ ] **M05-22** Remove the warning when the system is unticked, show none for Resolved incidents or unrelated systems, and make sure the person can always continue. _Refs: E2; N3, N10._ _Done when: the warning never blocks submitting and disappears correctly._

### Step 7: Reliability on submit
- [!] **M05-23** Disable the button and show "Declaring..." while sending, so a quick double press creates exactly one incident. _Refs: E4; rule 11._ _Done when: a double press creates one incident, even on a slow send._ _Blocked by: Module 13._
- [!] **M05-24** On a failed send show "Not sent. Your text is still here. Please try again.", and keep typed text when sign-in has ended (with Modules 02 and 13). _Refs: E20, E21; N7._ _Done when: the form stays filled after a failure and after re-sign-in._ _Blocked by: Module 13._
- [ ] **M05-25** Ask "Discard what you've typed?" (Keep editing / Discard) when leaving a form that has typed text. _Refs: N6._ _Done when: leaving an empty form asks nothing and leaving a typed form asks._
- [!] **M05-26** Update the duplicate warning live on an open form when someone else declares. _Refs: N1._ _Done when: a warning appears on an open form without a refresh._ _Blocked by: Module 13._

### Step 8: Viewer refusal and assistant buttons
- [ ] **M05-27** Hide the form from Viewers, including via a direct link, showing the refusal message and "Back to dashboard". _Refs: E6; rule 1._ _Done when: Neha sees the refusal and no form._
- [ ] **M05-28** Reserve places for the three optional assistant buttons (Suggest severity, Suggest impact wording, Seen this before?), shown only when Modules 16 and 17 exist, and make any failure leave the form unaffected. _Refs: rule 13; N8; G7; D10._ _Done when: declaring works fully with the buttons absent, off or failing._

### Step 9: Phone layout and final walk-through
- [ ] **M05-29** Make the form one column with full-width severity and system choices, counters under boxes, a reachable full-width "Declare incident" button and no sideways scrolling. _Refs: SPEC 6 phone; Module 14._ _Done when: a phone-size window shows all fields and the button comfortably._
- [ ] **M05-30** Run the whole form as Meera (Responder), Arjun (Commander) and Neha (Viewer) on phone and desktop. _Refs: scenarios 1 to 17._ _Done when: every scenario in section C passes for each role it covers._

## C. Test tasks

**After Step 1**
- [ ] **M05-31** Run scenario 1 (Quick declare): as Meera, fill only title, what she sees, severity and one system, then declare. _Refs: FR-12._ _Done when: the incident exists with only the required fields and few taps._

**After Step 2**
- [ ] **M05-32** Run scenario 12 (First timeline entry): declare any incident and open its timeline. _Refs: FR-15._ _Done when: the first entry reads "Incident declared by [name] at [time], severity [X]."_

**After Step 3**
- [ ] **M05-33** Run scenario 5 (Severity definitions): view the form. _Refs: E7, FR-12._ _Done when: each level shows colour, label and one-line definition._
- [ ] **M05-34** Run scenario 14 (Long text): paste 5,000 characters into What we see. _Refs: E5._ _Done when: the text is cut at 2000 with a message, the counter reads 2000 / 2000 and the page looks normal._

**After Step 4**
- [ ] **M05-35** Run scenario 2 (Missing fields named): press "Declare incident" on an empty form. _Refs: E1, FR-12._ _Done when: nothing is created and the four plain messages appear._
- [ ] **M05-36** Run scenario 3 (Partly filled keeps text): type a title, choose no system, submit. _Refs: E1._ _Done when: only the system is called out and the title remains._
- [ ] **M05-37** Run scenario 4 (Spaces only): enter a title of spaces and submit. _Refs: E1._ _Done when: the title is called out as missing._

**After Step 5**
- [ ] **M05-38** Run scenario 9 (Responder declares): declare as Meera. _Refs: FR-13, FR-16, E3._ _Done when: status is Investigating, "Reported by" is Meera and "⚠ Commander needed" shows._
- [ ] **M05-39** Run scenario 10 (Commander declares): declare as Arjun with the box ticked. _Refs: FR-16._ _Done when: he is Commander and the timeline shows the declaration and that he took command._
- [ ] **M05-40** Run scenario 11 (Commander unticks): declare as Arjun with "Take command now" unticked. _Refs: FR-16._ _Done when: the incident has no Commander and shows the banner._

**After Step 6**
- [ ] **M05-41** Run scenario 6 (Duplicate warning and continue): with Priya's SEV1 Payments incident active, Meera ticks Payments, continues and declares. _Refs: FR-14, E2._ _Done when: the warning shows and the incident is still created._
- [ ] **M05-42** Run scenario 7 (No warning for unrelated system): tick only Notifications. _Refs: FR-14._ _Done when: no warning appears._
- [ ] **M05-43** Run scenario 8 (Warning for Database/Storage too): tick Database/Storage. _Refs: FR-14._ _Done when: the warning names the same incident._

**After Step 7**
- [!] **M05-44** Run scenario 13 (Double click): double click "Declare incident". _Refs: E4._ _Done when: exactly one new incident exists._ _Blocked by: Module 13._
- [!] **M05-45** Run scenario 16 (Not sent): make the connection fail on submit. _Refs: E21._ _Done when: "Not sent" shows and all typed text remains._ _Blocked by: Module 13._

**After Step 8**
- [ ] **M05-46** Run scenario 15 (Viewer refused): as Neha, look for the Declare button, then open the declare address directly. _Refs: E6, FR-10._ _Done when: no button shows and the refusal message appears with no form._
- [ ] **M05-47** Run scenario 17 (Assistant unavailable): make the assistant buttons fail or turn them off. _Refs: G7._ _Done when: declaring still works._

## D. Wrap-up tasks

**Tick every SPEC "Done when" item**
- [ ] **M05-48** Tick: Declare takes well under 30 seconds with only the required fields. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-49** Tick: Missing required fields are called out by name. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-50** Tick: Choosing Payments while the SEV1 Payments incident is active shows the warning; continuing still works. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-51** Tick: Responder-declared incident shows "⚠ Commander needed"; Commander-declared offers "Take command now". _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-52** Tick: First timeline entry exists; double-click creates only one incident. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-53** Tick: Viewers cannot open or submit the form. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-54** Tick: Counters and limits work; long text never breaks the layout. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M05-55** Tick: Severity definitions appear beside each level. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._

**Hand-off checks (what this module exposes)**
- [ ] **M05-56** Check new incidents appear on the Dashboard without refresh (Module 04). _Refs: PLAN section 4._ _Done when: a newly declared incident shows as a card with no refresh._
- [ ] **M05-57** Check the new incident record holds Investigating, reported by, declared time, severity, systems and optional impact. _Refs: PLAN section 4._ _Done when: Module 06 can read every one._
- [ ] **M05-58** Check the "⚠ Commander needed" state and the entry point where a Commander takes command are available to Module 06. _Refs: PLAN section 4._ _Done when: Module 06 can show the banner and offer take command._
- [ ] **M05-59** Check the first timeline entry and, for Commanders who take command, the took-command entry are on the timeline. _Refs: PLAN section 4._ _Done when: both entries read in the standard wording._
- [ ] **M05-60** Check reserved places for the three assistant buttons exist for Modules 16 and 17. _Refs: PLAN section 4._ _Done when: adding a button later needs no layout change._

**Close-out**
- [ ] **M05-61** Record any new questions under the SPEC "Open points". _Refs: SPEC 15._ _Done when: every question raised during the work is listed there._
- [ ] **M05-62** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: PLAN section 8._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 9 |
| B. Build tasks | 21 |
| C. Test tasks | 17 |
| D. Wrap-up tasks | 15 |
| **Total** | **62** |

**Blocked / waiting**
- M05-23, M05-24, M05-26, M05-44, M05-45: waiting for Module 13.

**Notes:** The Done-when wording for M05-48 is copied from the SPEC as required. Scenarios 9 to 11 need Module 06's incident page for the banner and roles; use the placeholder view until then. The task count is above the usual range because every scenario, done-when item and hand-off needs its own task.
