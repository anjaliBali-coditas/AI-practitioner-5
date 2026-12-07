# Test cases: Module 05, Declare Incident

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 17 |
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
| TC-05-01 | Quick declare | Functional | Goal of Sec 1, FR-12 | Not run |
| TC-05-02 | Missing fields named | Edge case | E1, FR-12 | Not run |
| TC-05-03 | Partly filled keeps text | Edge case | E1 | Not run |
| TC-05-04 | Spaces only | Edge case | E1 | Not run |
| TC-05-05 | Severity definitions | Edge case | E7, FR-12 | Not run |
| TC-05-06 | Duplicate warning and continue | Edge case | FR-14, E2 | Not run |
| TC-05-07 | No warning for unrelated system | Functional | FR-14 | Not run |
| TC-05-08 | Warning for Database/Storage too | Functional | FR-14 | Not run |
| TC-05-09 | Responder declares | Edge case | FR-13, FR-16, E3 | Not run |
| TC-05-10 | Commander declares | Functional | FR-16 | Not run |
| TC-05-11 | Commander unticks | Functional | FR-16 | Not run |
| TC-05-12 | First timeline entry | Functional | FR-15 | Not run |
| TC-05-13 | Double click | Edge case | E4 | Not run |
| TC-05-14 | Long text | Edge case | E5 | Not run |
| TC-05-15 | Viewer refused | Permission | E6, FR-10 | Not run |
| TC-05-16 | Not sent | Edge case | E21 (Module 13) | Not run |
| TC-05-17 | Assistant unavailable | Skill | G7 | Not run |

## Test cases

### TC-05-01: Quick declare
- **Spec scenario:** Scenario 1
- **Type:** Functional
- **Covers:** Goal of Sec 1, FR-12
- **People involved:** Responder (Meera)
- **Given:** Meera on the form.
- **When:** She fills only title, what she sees, severity and one system, presses "Declare incident"
- **Then:** The incident exists in under 30 seconds of work.
- **Status:** Not run
- **Notes:** 

### TC-05-02: Missing fields named
- **Spec scenario:** Scenario 2
- **Type:** Edge case
- **Covers:** E1, FR-12
- **People involved:** Any signed-in person
- **Given:** An empty form.
- **When:** "Declare incident" is pressed.
- **Then:** Nothing is created and the messages "Please add a title.", "Please describe what you see.", "Please choose a severity.", "Please choose at least one affected system." appear.
- **Status:** Not run
- **Notes:** 

### TC-05-03: Partly filled keeps text
- **Spec scenario:** Scenario 3
- **Type:** Edge case
- **Covers:** E1
- **People involved:** Any signed-in person
- **Given:** A title typed but no system chosen.
- **When:** Submitted.
- **Then:** Only the system is called out and the title remains.
- **Status:** Not run
- **Notes:** 

### TC-05-04: Spaces only
- **Spec scenario:** Scenario 4
- **Type:** Edge case
- **Covers:** E1
- **People involved:** Any signed-in person
- **Given:** A title of spaces.
- **When:** Submitted.
- **Then:** The title is called out as missing.
- **Status:** Not run
- **Notes:** 

### TC-05-05: Severity definitions
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** E7, FR-12
- **People involved:** Any signed-in person
- **Given:** The form.
- **Then:** Each of the four levels shows its colour, label and one-line definition.
- **Status:** Not run
- **Notes:** 

### TC-05-06: Duplicate warning and continue
- **Spec scenario:** Scenario 6
- **Type:** Edge case
- **Covers:** FR-14, E2
- **People involved:** Commander (Priya), Responder (Meera)
- **Given:** Priya's SEV1 Payments incident is active.
- **When:** Meera ticks Payments.
- **Then:** "A similar active incident exists: Checkout payments failing. Open it instead?" appears; when she continues and declares, then the incident is created.
- **Status:** Not run
- **Notes:** 

### TC-05-07: No warning for unrelated system
- **Spec scenario:** Scenario 7
- **Type:** Functional
- **Covers:** FR-14
- **People involved:** Any signed-in person
- **Given:** Only Notifications is ticked.
- **Then:** No warning appears.
- **Status:** Not run
- **Notes:** 

### TC-05-08: Warning for Database/Storage too
- **Spec scenario:** Scenario 8
- **Type:** Functional
- **Covers:** FR-14
- **People involved:** Any signed-in person
- **Given:** Database/Storage is ticked.
- **Then:** The warning names the same incident.
- **Status:** Not run
- **Notes:** 

