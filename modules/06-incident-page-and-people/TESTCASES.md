# Test cases: Module 06, Incident Page & People

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 16 |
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
| TC-06-01 | Anyone opens People | Edge case | FR-17, E33, E34 | Not run |
| TC-06-02 | He assigns Karan as Scribe and Meera as Communications… | Functional | FR-18, FR-20 | Not run |
| TC-06-03 | Arjun opens the Commander picker | Permission | FR-18, A2 | Not run |
| TC-06-04 | The Scribe picker | Functional | FR-18, A2 | Not run |
| TC-06-05 | Meera (Responder) | Permission | FR-4, FR-18 | Not run |
| TC-06-06 | Arjun presses "Take command" | Edge case | FR-19, E3 | Not run |
| TC-06-07 | Arjun takes command and confirms | Edge case | E12 | Not run |
| TC-06-08 | Arjun reassigns Scribe to Karan | Edge case | E13 | Not run |
| TC-06-09 | Arjun also adds Karan as Responder | Edge case | E34 | Not run |
| TC-06-10 | Meera edits the title | Functional | A12 | Not run |
| TC-06-11 | Neha (Viewer) | Permission | E32, FR-4 | Not run |
| TC-06-12 | A laptop-size window | Functional | Section 5.4 | Not run |
| TC-06-13 | A phone-size window | Edge case | E39 | Not run |
| TC-06-14 | A Resolved incident | Edge case | A7, E26 | Not run |
| TC-06-15 | Priya and Arjun both set Scribe at once | Edge case | E8 | Not run |
| TC-06-16 | Priya commands two active incidents | Edge case | E35 | Not run |

## Test cases

### TC-06-01: Anyone opens People
- **Spec scenario:** T1
- **Type:** Edge case
- **Covers:** FR-17, E33, E34
- **People involved:** Commander (Priya)
- **Given:** The Checkout incident with Priya as Commander.
- **When:** Anyone opens People.
- **Then:** Four roles show with holders, and any empty Scribe or Comms lead reads "Unassigned" without warning styling.
- **Status:** Not run
- **Notes:** 

### TC-06-02: He assigns Karan as Scribe and Meera as Communications…
- **Spec scenario:** T2
- **Type:** Functional
- **Covers:** FR-18, FR-20
- **People involved:** Commander (Arjun), Responder (Meera), Responder (Karan)
- **Given:** Arjun is signed in.
- **When:** He assigns Karan as Scribe and Meera as Communications lead.
- **Then:** Both show and the timeline holds "Karan assigned as Scribe by Arjun" and "Meera assigned as Communications lead by Arjun".
- **Status:** Not run
- **Notes:** 

### TC-06-03: Arjun opens the Commander picker
- **Spec scenario:** T3
- **Type:** Permission
- **Covers:** FR-18, A2
- **People involved:** Commander (Priya), Commander (Arjun), Viewer (Neha)
- **Given:** Arjun opens the Commander picker.
- **Then:** Only Priya and Arjun are listed; Neha is in no picker.
- **Status:** Not run
- **Notes:** 

### TC-06-04: The Scribe picker
- **Spec scenario:** T4
- **Type:** Functional
- **Covers:** FR-18, A2
- **People involved:** Commander (Priya), Commander (Arjun), Responder (Meera), Responder (Karan)
- **Given:** The Scribe picker.
- **Then:** Priya, Arjun, Meera and Karan are listed, with no free-text box.
- **Status:** Not run
- **Notes:** 

### TC-06-05: Meera (Responder)
- **Spec scenario:** T5
- **Type:** Permission
- **Covers:** FR-4, FR-18
- **People involved:** Responder (Meera)
- **Given:** Meera (Responder)
- **Then:** No Assign, Change or Take command controls show; when she attempts one directly, then it is refused with a friendly message and nothing changes.
- **Status:** Not run
- **Notes:** 

