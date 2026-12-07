# Test cases: Module 10, Status & Severity Changes

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 15 |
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
| TC-10-01 | He changes SEV3 to SEV2 | Edge case | FR-40, E10 | Not run |
| TC-10-02 | She moves Identified to Monitoring with reason "Fix applied" | Functional | FR-39 | Not run |
| TC-10-03 | Priya moves back to Investigating with a reason | Edge case | FR-39, E11, A6 | Not run |
| TC-10-04 | Severity changed SEV3 → SEV1 → SEV2 | Edge case | E10 | Not run |
| TC-10-05 | Meera (Responder) | Permission | FR-38, FR-4 | Not run |
| TC-10-06 | Neha (Viewer) | Permission | FR-38, E32 | Not run |
| TC-10-07 | Arjun changes status | Edge case | E9, FR-11 | Not run |
| TC-10-08 | Arjun changes status | Functional | FR-29, A9 | Not run |
| TC-10-09 | Arjun changes status | Functional | A1 | Not run |
| TC-10-10 | A Resolved incident | Edge case | E26, A7 | Not run |
| TC-10-11 | Priya picks Resolved | Functional | FR-39 | Not run |
| TC-10-12 | Priya and Arjun change severity at once | Edge case | E8 | Not run |
| TC-10-13 | The advisor suggests SEV1 and Arjun keeps SEV2 | Edge case | SE11 | Not run |
| TC-10-14 | Any screen showing severity | Functional | Section 9 | Not run |
| TC-10-15 | A phone-size window | Edge case | E39 | Not run |

## Test cases

### TC-10-01: He changes SEV3 to SEV2
- **Spec scenario:** T1
- **Type:** Edge case
- **Covers:** FR-40, E10
- **People involved:** Commander (Arjun)
- **Given:** An active incident declared as SEV3 (for example the new Payments incident in the demo script)
- **When:** He changes SEV3 to SEV2.
- **Then:** The badge shows "SEV2 · Major" and the timeline shows "Severity: SEV3 → SEV2 by Arjun".
- **Status:** Not run
- **Notes:** 

### TC-10-02: She moves Identified to Monitoring with reason "Fix applied"
- **Spec scenario:** T2
- **Type:** Functional
- **Covers:** FR-39
- **People involved:** Commander (Priya)
- **Given:** Priya.
- **When:** She moves Identified to Monitoring with reason "Fix applied"
- **Then:** The indicator highlights Monitoring and the timeline logs the change with the reason.
- **Status:** Not run
- **Notes:** 

### TC-10-03: Priya moves back to Investigating with a reason
- **Spec scenario:** T3
- **Type:** Edge case
- **Covers:** FR-39, E11, A6
- **People involved:** Commander (Priya)
- **Given:** Monitoring.
- **When:** Priya moves back to Investigating with a reason.
- **Then:** It is allowed and logged as moved back.
- **Status:** Not run
- **Notes:** 

### TC-10-04: Severity changed SEV3 → SEV1 → SEV2
- **Spec scenario:** T4
- **Type:** Edge case
- **Covers:** E10
- **People involved:** Any signed-in person
- **Given:** Severity changed SEV3 → SEV1 → SEV2.
- **Then:** Three entries exist and "Highest so far: SEV1 · Critical" shows.
- **Status:** Not run
- **Notes:** 

### TC-10-05: Meera (Responder)
- **Spec scenario:** T5
- **Type:** Permission
- **Covers:** FR-38, FR-4
- **People involved:** Responder (Meera)
- **Given:** Meera (Responder)
- **Then:** No Change status or Change severity controls show; when she forces one, then it is refused and nothing changes.
- **Status:** Not run
- **Notes:** 

### TC-10-06: Neha (Viewer)
- **Spec scenario:** T6
- **Type:** Permission
- **Covers:** FR-38, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **Then:** She sees severity and status with no controls.
- **Status:** Not run
- **Notes:** 

### TC-10-07: Arjun changes status
- **Spec scenario:** T7
- **Type:** Edge case
- **Covers:** E9, FR-11
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** Two windows (Arjun and Neha)
- **When:** Arjun changes status.
- **Then:** Neha's indicator updates without refresh.
- **Status:** Not run
- **Notes:** 

### TC-10-08: Arjun changes status
- **Spec scenario:** T8
- **Type:** Functional
- **Covers:** FR-29, A9
- **People involved:** Commander (Arjun)
- **Given:** Arjun changes status.
- **Then:** An update prompt appears; when he presses "Skip", then nothing else is required.
- **Status:** Not run
- **Notes:** 

### TC-10-09: Arjun changes status
- **Spec scenario:** T9
- **Type:** Functional
- **Covers:** A1
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya is Commander and Arjun is not.
- **When:** Arjun changes status.
- **Then:** It is allowed.
- **Status:** Not run
- **Notes:** 

### TC-10-10: A Resolved incident
- **Spec scenario:** T10
- **Type:** Edge case
- **Covers:** E26, A7
- **People involved:** Commander
- **Given:** A Resolved incident.
- **Then:** Controls are locked for everyone and a Commander sees "Reopen incident".
- **Status:** Not run
- **Notes:** 

### TC-10-11: Priya picks Resolved
- **Spec scenario:** T11
- **Type:** Functional
- **Covers:** FR-39
- **People involved:** Commander (Priya)
- **Given:** Priya picks Resolved.
- **Then:** The change goes through the Module 11 open-action check.
- **Status:** Not run
- **Notes:** 

### TC-10-12: Priya and Arjun change severity at once
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya and Arjun change severity at once.
- **Then:** Last save wins and both appear in the timeline.
- **Status:** Not run
- **Notes:** 

### TC-10-13: The advisor suggests SEV1 and Arjun keeps SEV2
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** SE11
- **People involved:** Commander (Arjun)
- **Given:** The advisor suggests SEV1 and Arjun keeps SEV2.
- **Then:** SEV2 stays and no repeated prompt appears.
- **Status:** Not run
- **Notes:** 

### TC-10-14: Any screen showing severity
- **Spec scenario:** T14
- **Type:** Functional
- **Covers:** Section 9
- **People involved:** Any signed-in person
- **Given:** Any screen showing severity.
- **Then:** The label text appears with the colour.
- **Status:** Not run
- **Notes:** 

### TC-10-15: A phone-size window
- **Spec scenario:** T15
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** Both panels can be completed in one column.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E9 | Someone is viewing while another changes status or severity | Must | TC-10-07 |
| E10 | Severity raised or lowered repeatedly | Must | TC-10-01, TC-10-04 |
| E11 | Status moved backwards | Must | TC-10-03 |
| E8 | Two Commanders change the same thing at once | Must | TC-10-12 |
| E26 | Resolved incident changed by someone | Must | TC-10-10 |

