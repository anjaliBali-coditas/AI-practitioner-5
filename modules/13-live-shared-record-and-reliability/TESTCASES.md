# Test cases: Module 13, Live Shared Record & Reliability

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
| TC-13-01 | Arjun changes status to Monitoring | Edge case | FR-11, E9 | Not run |
| TC-13-02 | Arjun resolves the incident | Functional | FR-11 | Not run |
| TC-13-03 | The page is refreshed | Edge case | E41 | Not run |
| TC-13-04 | Meera double-clicks "Declare incident" | Edge case | E4 | Not run |
| TC-13-05 | Meera double-clicks "Post update" | Edge case | E4 | Not run |
| TC-13-06 | The connection is cut while Karan posts a note | Edge case | E21 | Not run |
| TC-13-07 | Priya and Arjun save different customer-impact text together | Edge case | E8 | Not run |
| TC-13-08 | She clicks "Post update" | Edge case | E20 | Not run |
| TC-13-09 | Neha (Viewer) is on an incident while Arjun changes… | Permission | E9, permission, E32 | Not run |
| TC-13-10 | Meera has the Update box open as the incident… | Permission | E9, N13-4 | Not run |
| TC-13-11 | Meera is typing while Arjun posts an update | Edge case | N13-2 | Not run |
| TC-13-12 | Skills are unavailable | Skill | G7 | Not run |

## Test cases

### TC-13-01: Arjun changes status to Monitoring
- **Spec scenario:** Scenario 1
- **Type:** Edge case
- **Covers:** FR-11, E9
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** Arjun and Neha have "Checkout payments failing" open in two windows.
- **When:** Arjun changes status to Monitoring.
- **Then:** Neha's window shows the new step and a timeline entry without refresh..
- **Status:** Not run
- **Notes:** 

### TC-13-02: Arjun resolves the incident
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** FR-11
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** The Dashboard is open for Neha.
- **When:** Arjun resolves the incident.
- **Then:** Its card moves to Past incidents without refresh..
- **Status:** Not run
- **Notes:** 

### TC-13-03: The page is refreshed
- **Spec scenario:** Scenario 3
- **Type:** Edge case
- **Covers:** E41
- **People involved:** Any signed-in person
- **Given:** An incident is open.
- **When:** The page is refreshed.
- **Then:** All updates, notes, actions and the timeline are still present..
- **Status:** Not run
- **Notes:** 

### TC-13-04: Meera double-clicks "Declare incident"
- **Spec scenario:** Scenario 4
- **Type:** Edge case
- **Covers:** E4
- **People involved:** Responder (Meera)
- **Given:** Meera double-clicks "Declare incident"
- **Then:** Exactly one incident exists..
- **Status:** Not run
- **Notes:** 

### TC-13-05: Meera double-clicks "Post update"
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** E4
- **People involved:** Responder (Meera)
- **Given:** Meera double-clicks "Post update"
- **Then:** Exactly one update exists..
- **Status:** Not run
- **Notes:** 

### TC-13-06: The connection is cut while Karan posts a note
- **Spec scenario:** Scenario 6
- **Type:** Edge case
- **Covers:** E21
- **People involved:** Responder (Karan)
- **Given:** The connection is cut while Karan posts a note.
- **Then:** "Not sent. Your text is still here." shows, the text is intact, and "Try again" posts it once..
- **Status:** Not run
- **Notes:** 

### TC-13-07: Priya and Arjun save different customer-impact text together
- **Spec scenario:** Scenario 7
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya and Arjun save different customer-impact text together.
- **Then:** The later save shows, both appear on the timeline..
- **Status:** Not run
- **Notes:** 

### TC-13-08: She clicks "Post update"
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** E20
- **People involved:** Responder (Meera)
- **Given:** Sign-in has ended while Meera has an update typed.
- **When:** She clicks "Post update"
- **Then:** She reaches sign-in with the message, and after signing in again the text is back..
- **Status:** Not run
- **Notes:** 

### TC-13-09: Neha (Viewer) is on an incident while Arjun changes…
- **Spec scenario:** Scenario 9
- **Type:** Permission
- **Covers:** E9, permission, E32
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** Neha (Viewer) is on an incident while Arjun changes severity.
- **Then:** She sees the change live and still sees no edit controls..
- **Status:** Not run
- **Notes:** 

### TC-13-10: Meera has the Update box open as the incident…
- **Spec scenario:** Scenario 10
- **Type:** Permission
- **Covers:** E9, N13-4
- **People involved:** Responder (Meera)
- **Given:** Meera has the Update box open as the incident resolves.
- **Then:** Submit is refused with a clear message and her text is kept..
- **Status:** Not run
- **Notes:** 

### TC-13-11: Meera is typing while Arjun posts an update
- **Spec scenario:** Scenario 11
- **Type:** Edge case
- **Covers:** N13-2
- **People involved:** Commander (Arjun), Responder (Meera)
- **Given:** Meera is typing while Arjun posts an update.
- **Then:** Her typed text and cursor are unchanged..
- **Status:** Not run
- **Notes:** 

### TC-13-12: Skills are unavailable
- **Spec scenario:** Scenario 12
- **Type:** Skill
- **Covers:** G7
- **People involved:** Any signed-in person
- **Given:** Skills are unavailable.
- **Then:** None of the above changes..
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E4 | Double-click on submit | Must | TC-13-04, TC-13-05 |
| E8 | Simultaneous edits | Must | TC-13-07 |
| E9 | Viewing while someone else changes status or severity | Must | TC-13-01, TC-13-09, TC-13-10 |
| E20 | Sign-in ended | Should | TC-13-08 |
| E21 | Poor connection | Should | TC-13-06 |
| E41 | Page refreshed | Must | TC-13-03 |
| N13-1 | Connection returns after a long gap | Should | **Not named by any test case** |
| N13-2 | Person is typing when a live change arrives | Must | TC-13-11 |
| N13-3 | Retry after a "Not sent" that actually arrived | Must | **Not named by any test case** |
| N13-4 | Incident resolved or reopened while someone has a form open | Must | TC-13-10 |
| N13-5 | Two windows signed in as the same person | Could | **Not named by any test case** |
| N13-6 | Text typed, then person refreshes on purpose | Could | **Not named by any test case** |