### TC-06-06: Arjun presses "Take command"
- **Spec scenario:** T6
- **Type:** Edge case
- **Covers:** FR-19, E3
- **People involved:** Commander (Arjun), Responder
- **Given:** A Responder-declared incident with no Commander.
- **When:** Arjun presses "Take command"
- **Then:** He is Commander, the banner disappears and the timeline shows "Arjun took command".
- **Status:** Not run
- **Notes:** 

### TC-06-07: Arjun takes command and confirms
- **Spec scenario:** T7
- **Type:** Edge case
- **Covers:** E12
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya is Commander.
- **When:** Arjun takes command and confirms.
- **Then:** The timeline shows "Arjun took command from Priya".
- **Status:** Not run
- **Notes:** 

### TC-06-08: Arjun reassigns Scribe to Karan
- **Spec scenario:** T8
- **Type:** Edge case
- **Covers:** E13
- **People involved:** Commander (Arjun), Responder (Meera), Responder (Karan)
- **Given:** Meera is Scribe.
- **When:** Arjun reassigns Scribe to Karan.
- **Then:** The timeline shows "(was Meera)" and Meera's earlier entries remain.
- **Status:** Not run
- **Notes:** 

### TC-06-09: Arjun also adds Karan as Responder
- **Spec scenario:** T9
- **Type:** Edge case
- **Covers:** E34
- **People involved:** Commander (Arjun), Responder (Karan)
- **Given:** Karan is Scribe.
- **When:** Arjun also adds Karan as Responder.
- **Then:** Both are accepted.
- **Status:** Not run
- **Notes:** 

### TC-06-10: Meera edits the title
- **Spec scenario:** T10
- **Type:** Functional
- **Covers:** A12
- **People involved:** Responder (Meera)
- **Given:** Meera edits the title.
- **Then:** The header shows the new title with "edited by Meera at [time]" and the timeline records old and new wording; blank title is rejected.
- **Status:** Not run
- **Notes:** 

### TC-06-11: Neha (Viewer)
- **Spec scenario:** T11
- **Type:** Permission
- **Covers:** E32, FR-4
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **Then:** She sees the page with no edit controls except "Catch me up".
- **Status:** Not run
- **Notes:** 

### TC-06-12: A laptop-size window
- **Spec scenario:** T12
- **Type:** Functional
- **Covers:** Section 5.4
- **People involved:** Commander
- **Given:** A laptop-size window.
- **Then:** Title, severity, status, systems, Commander, time running and latest update are all visible without scrolling.
- **Status:** Not run
- **Notes:** 

### TC-06-13: A phone-size window
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** The page is one column and Timeline and Actions are reachable without sideways scrolling.
- **Status:** Not run
- **Notes:** 

### TC-06-14: A Resolved incident
- **Spec scenario:** T14
- **Type:** Edge case
- **Covers:** A7, E26
- **People involved:** Any signed-in person
- **Given:** A Resolved incident.
- **Then:** Roles, title and Take command are locked for everyone.
- **Status:** Not run
- **Notes:** 

### TC-06-15: Priya and Arjun both set Scribe at once
- **Spec scenario:** T15
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya and Arjun both set Scribe at once.
- **Then:** Last save wins and both changes are in the timeline.
- **Status:** Not run
- **Notes:** 

### TC-06-16: Priya commands two active incidents
- **Spec scenario:** T16
- **Type:** Edge case
- **Covers:** E35
- **People involved:** Commander (Priya)
- **Given:** Priya commands two active incidents.
- **Then:** Each shows "also commanding: [other title]".
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E3 | No Commander exists (for example a Responder declared) | Must | TC-06-06 |
| E12 | Commander unreachable / shift change | Must (take command) | TC-06-07 |
| E13 | Assigned person not available | Must | TC-06-08 |
| E33 | No Scribe or Comms lead | Must | TC-06-01 |
| E34 | Same person holds several roles | Must | TC-06-01, TC-06-09 |
| E35 | Commander on two incidents | Could | TC-06-16 |

