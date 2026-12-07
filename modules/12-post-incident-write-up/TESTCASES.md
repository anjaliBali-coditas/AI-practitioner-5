# Test cases: Module 12, Post-Incident Write-up

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 13 |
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
| TC-12-01 | Neha opens the write-up | Permission | FR-45, FR-47, permission, E32 | Not run |
| TC-12-02 | She types a Summary and clicks "Save draft" | Functional | FR-48 | Not run |
| TC-12-03 | Meera clicks "Mark as final" | Edge case | FR-48, E28 | Not run |
| TC-12-04 | She clicks "Mark as final" | Functional | FR-46, rule 6 proposed | Not run |
| TC-12-05 | Karan opens the write-up | Edge case | FR-45, E27 | Not run |
| TC-12-06 | The incident was resolved with one incident action open | Edge case | E22 | Not run |
| TC-12-07 | One follow-up is open | Functional | FR-46, A7 | Not run |
| TC-12-08 | Severity went SEV3 to SEV1 to SEV2 | Edge case | FR-47, E10 | Not run |
| TC-12-09 | A Viewer tries to save the write-up through any… | Permission | FR-4, permission | Not run |
| TC-12-10 | Priya and Meera save the same field together | Edge case | E8 | Not run |
| TC-12-11 | The incident resolved in 4 minutes | Edge case | E29 | Not run |
| TC-12-12 | The skills are unavailable | Skill | G7 | Not run |
| TC-12-13 | An incident is reopened after Final | Edge case | E25 | Not run |

## Test cases

### TC-12-01: Neha opens the write-up
- **Spec scenario:** Scenario 1
- **Type:** Permission
- **Covers:** FR-45, FR-47, permission, E32
- **People involved:** Viewer (Neha)
- **Given:** The resolved sample "Search results slow for some users"
- **When:** Neha opens the write-up.
- **Then:** She sees declared and resolved times, duration of about 45 minutes, SEV3, highest severity, systems, people, update count, full timeline, and the finished write-up with no edit controls..
- **Status:** Not run
- **Notes:** 

### TC-12-02: She types a Summary and clicks "Save draft"
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** FR-48
- **People involved:** Responder (Meera)
- **Given:** Meera (Responder) opens the write-up of a resolved incident.
- **When:** She types a Summary and clicks "Save draft"
- **Then:** Status is Draft and the timeline shows it..
- **Status:** Not run
- **Notes:** 

### TC-12-03: Meera clicks "Mark as final"
- **Spec scenario:** Scenario 3
- **Type:** Edge case
- **Covers:** FR-48, E28
- **People involved:** Responder (Meera)
- **Given:** A Draft.
- **When:** Meera clicks "Mark as final"
- **Then:** Status is Final; when she then edits Root cause and saves, then the edit history shows her name and time..
- **Status:** Not run
- **Notes:** 

### TC-12-04: She clicks "Mark as final"
- **Spec scenario:** Scenario 4
- **Type:** Functional
- **Covers:** FR-46, rule 6 proposed
- **People involved:** Any signed-in person
- **Given:** Root cause is blank.
- **When:** She clicks "Mark as final"
- **Then:** She is asked to complete it and status stays Draft..
- **Status:** Not run
- **Notes:** 

### TC-12-05: Karan opens the write-up
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** FR-45, E27
- **People involved:** Responder (Karan)
- **Given:** The live "Checkout payments failing" incident.
- **When:** Karan opens the write-up.
- **Then:** "Incident still active" shows and "Mark as final" is unavailable..
- **Status:** Not run
- **Notes:** 

### TC-12-06: The incident was resolved with one incident action open
- **Spec scenario:** Scenario 6
- **Type:** Edge case
- **Covers:** E22
- **People involved:** Any signed-in person
- **Given:** The incident was resolved with one incident action open.
- **Then:** The write-up lists it as still open at resolve time..
- **Status:** Not run
- **Notes:** 

### TC-12-07: One follow-up is open
- **Spec scenario:** Scenario 7
- **Type:** Functional
- **Covers:** FR-46, A7
- **People involved:** Responder (Meera)
- **Given:** One follow-up is open.
- **Then:** It appears in the follow-up section, and Meera can add another..
- **Status:** Not run
- **Notes:** 

### TC-12-08: Severity went SEV3 to SEV1 to SEV2
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** FR-47, E10
- **People involved:** Any signed-in person
- **Given:** Severity went SEV3 to SEV1 to SEV2.
- **Then:** The facts show SEV2 current and SEV1 as highest reached..
- **Status:** Not run
- **Notes:** 

### TC-12-09: A Viewer tries to save the write-up through any…
- **Spec scenario:** Scenario 9
- **Type:** Permission
- **Covers:** FR-4, permission
- **People involved:** Viewer
- **Given:** A Viewer tries to save the write-up through any route.
- **Then:** It is refused..
- **Status:** Not run
- **Notes:** 

### TC-12-10: Priya and Meera save the same field together
- **Spec scenario:** Scenario 10
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Commander (Priya), Responder (Meera)
- **Given:** Priya and Meera save the same field together.
- **Then:** The later save is shown and both are logged..
- **Status:** Not run
- **Notes:** 

### TC-12-11: The incident resolved in 4 minutes
- **Spec scenario:** Scenario 11
- **Type:** Edge case
- **Covers:** E29
- **People involved:** Any signed-in person
- **Given:** The incident resolved in 4 minutes.
- **Then:** The false-alarm hint shows and "False alarm" can be typed in the summary..
- **Status:** Not run
- **Notes:** 

### TC-12-12: The skills are unavailable
- **Spec scenario:** Scenario 12
- **Type:** Skill
- **Covers:** G7
- **People involved:** Any signed-in person
- **Given:** The skills are unavailable.
- **Then:** The form still works end to end..
- **Status:** Not run
- **Notes:** 

### TC-12-13: An incident is reopened after Final
- **Spec scenario:** Scenario 13
- **Type:** Edge case
- **Covers:** E25
- **People involved:** Any signed-in person
- **Given:** An incident is reopened after Final.
- **Then:** The reopened notice shows..
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E27 | Opened for an unresolved incident | Should | TC-12-05 |
| E28 | Final write-up edited | Should | TC-12-03 |
| E29 | False alarm | Should | TC-12-11 |
| E22 | Open incident actions at resolve | Must | TC-12-06 |
| N12-1 | Two people edit the write-up together | Must | **Not named by any test case** |
| N12-2 | Incident reopened after Final | Should | **Not named by any test case** |
| N12-3 | Very long text pasted | Should | **Not named by any test case** |
| N12-4 | Viewer opens an edit link | Must | **Not named by any test case** |
| N12-5 | Sensitive-looking text saved | Should | **Not named by any test case** |
| N12-6 | Incident with no updates or notes | Should | **Not named by any test case** |