### TC-05-09: Responder declares
- **Spec scenario:** Scenario 9
- **Type:** Edge case
- **Covers:** FR-13, FR-16, E3
- **People involved:** Responder (Meera), Commander
- **Given:** Meera declares.
- **Then:** Status is Investigating, "Reported by" is Meera, and "⚠ Commander needed" shows.
- **Status:** Not run
- **Notes:** 

### TC-05-10: Commander declares
- **Spec scenario:** Scenario 10
- **Type:** Functional
- **Covers:** FR-16
- **People involved:** Commander (Arjun)
- **Given:** Arjun declares with the box ticked by default.
- **Then:** He is Commander and the timeline shows the declaration and that he took command.
- **Status:** Not run
- **Notes:** 

### TC-05-11: Commander unticks
- **Spec scenario:** Scenario 11
- **Type:** Functional
- **Covers:** FR-16
- **People involved:** Commander (Arjun)
- **Given:** Arjun unticks "Take command now"
- **Then:** The incident has no Commander and shows the banner.
- **Status:** Not run
- **Notes:** 

### TC-05-12: First timeline entry
- **Spec scenario:** Scenario 12
- **Type:** Functional
- **Covers:** FR-15
- **People involved:** Any signed-in person
- **Given:** Any new incident.
- **Then:** The timeline's first entry reads "Incident declared by [name] at [time], severity [X]."
- **Status:** Not run
- **Notes:** 

### TC-05-13: Double click
- **Spec scenario:** Scenario 13
- **Type:** Edge case
- **Covers:** E4
- **People involved:** Any signed-in person
- **Given:** A quick double click on "Declare incident"
- **Then:** Exactly one new incident exists.
- **Status:** Not run
- **Notes:** 

### TC-05-14: Long text
- **Spec scenario:** Scenario 14
- **Type:** Edge case
- **Covers:** E5
- **People involved:** Any signed-in person
- **Given:** 5,000 characters pasted into What we see.
- **Then:** The text is cut at 2000 with a message, the counter reads 2000 / 2000 and the page looks normal.
- **Status:** Not run
- **Notes:** 

### TC-05-15: Viewer refused
- **Spec scenario:** Scenario 15
- **Type:** Permission
- **Covers:** E6, FR-10
- **People involved:** Viewer (Neha)
- **Given:** Neha.
- **Then:** No Declare button shows; when she opens the declare address directly, then she sees the refusal message and no form.
- **Status:** Not run
- **Notes:** 

### TC-05-16: Not sent
- **Spec scenario:** Scenario 16
- **Type:** Edge case
- **Covers:** E21 (Module 13)
- **People involved:** Any signed-in person
- **Given:** The connection fails on submit.
- **Then:** "Not sent" shows and all typed text remains.
- **Status:** Not run
- **Notes:** 

### TC-05-17: Assistant unavailable
- **Spec scenario:** Scenario 17
- **Type:** Skill
- **Covers:** G7
- **People involved:** Any signed-in person
- **Given:** The assistant buttons fail.
- **Then:** Declaring still works.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E1 | Required field missing | Must | TC-05-02, TC-05-03, TC-05-04 |
| E2 | Similar active incident exists for the same system | Must | TC-05-06 |
| E3 | Responder declares; no Commander | Must | TC-05-09 |
| E4 | Double-click on submit | Must | TC-05-13 |
| E5 | Very long title/description pasted | Should | TC-05-14 |
| E6 | Viewer tries to declare | Must | TC-05-15 |
| E7 | Unsure about severity | Must | TC-05-05 |
| N1 | Someone else declares a similar incident while the form is open | Should | **Not named by any test case** |
| N2 | Several similar active incidents | Must | **Not named by any test case** |
| N3 | The only similar incident is Resolved | Must | **Not named by any test case** |
| N4 | Title or description is only spaces | Must | **Not named by any test case** |
| N5 | Leading or trailing spaces in the title | Should | **Not named by any test case** |
| N6 | Person leaves the page after typing | Should | **Not named by any test case** |
| N7 | Sending fails or sign-in expired | Should | **Not named by any test case** |
| N8 | Assistant buttons slow or unavailable | Must | **Not named by any test case** |
| N9 | Commander declares and unticks "Take command now" | Should | **Not named by any test case** |
| N10 | Same title as an existing incident | Should | **Not named by any test case** |

