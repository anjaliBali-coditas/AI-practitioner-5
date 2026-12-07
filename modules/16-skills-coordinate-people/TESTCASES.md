# Test cases: Module 16, Skills: Coordinate People

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 14 |
| **Status** | Not run |

## How to use this file
- Each test case expands one scenario from SPEC section 12 into Given / When / Then. The scenario's own id (for example "Scenario 3" or "T3") is shown so TASKLIST.md and PLAN.md references still work.
- Set each case's **Status** to Pass, Fail or Blocked as you run it, and write what you saw under **Notes**. Update the table below to match.
- Use the sample data in Module 01 (Priya Nair and Arjun Mehta are Commanders, Meera Iyer and Karan Shah are Responders, Neha Kapoor is a Viewer; the live "Checkout payments failing" incident and the resolved "Search results slow for some users" incident).
- Where a case needs a later module, mark it Blocked and say which.
- If the spec and a test case disagree, the spec wins; fix this file.

## Index
| ID | Title | Type | Covers | Status |
|---|---|---|---|---|
| TC-16-01 | She selects Catch me up on Checkout payments failing | Permission | SK03, G6 | Not run |
| TC-16-02 | She opens the same incident | Permission | SK03, SE10 | Not run |
| TC-16-03 | Anyone selects Catch me up | Edge case | SK03, SE1 | Not run |
| TC-16-04 | The command is taken | Skill | SK03 | Not run |
| TC-16-05 | Suggest severity advises SEV2 | Edge case | SK01, SE11 | Not run |
| TC-16-06 | The person selects Use this | Skill | SK01, G1 | Not run |
| TC-16-07 | They reopen the page without editing the impact | Edge case | SK01, SE11 | Not run |
| TC-16-08 | They view the advice | Permission | SK01, G6 | Not run |
| TC-16-09 | A Commander selects Suggest people | Skill | SK02 | Not built |
| TC-16-10 | Names are suggested | Permission | SK02, A2 | Not built |
| TC-16-11 | A Responder opens the page | Skill | SK04 | Not built |
| TC-16-12 | Any button is selected | Edge case | SE3, G7 | Not run |
| TC-16-13 | Priya changes status | Permission | SE6 | Not run |
| TC-16-14 | Suggest severity runs | Edge case | G10, SE5 | Not run |

## Test cases

### TC-16-01: She selects Catch me up on Checkout payments failing
- **Spec scenario:** T1
- **Type:** Permission
- **Covers:** SK03, G6
- **People involved:** Responder (Meera)
- **Given:** Meera is signed in.
- **When:** She selects Catch me up on Checkout payments failing.
- **Then:** A seven-line briefing shows SEV1 · Critical, Identified, who is doing what, 2 open incident actions with the overdue one named, last update 14:32, tagged "Drafted by assistant".
- **Status:** Not run
- **Notes:** 

### TC-16-02: She opens the same incident
- **Spec scenario:** T2
- **Type:** Permission
- **Covers:** SK03, SE10
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **When:** She opens the same incident.
- **Then:** Catch me up is shown and works; Suggest severity, Suggest people and the staffing banner are not shown.
- **Status:** Not run
- **Notes:** 

### TC-16-03: Anyone selects Catch me up
- **Spec scenario:** T3
- **Type:** Edge case
- **Covers:** SK03, SE1
- **People involved:** Commander
- **Given:** A brand-new incident with no Commander.
- **When:** Anyone selects Catch me up.
- **Then:** It says "⚠ No commander", "No findings recorded yet", "No update posted yet" and invents nothing.
- **Status:** Not run
- **Notes:** 

### TC-16-04: The command is taken
- **Spec scenario:** T4
- **Type:** Skill
- **Covers:** SK03
- **People involved:** Commander (Arjun)
- **Given:** Arjun takes command.
- **When:** The command is taken.
- **Then:** The briefing opens once; closing it changes nothing.
- **Status:** Not run
- **Notes:** 

