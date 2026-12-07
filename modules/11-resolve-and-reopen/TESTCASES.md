# Test cases: Module 11, Resolve & Reopen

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
| TC-11-01 | Arjun (Commander) resolves it | Edge case | FR-41, FR-42, E22 | Not run |
| TC-11-02 | Arjun resolves | Edge case | FR-41, E23 | Not run |
| TC-11-03 | A Commander resolves | Edge case | E24 | Not run |
| TC-11-04 | Meera (Responder) looks for status or severity controls | Permission | E26, FR-4, permission | Not run |
| TC-11-05 | Meera tries to resolve or reopen through a direct… | Permission | permission, FR-38 | Not run |
| TC-11-06 | Neha (Viewer) opens a Resolved incident | Permission | permission, E32 | Not run |
| TC-11-07 | Priya clicks "Reopen incident" and gives a reason, status… | Edge case | FR-44, E25 | Not run |
| TC-11-08 | Priya confirms | Functional | FR-44 | Not run |
| TC-11-09 | Priya and Arjun both click Resolve at once | Edge case | E4, E9 | Not run |
| TC-11-10 | An incident resolved after 6 minutes | Edge case | E29 | Not run |
| TC-11-11 | Meera resolves nothing but adds a follow-up on a… | Edge case | A7, E26 | Not run |
| TC-11-12 | A Commander resolves | Functional | FR-43, FR-11 | Not run |
| TC-11-13 | The skills are unavailable | Skill | G7 | Not run |

## Test cases

### TC-11-01: Arjun (Commander) resolves it
- **Spec scenario:** Scenario 1
- **Type:** Edge case
- **Covers:** FR-41, FR-42, E22
- **People involved:** Commander (Arjun)
- **Given:** The live "Checkout payments failing" incident has one incident action In progress.
- **When:** Arjun (Commander) resolves it.
- **Then:** The warning "1 urgent action is still open: Resolve anyway?" shows; after "Resolve anyway" the status is Resolved, duration is recorded, and the action is still In progress..
- **Status:** Not run
- **Notes:** 

### TC-11-02: Arjun resolves
- **Spec scenario:** Scenario 2
- **Type:** Edge case
- **Covers:** FR-41, E23
- **People involved:** Commander (Arjun)
- **Given:** Only the follow-up is open.
- **When:** Arjun resolves.
- **Then:** No warning shows..
- **Status:** Not run
- **Notes:** 

### TC-11-03: A Commander resolves
- **Spec scenario:** Scenario 3
- **Type:** Edge case
- **Covers:** E24
- **People involved:** Commander
- **Given:** An incident with no posted updates.
- **When:** A Commander resolves.
- **Then:** "No update has been posted. Add a final update?" shows and "Resolve anyway" still works..
- **Status:** Not run
- **Notes:** 

### TC-11-04: Meera (Responder) looks for status or severity controls
- **Spec scenario:** Scenario 4
- **Type:** Permission
- **Covers:** E26, FR-4, permission
- **People involved:** Responder (Meera)
- **Given:** A Resolved incident.
- **When:** Meera (Responder) looks for status or severity controls.
- **Then:** None appear; when she attempts the change another way, it is refused..
- **Status:** Not run
- **Notes:** 

### TC-11-05: Meera tries to resolve or reopen through a direct…
- **Spec scenario:** Scenario 5
- **Type:** Permission
- **Covers:** permission, FR-38
- **People involved:** Responder (Meera), Commander
- **Given:** Meera tries to resolve or reopen through a direct link.
- **Then:** She is refused with "Only a Commander can do this.".
- **Status:** Not run
- **Notes:** 

### TC-11-06: Neha (Viewer) opens a Resolved incident
- **Spec scenario:** Scenario 6
- **Type:** Permission
- **Covers:** permission, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer) opens a Resolved incident.
- **Then:** She sees duration and reopen count but no Reopen, Resolve or write-up edit controls..
- **Status:** Not run
- **Notes:** 

### TC-11-07: Priya clicks "Reopen incident" and gives a reason, status…
- **Spec scenario:** Scenario 7
- **Type:** Edge case
- **Covers:** FR-44, E25
- **People involved:** Commander (Priya)
- **Given:** The sample resolved incident "Search results slow for some users"
- **When:** Priya clicks "Reopen incident" and gives a reason, status is Investigating, the timeline shows resolved.
- **Then:** Reopened with the reason, and the header reads "Reopened 1 time"..
- **Status:** Not run
- **Notes:** 

### TC-11-08: Priya confirms
- **Spec scenario:** Scenario 8
- **Type:** Functional
- **Covers:** FR-44
- **People involved:** Commander (Priya)
- **Given:** The reopen reason is empty.
- **When:** Priya confirms.
- **Then:** "Please add a reason for reopening." shows and nothing changes..
- **Status:** Not run
- **Notes:** 

### TC-11-09: Priya and Arjun both click Resolve at once
- **Spec scenario:** Scenario 9
- **Type:** Edge case
- **Covers:** E4, E9
- **People involved:** Commander (Priya), Commander (Arjun)
- **Given:** Priya and Arjun both click Resolve at once.
- **Then:** One resolve happens and the other sees it was already resolved..
- **Status:** Not run
- **Notes:** 

### TC-11-10: An incident resolved after 6 minutes
- **Spec scenario:** Scenario 10
- **Type:** Edge case
- **Covers:** E29
- **People involved:** Any signed-in person
- **Given:** An incident resolved after 6 minutes.
- **Then:** It resolves normally and the false-alarm hint shows..
- **Status:** Not run
- **Notes:** 

### TC-11-11: Meera resolves nothing but adds a follow-up on a…
- **Spec scenario:** Scenario 11
- **Type:** Edge case
- **Covers:** A7, E26
- **People involved:** Responder (Meera)
- **Given:** Meera resolves nothing but adds a follow-up on a Resolved incident.
- **Then:** It is accepted..
- **Status:** Not run
- **Notes:** 

### TC-11-12: A Commander resolves
- **Spec scenario:** Scenario 12
- **Type:** Functional
- **Covers:** FR-43, FR-11
- **People involved:** Viewer (Neha), Commander
- **Given:** A Commander resolves.
- **Then:** The write-up prompt appears and Neha's open dashboard moves the card to Past incidents without refresh..
- **Status:** Not run
- **Notes:** 

### TC-11-13: The skills are unavailable
- **Spec scenario:** Scenario 13
- **Type:** Skill
- **Covers:** G7
- **People involved:** Any signed-in person
- **Given:** The skills are unavailable.
- **Then:** Resolve and reopen behave identically..
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E22 | Resolve with incident actions open | Must | TC-11-01 |
| E23 | Resolve with only follow-ups open | Must | TC-11-02 |
| E24 | Resolve with no updates ever | Should | TC-11-03 |
| E25 | Incident recurs | Should | TC-11-07 |
| E26 | Resolved incident changed by someone | Must | TC-11-04, TC-11-11 |
| E29 | Resolved within minutes (false alarm) | Should | TC-11-10 |
| N11-1 | Two Commanders click Resolve together | Must | **Not named by any test case** |
| N11-2 | An action is added or completed while the resolve panel is open | Should | **Not named by any test case** |
| N11-3 | Incident reopened after write-up is Final | Should | **Not named by any test case** |
| N11-4 | Incident has no assigned Commander when resolved | Should | **Not named by any test case** |
| N11-5 | Open incident action of a Resolved incident needs completing | Should | **Not named by any test case** |
| N11-6 | Reopened several times | Should | **Not named by any test case** |
| N11-7 | Connection lost while resolving | Should | **Not named by any test case** |

