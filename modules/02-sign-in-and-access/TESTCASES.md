# Test cases: Module 02, Sign-in & Access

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
| TC-02-01 | Each person signs in | Functional | FR-1, FR-2 | Not run |
| TC-02-02 | Header shows who and role | Functional | FR-3 | Not run |
| TC-02-03 | Sign out is one click | Functional | FR-3 | Not run |
| TC-02-04 | Wrong password | Edge case | E31 | Not run |
| TC-02-05 | Unknown name looks the same | Edge case | E31 | Not run |
| TC-02-06 | No registration or reset | Functional | FR-5 | Not run |
| TC-02-07 | Viewer sees no controls | Permission | FR-4, E32, Sec 3.3 | Not run |
| TC-02-08 | Viewer refused on direct link | Permission | E6, FR-4 | Not run |
| TC-02-09 | Viewer refused on any attempt | Permission | FR-4, E32 | Not run |
| TC-02-10 | Responder cannot change severity or status | Permission | FR-4, Sec 3.3 | Not run |
| TC-02-11 | Any Commander may change severity | Functional | A1, Sec 3.3 | Not run |
| TC-02-12 | Read-only helpers for Viewer | Functional | Sec 3.3 | Not run |
| TC-02-13 | Timeout keeps text | Edge case | E20 | Not run |
| TC-02-14 | Page requires sign-in | Functional | FR-2 | Not run |
| TC-02-15 | Side-by-side windows | Functional | Demo step 9 (N2) | Not run |

## Test cases

### TC-02-01: Each person signs in
- **Spec scenario:** Scenario 1
- **Type:** Functional
- **Covers:** FR-1, FR-2
- **People involved:** Any signed-in person
- **Given:** The sign-in screen.
- **When:** Each of the five people enters their demo details.
- **Then:** Each lands on the Dashboard.
- **Status:** Not run
- **Notes:** 

### TC-02-02: Header shows who and role
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** FR-3
- **People involved:** Responder (Meera)
- **Given:** Meera is signed in.
- **When:** She opens any screen.
- **Then:** The header shows "Meera Iyer · Responder" and a Sign out button.
- **Status:** Not run
- **Notes:** 

### TC-02-03: Sign out is one click
- **Spec scenario:** Scenario 3
- **Type:** Functional
- **Covers:** FR-3
- **People involved:** Commander (Priya)
- **Given:** Priya is signed in.
- **When:** She presses "Sign out"
- **Then:** She sees the sign-in screen and cannot open the Dashboard until signing in again.
- **Status:** Not run
- **Notes:** 

### TC-02-04: Wrong password
- **Spec scenario:** Scenario 4
- **Type:** Edge case
- **Covers:** E31
- **People involved:** Any signed-in person
- **Given:** "karan" with a wrong password.
- **When:** He presses Sign in.
- **Then:** He sees the plain error.
- **Status:** Not run
- **Notes:** 

### TC-02-05: Unknown name looks the same
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** E31
- **People involved:** Any signed-in person
- **Given:** A name that does not exist.
- **When:** It is submitted.
- **Then:** The identical error appears.
- **Status:** Not run
- **Notes:** 

### TC-02-06: No registration or reset
- **Spec scenario:** Scenario 6
- **Type:** Functional
- **Covers:** FR-5
- **People involved:** Any signed-in person
- **Given:** The sign-in screen.
- **Then:** There is no "Create account" or "Forgot password".
- **Status:** Not run
- **Notes:** 

### TC-02-07: Viewer sees no controls
- **Spec scenario:** Scenario 7
- **Type:** Permission
- **Covers:** FR-4, E32, Sec 3.3
- **People involved:** Viewer (Neha)
- **Given:** Neha opens the Dashboard, the live incident page and the write-up.
- **Then:** None of Declare incident, Post update, Add note, Add action, status, severity, assign, Reopen, Draft update, Draft write-up is shown.
- **Status:** Not run
- **Notes:** 

### TC-02-08: Viewer refused on direct link
- **Spec scenario:** Scenario 8
- **Type:** Permission
- **Covers:** E6, FR-4
- **People involved:** Viewer (Neha)
- **Given:** Neha is signed in.
- **When:** She opens the declare screen directly.
- **Then:** She sees the Viewer refusal message and no form.
- **Status:** Not run
- **Notes:** 

### TC-02-09: Viewer refused on any attempt
- **Spec scenario:** Scenario 9
- **Type:** Permission
- **Covers:** FR-4, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha's screen from before a role check.
- **When:** A post-update attempt is made anyway (for example from a page left open before the role was checked)
- **Then:** It is refused and no update exists.
- **Status:** Not run
- **Notes:** 

### TC-02-10: Responder cannot change severity or status
- **Spec scenario:** Scenario 10
- **Type:** Permission
- **Covers:** FR-4, Sec 3.3
- **People involved:** Responder (Meera)
- **Given:** Meera on the live incident.
- **Then:** No severity or status control is shown; when she attempts either by another route, then it is refused and the incident is unchanged.
- **Status:** Not run
- **Notes:** 

### TC-02-11: Any Commander may change severity
- **Spec scenario:** Scenario 11
- **Type:** Functional
- **Covers:** A1, Sec 3.3
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Arjun (not the incident's Commander)
- **When:** He changes severity on Priya's incident.
- **Then:** It is allowed.
- **Status:** Not run
- **Notes:** 

### TC-02-12: Read-only helpers for Viewer
- **Spec scenario:** Scenario 12
- **Type:** Functional
- **Covers:** Sec 3.3
- **People involved:** Viewer (Neha)
- **Given:** Neha on an incident.
- **Then:** "Copy update" and "Catch me up" are shown and work.
- **Status:** Not run
- **Notes:** 

### TC-02-13: Timeout keeps text
- **Spec scenario:** Scenario 13
- **Type:** Edge case
- **Covers:** E20
- **People involved:** Responder (Meera)
- **Given:** Meera is typing an update.
- **When:** Her sign-in ends, when she sends.
- **Then:** She is asked to sign in, and after signing in her text is back.
- **Status:** Not run
- **Notes:** 

### TC-02-14: Page requires sign-in
- **Spec scenario:** Scenario 14
- **Type:** Functional
- **Covers:** FR-2
- **People involved:** Any signed-in person
- **Given:** No one is signed in.
- **When:** An incident address is opened.
- **Then:** The sign-in screen appears, and after signing in the incident opens.
- **Status:** Not run
- **Notes:** 

### TC-02-15: Side-by-side windows
- **Spec scenario:** Scenario 15
- **Type:** Functional
- **Covers:** Demo step 9 (N2)
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** Arjun in one window and Neha in a second window.
- **Then:** Both stay signed in as themselves.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E6 | Viewer tries to declare (for example via a direct link) | Must | TC-02-08 |
| E20 | Signed out or sign-in expired mid-task | Should | TC-02-13 |
| E31 | Wrong sign-in details | Must | TC-02-04, TC-02-05 |
| E32 | Viewer sees edit controls | Must | TC-02-07, TC-02-09 |
| N1 | Responder tries to change severity or status by any route | Must | **Not named by any test case** |
| N2 | Someone is already signed in on another window as a different person (side-by-si | Must | TC-02-15 |
| N3 | Many wrong attempts in a row | Could | **Not named by any test case** |
| N4 | A person opens a page that does not exist or was typed wrongly | Should | **Not named by any test case** |
| N5 | Sign-in name typed in capitals or with spaces at the ends | Should | **Not named by any test case** |
| N6 | Signed in on two windows as the same person, signs out in one | Could | **Not named by any test case** |

