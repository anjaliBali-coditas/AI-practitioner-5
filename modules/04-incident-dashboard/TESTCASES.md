# Test cases: Module 04, Incident Dashboard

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
| TC-04-01 | Order of cards | Functional | FR-6 | Not run |
| TC-04-02 | Same severity, recency | Edge case | FR-6, E37 | Not run |
| TC-04-03 | Card fields | Functional | FR-7 | Not run |
| TC-04-04 | No commander | Edge case | FR-7, E3 | Not run |
| TC-04-05 | Past incident | Functional | FR-8 | Not run |
| TC-04-06 | Search and filter (Should) | Functional | FR-9 | Not run |
| TC-04-07 | Declare button by role | Permission | FR-10, E32 | Not run |
| TC-04-08 | Empty state | Edge case | E36 | Not run |
| TC-04-09 | Live change | Functional | FR-11, demo step 9 | Not run |
| TC-04-10 | Overdue marker | Edge case | E17, FR-28 | Not run |
| TC-04-11 | Resolved moves | Functional | FR-6, FR-8 | Not run |
| TC-04-12 | Many incidents | Edge case | E37 | Not run |
| TC-04-13 | Phone view | Edge case | E39 | Not run |
| TC-04-14 | Refresh | Edge case | E41 | Not run |

## Test cases

### TC-04-01: Order of cards
- **Spec scenario:** Scenario 1
- **Type:** Functional
- **Covers:** FR-6
- **People involved:** Any signed-in person
- **Given:** The live SEV1 incident and a newly declared SEV2.
- **When:** The Dashboard is opened.
- **Then:** SEV1 is first, SEV2 second.
- **Status:** Not run
- **Notes:** 

### TC-04-02: Same severity, recency
- **Spec scenario:** Scenario 2
- **Type:** Edge case
- **Covers:** FR-6, E37
- **People involved:** Any signed-in person
- **Given:** Two SEV2 incidents.
- **When:** One gets a new update.
- **Then:** It moves above the other.
- **Status:** Not run
- **Notes:** 

### TC-04-03: Card fields
- **Spec scenario:** Scenario 3
- **Type:** Functional
- **Covers:** FR-7
- **People involved:** Commander (Priya)
- **Given:** The live incident's card.
- **Then:** It shows title "Checkout payments failing", "SEV1 · Critical", status Identified, Payments and Database/Storage, "Commander: Priya Nair", time since declared, and the latest update in short.
- **Status:** Not run
- **Notes:** 

### TC-04-04: No commander
- **Spec scenario:** Scenario 4
- **Type:** Edge case
- **Covers:** FR-7, E3
- **People involved:** Commander
- **Given:** An incident with no Commander.
- **Then:** Its card shows "⚠ No commander".
- **Status:** Not run
- **Notes:** 

### TC-04-05: Past incident
- **Spec scenario:** Scenario 5
- **Type:** Functional
- **Covers:** FR-8
- **People involved:** Any signed-in person
- **Given:** The resolved sample.
- **Then:** Past incidents shows "Search results slow for some users", SEV3 · Minor, its date and "45 min".
- **Status:** Not run
- **Notes:** 

### TC-04-06: Search and filter (Should)
- **Spec scenario:** Scenario 6
- **Type:** Functional
- **Covers:** FR-9
- **People involved:** Any signed-in person
- **Given:** The past list.
- **When:** "search" is typed.
- **Then:** The sample matches; when filter SEV1 is chosen, then it does not appear.
- **Status:** Not run
- **Notes:** 

### TC-04-07: Declare button by role
- **Spec scenario:** Scenario 7
- **Type:** Permission
- **Covers:** FR-10, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha.
- **Then:** It is not.
- **Status:** Not run
- **Notes:** 

### TC-04-08: Empty state
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** E36
- **People involved:** Commander
- **Given:** Every incident is resolved.
- **When:** The Dashboard opens.
- **Then:** "No active incidents 🎉" appears with the Declare button (Commander).
- **Status:** Not run
- **Notes:** 

### TC-04-09: Live change
- **Spec scenario:** Scenario 9
- **Type:** Functional
- **Covers:** FR-11, demo step 9
- **People involved:** Commander (Arjun), Viewer (Neha)
- **Given:** Neha has the Dashboard open.
- **When:** Arjun changes the live incident's status.
- **Then:** Her card changes without a refresh.
- **Status:** Not run
- **Notes:** 

### TC-04-10: Overdue marker
- **Spec scenario:** Scenario 10
- **Type:** Edge case
- **Covers:** E17, FR-28
- **People involved:** Commander (Priya)
- **Given:** The next update due time on the live incident has passed with no update.
- **Then:** Its card shows "Update overdue"; after Priya posts an update, it disappears.
- **Status:** Not run
- **Notes:** 

### TC-04-11: Resolved moves
- **Spec scenario:** Scenario 11
- **Type:** Functional
- **Covers:** FR-6, FR-8
- **People involved:** Commander (Arjun)
- **Given:** Arjun resolves the live incident.
- **Then:** It leaves Active and appears under Past with a duration.
- **Status:** Not run
- **Notes:** 

### TC-04-12: Many incidents
- **Spec scenario:** Scenario 12
- **Type:** Edge case
- **Covers:** E37
- **People involved:** Any signed-in person
- **Given:** Ten active incidents.
- **Then:** They stay in severity-then-recency order and each card fits the same layout.
- **Status:** Not run
- **Notes:** 

### TC-04-13: Phone view
- **Spec scenario:** Scenario 13
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** A single column shows the Declare button, cards with all key facts and no sideways scrolling.
- **Status:** Not run
- **Notes:** 

### TC-04-14: Refresh
- **Spec scenario:** Scenario 14
- **Type:** Edge case
- **Covers:** E41
- **People involved:** Any signed-in person
- **Given:** The Dashboard.
- **When:** Refreshed.
- **Then:** The same incidents appear.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E36 | No incidents at all | Must | TC-04-08 |
| E37 | Many active incidents | Should | TC-04-02, TC-04-12 |
| E17 | Next update overdue | Should | TC-04-10 |
| N1 | A card re-sorts while someone is about to tap it | Should | **Not named by any test case** |
| N2 | Very long title | Should | **Not named by any test case** |
| N3 | Incident with six systems | Should | **Not named by any test case** |
| N4 | Incident has no commander | Must | **Not named by any test case** |
| N5 | Latest update was withdrawn | Should | **Not named by any test case** |
| N6 | Many past incidents | Could | **Not named by any test case** |
| N7 | Viewer opens Dashboard | Must | **Not named by any test case** |
| N8 | Resolved incident reopened by a Commander | Should | **Not named by any test case** |

