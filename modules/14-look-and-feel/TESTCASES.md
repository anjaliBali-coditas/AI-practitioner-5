# Test cases: Module 14, Look & Feel and Ease of Use

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 12 |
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
| TC-14-01 | The Dashboard with sample data | Edge case | Section 9, E39 | Not run |
| TC-14-02 | The live incident (status Identified) | Functional | Section 9 | Not run |
| TC-14-03 | Arjun moves status back to Investigating | Edge case | E11, Section 9 | Not run |
| TC-14-04 | Meera opens the incident | Edge case | E39 | Not run |
| TC-14-05 | A first-time person opens Declare incident | Edge case | E1, E7 | Not run |
| TC-14-06 | 2200 characters are pasted into the description | Edge case | E5 | Not run |
| TC-14-07 | The time on any card | Edge case | E19 | Not run |
| TC-14-08 | There are no active incidents | Permission | E36, FR-10, permission | Not run |
| TC-14-09 | Neha (Viewer) opens an incident | Permission | E32, permission | Not run |
| TC-14-10 | A skill result | Functional | - | Not run |
| TC-14-11 | Keyboard only | Functional | Section 9 | Not run |
| TC-14-12 | The Resolve with open actions, Withdraw and Reopen actions | Functional | Section 9 | Not run |

## Test cases

### TC-14-01: The Dashboard with sample data
- **Spec scenario:** Scenario 1
- **Type:** Edge case
- **Covers:** Section 9, E39
- **People involved:** Any signed-in person
- **Given:** The Dashboard with sample data.
- **Then:** Every severity badge shows both its colour and its label, for example "SEV1 · Critical" on "Checkout payments failing"..
- **Status:** Not run
- **Notes:** 

### TC-14-02: The live incident (status Identified)
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** Section 9
- **People involved:** Any signed-in person
- **Given:** The live incident (status Identified)
- **Then:** The step indicator highlights "Identified" with the word "Current", and "Investigating" shows as passed..
- **Status:** Not run
- **Notes:** 

### TC-14-03: Arjun moves status back to Investigating
- **Spec scenario:** Scenario 3
- **Type:** Edge case
- **Covers:** E11, Section 9
- **People involved:** Commander (Arjun)
- **Given:** Arjun moves status back to Investigating.
- **Then:** Only "Investigating" is highlighted..
- **Status:** Not run
- **Notes:** 

### TC-14-04: Meera opens the incident
- **Spec scenario:** Scenario 4
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Responder (Meera)
- **Given:** A phone-size window.
- **When:** Meera opens the incident.
- **Then:** She sees title, severity, status and commander without scrolling, and Actions and Timeline without sideways scrolling..
- **Status:** Not run
- **Notes:** 

### TC-14-05: A first-time person opens Declare incident
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** E1, E7
- **People involved:** Any signed-in person
- **Given:** A first-time person opens Declare incident.
- **Then:** Each severity level has a one-line definition and a missing title shows a plain message beside the field..
- **Status:** Not run
- **Notes:** 

### TC-14-06: 2200 characters are pasted into the description
- **Spec scenario:** Scenario 6
- **Type:** Edge case
- **Covers:** E5
- **People involved:** Any signed-in person
- **Given:** 2200 characters are pasted into the description.
- **Then:** The counter says it is over the limit, the layout holds, and the text is not cut..
- **Status:** Not run
- **Notes:** 

### TC-14-07: The time on any card
- **Spec scenario:** Scenario 7
- **Type:** Edge case
- **Covers:** E19
- **People involved:** Any signed-in person
- **Given:** The time on any card.
- **Then:** Hovering or tapping shows the exact local time with zone..
- **Status:** Not run
- **Notes:** 

### TC-14-08: There are no active incidents
- **Spec scenario:** Scenario 8
- **Type:** Permission
- **Covers:** E36, FR-10, permission
- **People involved:** Responder (Meera), Viewer (Neha)
- **Given:** There are no active incidents.
- **Then:** "No active incidents 🎉" shows with a Declare button for Meera and no button for Neha..
- **Status:** Not run
- **Notes:** 

### TC-14-09: Neha (Viewer) opens an incident
- **Spec scenario:** Scenario 9
- **Type:** Permission
- **Covers:** E32, permission
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer) opens an incident.
- **Then:** No edit, post, declare or drafting controls show..
- **Status:** Not run
- **Notes:** 

### TC-14-10: A skill result
- **Spec scenario:** Scenario 10
- **Type:** Functional
- **Covers:** See the spec scenario
- **People involved:** Any signed-in person
- **Given:** A skill result.
- **Then:** "Drafted by assistant" is visible. (Module 15)
- **Status:** Not run
- **Notes:** 

### TC-14-11: Keyboard only
- **Spec scenario:** Scenario 11
- **Type:** Functional
- **Covers:** Section 9
- **People involved:** Any signed-in person
- **Given:** Keyboard only.
- **Then:** A person can declare an incident and post an update with clear focus shown..
- **Status:** Not run
- **Notes:** 

### TC-14-12: The Resolve with open actions, Withdraw and Reopen actions
- **Spec scenario:** Scenario 12
- **Type:** Functional
- **Covers:** Section 9
- **People involved:** Any signed-in person
- **Given:** The Resolve with open actions, Withdraw and Reopen actions.
- **Then:** Each asks for confirmation; "Post update" does not..
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E5 | Very long text pasted | Should | TC-14-06 |
| E19 | Time zones | Should | TC-14-07 |
| E39 | Phone-size screen | Must | TC-14-01, TC-14-04 |
| E36 | No incidents at all | Must | TC-14-08 |
| E37 | Many active incidents | Should | **Not named by any test case** |
| N14-1 | Many systems on one card | Should | **Not named by any test case** |
| N14-2 | Very long single word or link | Should | **Not named by any test case** |
| N14-3 | Text enlarged by the person | Should | **Not named by any test case** |
| N14-4 | Viewer on a phone | Could | **Not named by any test case** |
| N14-5 | Two badges in a row (for example overdue and no commander) | Should | **Not named by any test case** |

