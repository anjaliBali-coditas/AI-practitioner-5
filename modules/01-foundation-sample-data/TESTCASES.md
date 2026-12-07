# Test cases: Module 01, Foundation & Sample Data

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 10 |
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
| TC-01-01 | Five people | Functional | Sec 10, A3 | Not run |
| TC-01-02 | Six systems | Functional | Sec 10, FR-21 | Not run |
| TC-01-03 | Live incident complete | Functional | Sec 10 | Not run |
| TC-01-04 | Action mix | Functional | Sec 10, FR-31, FR-34 | Not run |
| TC-01-05 | Next update due | Functional | Sec 10 | Not run |
| TC-01-06 | Resolved incident complete | Functional | Sec 10, FR-8 | Not run |
| TC-01-07 | Same severity wording everywhere | Functional | Sec 4, Sec 9 | Not run |
| TC-01-08 | Refresh keeps everything | Edge case | E41 | Not run |
| TC-01-09 | No empty first screen | Functional | Module rule | Not run |
| TC-01-10 | No user management | Functional | A3, Sec 11 | Not run |

## Test cases

### TC-01-01: Five people
- **Spec scenario:** Scenario 1
- **Type:** Functional
- **Covers:** Sec 10, A3
- **People involved:** Any signed-in person
- **Given:** A fresh first open.
- **When:** The sign-in screen shows the demo list.
- **Then:** Five people appear with the roles in 8.1.
- **Status:** Not run
- **Notes:** 

### TC-01-02: Six systems
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** Sec 10, FR-21
- **People involved:** Any signed-in person
- **Given:** The live incident page.
- **When:** The systems section is viewed.
- **Then:** Payments and Database/Storage each show owner team and on-call contact; the other four systems show the same fields where they are listed (declare form or systems picker).
- **Status:** Not run
- **Notes:** 

### TC-01-03: Live incident complete
- **Spec scenario:** Scenario 3
- **Type:** Functional
- **Covers:** Sec 10
- **People involved:** Commander (Priya)
- **Given:** Priya's incident.
- **When:** Opened.
- **Then:** It shows SEV1 · Critical, status Identified, Payments and Database/Storage, Priya as Commander, three updates, at least two notes, five actions.
- **Status:** Not run
- **Notes:** 

### TC-01-04: Action mix
- **Spec scenario:** Scenario 4
- **Type:** Functional
- **Covers:** Sec 10, FR-31, FR-34
- **People involved:** Any signed-in person
- **Given:** The live incident's actions.
- **Then:** One is Done, two are In progress, two are To do (one overdue incident action, one follow-up).
- **Status:** Not run
- **Notes:** 

### TC-01-05: Next update due
- **Spec scenario:** Scenario 5
- **Type:** Functional
- **Covers:** Sec 10
- **People involved:** Any signed-in person
- **Given:** The live incident on first open.
- **Then:** A "next update due" time exists about 15 minutes ahead.
- **Status:** Not run
- **Notes:** 

### TC-01-06: Resolved incident complete
- **Spec scenario:** Scenario 6
- **Type:** Functional
- **Covers:** Sec 10, FR-8
- **People involved:** Any signed-in person
- **Given:** The resolved sample.
- **When:** Opened.
- **Then:** It shows SEV3 · Minor, duration about 45 minutes, a few updates, one open follow-up, and a Final write-up.
- **Status:** Not run
- **Notes:** 

### TC-01-07: Same severity wording everywhere
- **Spec scenario:** Scenario 7
- **Type:** Functional
- **Covers:** Sec 4, Sec 9
- **People involved:** Any signed-in person
- **Given:** The Dashboard, Declare form, Incident page and Write-up.
- **Then:** Each shows "SEV1 · Critical" etc. with the same colour.
- **Status:** Not run
- **Notes:** 

### TC-01-08: Refresh keeps everything
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** E41
- **People involved:** Any signed-in person
- **Given:** A person has added a note.
- **When:** They refresh.
- **Then:** The note and all sample data are still there.
- **Status:** Not run
- **Notes:** 

### TC-01-09: No empty first screen
- **Spec scenario:** Scenario 9
- **Type:** Functional
- **Covers:** Module rule
- **People involved:** Any signed-in person
- **Given:** A first open.
- **When:** The Dashboard appears.
- **Then:** It is not empty.
- **Status:** Not run
- **Notes:** 

### TC-01-10: No user management
- **Spec scenario:** Scenario 10
- **Type:** Functional
- **Covers:** A3, Sec 11
- **People involved:** Any signed-in person
- **Given:** Any role.
- **When:** Looking for a way to add or remove people or systems.
- **Then:** None exists.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E41 | Page refreshed mid-way | Must | TC-01-08 |
| N1 | Someone opens the app on a second computer or phone | Should | **Not named by any test case** |
| N2 | The live sample incident is resolved during a demo | Should | **Not named by any test case** |
| N3 | The "next update due" time on the live incident passes during a demo | Could | **Not named by any test case** |

