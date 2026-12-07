# Test cases: Module 09, Action Tracking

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
| TC-09-01 | He creates an Incident action and a Follow-up, each… | Functional | FR-30 | Not run |
| TC-09-02 | An action due yesterday and not Done | Edge case | FR-31, E18 | Not run |
| TC-09-03 | 3 To do, 2 In progress and 5 Done… | Functional | FR-34 | Not run |
| TC-09-04 | Priya reassigns her action to Karan | Edge case | FR-32, E13 | Not run |
| TC-09-05 | Meera (Responder) | Permission | FR-32, FR-4 | Not run |
| TC-09-06 | Meera marks it done | Functional | A5 | Not run |
| TC-09-07 | An action is marked Done | Functional | FR-33 | Not run |
| TC-09-08 | Neha (Viewer) | Permission | FR-4, E32 | Not run |
| TC-09-09 | Karan withdraws it and confirms | Functional | FR-50 | Not run |
| TC-09-10 | One open Incident action and one open Follow-up | Edge case | E22, E23 | Not run |
| TC-09-11 | A Resolved incident | Functional | A7 | Not run |
| TC-09-12 | A double-click on "Add action" | Edge case | E4 | Not run |
| TC-09-13 | Meera marks an action done | Edge case | E9 | Not run |
| TC-09-14 | A phone-size window | Edge case | E39 | Not run |

## Test cases

### TC-09-01: He creates an Incident action and a Follow-up, each…
- **Spec scenario:** T1
- **Type:** Functional
- **Covers:** FR-30
- **People involved:** Responder (Karan)
- **Given:** Karan.
- **When:** He creates an Incident action and a Follow-up, each with owner, priority and due time.
- **Then:** Both appear in their groups and the timeline logs each.
- **Status:** Not run
- **Notes:** 

### TC-09-02: An action due yesterday and not Done
- **Spec scenario:** T2
- **Type:** Edge case
- **Covers:** FR-31, E18
- **People involved:** Any signed-in person
- **Given:** An action due yesterday and not Done.
- **Then:** It shows "Overdue" in text and is listed first in its sub-group.
- **Status:** Not run
- **Notes:** 

### TC-09-03: 3 To do, 2 In progress and 5 Done…
- **Spec scenario:** T3
- **Type:** Functional
- **Covers:** FR-34
- **People involved:** Any signed-in person
- **Given:** 3 To do, 2 In progress and 5 Done actions.
- **Then:** The header reads "3 open · 2 in progress · 5 done".
- **Status:** Not run
- **Notes:** 

### TC-09-04: Priya reassigns her action to Karan
- **Spec scenario:** T4
- **Type:** Edge case
- **Covers:** FR-32, E13
- **People involved:** Commander (Priya), Responder (Meera), Responder (Karan)
- **Given:** Meera is unavailable.
- **When:** Priya reassigns her action to Karan.
- **Then:** The owner changes and the timeline shows "from Meera to Karan by Priya".
- **Status:** Not run
- **Notes:** 

### TC-09-05: Meera (Responder)
- **Spec scenario:** T5
- **Type:** Permission
- **Covers:** FR-32, FR-4
- **People involved:** Responder (Meera)
- **Given:** Meera (Responder)
- **Then:** No Reassign control shows; a forced attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-09-06: Meera marks it done
- **Spec scenario:** T6
- **Type:** Functional
- **Covers:** A5
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Karan owns an action.
- **When:** Meera marks it done.
- **Then:** It is allowed and logged.
- **Status:** Not run
- **Notes:** 

### TC-09-07: An action is marked Done
- **Spec scenario:** T7
- **Type:** Functional
- **Covers:** FR-33
- **People involved:** Any signed-in person
- **Given:** An action is marked Done.
- **Then:** The timeline shows who completed it and when.
- **Status:** Not run
- **Notes:** 

### TC-09-08: Neha (Viewer)
- **Spec scenario:** T8
- **Type:** Permission
- **Covers:** FR-4, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **Then:** She sees the list and counts with no add, change or reassign controls; forced attempts are refused.
- **Status:** Not run
- **Notes:** 

### TC-09-09: Karan withdraws it and confirms
- **Spec scenario:** T9
- **Type:** Functional
- **Covers:** FR-50
- **People involved:** Responder (Karan)
- **Given:** A wrong action.
- **When:** Karan withdraws it and confirms.
- **Then:** It stays visible, struck through with who and when, and no longer counts.
- **Status:** Not run
- **Notes:** 

### TC-09-10: One open Incident action and one open Follow-up
- **Spec scenario:** T10
- **Type:** Edge case
- **Covers:** E22, E23
- **People involved:** Any signed-in person
- **Given:** One open Incident action and one open Follow-up.
- **Then:** Module 11 sees one open Incident action only.
- **Status:** Not run
- **Notes:** 

### TC-09-11: A Resolved incident
- **Spec scenario:** T11
- **Type:** Functional
- **Covers:** A7
- **People involved:** Any signed-in person
- **Given:** A Resolved incident.
- **Then:** Incident actions are locked and a new Follow-up can still be added.
- **Status:** Not run
- **Notes:** 

### TC-09-12: A double-click on "Add action"
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** E4
- **People involved:** Any signed-in person
- **Given:** A double-click on "Add action"
- **Then:** Exactly one action is created.
- **Status:** Not run
- **Notes:** 

### TC-09-13: Meera marks an action done
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** E9
- **People involved:** Responder (Meera), Viewer (Neha)
- **Given:** Neha has the list open.
- **When:** Meera marks an action done.
- **Then:** Neha's counts update without refresh.
- **Status:** Not run
- **Notes:** 

### TC-09-14: A phone-size window
- **Spec scenario:** T14
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** Actions are readable and usable in one column.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E13 | Owner not available | Must | TC-09-04 |
| E18 | Due time is in the past | Should | TC-09-02 |
| E14 | Owner removed or inactive | Defer | **Not named by any test case** |