### TC-16-05: Suggest severity advises SEV2
- **Spec scenario:** T5
- **Type:** Edge case
- **Covers:** SK01, SE11
- **People involved:** Commander
- **Given:** A Commander has set SEV1.
- **When:** Suggest severity advises SEV2.
- **Then:** The panel shows "This is advice only; your choice stands." and the severity stays SEV1 until the Commander uses it.
- **Status:** Not run
- **Notes:** 

### TC-16-06: The person selects Use this
- **Spec scenario:** T6
- **Type:** Skill
- **Covers:** SK01, G1
- **People involved:** Any signed-in person
- **Given:** The Declare form.
- **When:** The person selects Use this.
- **Then:** Only the form's severity field changes; no incident exists until they submit.
- **Status:** Not run
- **Notes:** 

### TC-16-07: They reopen the page without editing the impact
- **Spec scenario:** T7
- **Type:** Edge case
- **Covers:** SK01, SE11
- **People involved:** Any signed-in person
- **Given:** The person discarded the advice.
- **When:** They reopen the page without editing the impact.
- **Then:** No new advice appears; after the impact is edited the hint appears again.
- **Status:** Not run
- **Notes:** 

### TC-16-08: They view the advice
- **Spec scenario:** T8
- **Type:** Permission
- **Covers:** SK01, G6
- **People involved:** Commander, Responder
- **Given:** A Responder on the incident page.
- **When:** They view the advice.
- **Then:** Use this is not offered and the line "Only a Commander can change severity." appears.
- **Status:** Not run
- **Notes:** 

### TC-16-09: A Commander selects Suggest people
- **Spec scenario:** T9
- **Type:** Skill
- **Covers:** SK02
- **People involved:** Commander
- **Given:** Checkout payments failing.
- **When:** A Commander selects Suggest people.
- **Then:** Payments Team and Platform Team with their stored on-call contacts are named.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-16-10: Names are suggested
- **Spec scenario:** T10
- **Type:** Permission
- **Covers:** SK02, A2
- **People involved:** Commander, Viewer
- **Given:** A Scribe role is open.
- **When:** Names are suggested.
- **Then:** No Viewer is named; no one is assigned until the Commander confirms.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-16-11: A Responder opens the page
- **Spec scenario:** T11
- **Type:** Skill
- **Covers:** SK04
- **People involved:** Responder
- **Given:** No Scribe for 10 minutes.
- **When:** A Responder opens the page.
- **Then:** The banner names the gap; after Dismiss it does not return for that gap.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-16-12: Any button is selected
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** SE3, G7
- **People involved:** Any signed-in person
- **Given:** Skills are unavailable.
- **When:** Any button is selected.
- **Then:** The friendly message shows and declaring, severity change and role assignment still work.
- **Status:** Not run
- **Notes:** 

### TC-16-13: Priya changes status
- **Spec scenario:** T13
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Commander (Priya)
- **Given:** The panel is open.
- **When:** Priya changes status.
- **Then:** "Incident has changed since this was drafted: refresh?" appears.
- **Status:** Not run
- **Notes:** 

### TC-16-14: Suggest severity runs
- **Spec scenario:** T14
- **Type:** Edge case
- **Covers:** G10, SE5
- **People involved:** Any signed-in person
- **Given:** The description contains a password-like text.
- **When:** Suggest severity runs.
- **Then:** A warning appears and the text is not repeated.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Incident just declared, almost empty | Must | TC-16-03 |
| SE2 | Output wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill slow or unavailable | Must | TC-16-12 |
| SE6 | Incident changes while panel is open | Should | TC-16-13 |
| SE7 | Two people use the same skill at once | Should | **Not named by any test case** |
| SE8 | Same skill used repeatedly | Should | **Not named by any test case** |
| SE10 | Viewer tries SK01, SK02 or SK04 | Must | TC-16-02 |
| SE11 | Advisor disagrees with the Commander | Must | TC-16-05, TC-16-07 |

