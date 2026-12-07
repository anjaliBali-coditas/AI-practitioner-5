# Test cases: Module 19, Skills: Track Actions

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
| TC-19-01 | Meera pastes notes with three tasks | Skill | SK13 | Not run |
| TC-19-02 | Proposed | Edge case | SK13, SE14 | Not run |
| TC-19-03 | Proposed | Edge case | SK13, SE13 | Not run |
| TC-19-04 | The person discards all | Skill | SK13, G1 | Not run |
| TC-19-05 | Created | Skill | SK13, G5 | Not run |
| TC-19-06 | Proposed | Skill | SK13 | Not run |
| TC-19-07 | Suggest follow-ups is used | Skill | SK14 | Not built |
| TC-19-08 | Used | Edge case | SK14, SE1 | Not built |
| TC-19-09 | Resolving | Edge case | SK14, E23 | Not built |
| TC-19-10 | Chase actions is used | Skill | SK15 | Not built |
| TC-19-11 | She opens Actions | Permission | G6, SE10 | Not run |
| TC-19-12 | The person selects Paste notes to find actions | Edge case | SE3, G7 | Not run |
| TC-19-13 | Proposals are made | Edge case | SE5, G10 | Not run |
| TC-19-14 | Another action is added | Permission | SE6 | Not run |

## Test cases

### TC-19-01: Meera pastes notes with three tasks
- **Spec scenario:** T1
- **Type:** Skill
- **Covers:** SK13
- **People involved:** Responder (Meera)
- **Given:** The Actions section on Checkout payments failing.
- **When:** Meera pastes notes with three tasks.
- **Then:** Three proposals appear and each can be accepted separately.
- **Status:** Not run
- **Notes:** 

### TC-19-02: Proposed
- **Spec scenario:** T2
- **Type:** Edge case
- **Covers:** SK13, SE14
- **People involved:** Any signed-in person
- **Given:** A task with no person named.
- **When:** Proposed.
- **Then:** Owner is "Unassigned".
- **Status:** Not run
- **Notes:** 

### TC-19-03: Proposed
- **Spec scenario:** T3
- **Type:** Edge case
- **Covers:** SK13, SE13
- **People involved:** Responder (Karan)
- **Given:** The text "Karan to roll back the database change"
- **When:** Proposed.
- **Then:** The row shows "Possible duplicate of" the existing in-progress action and can still be accepted.
- **Status:** Not run
- **Notes:** 

### TC-19-04: The person discards all
- **Spec scenario:** T4
- **Type:** Skill
- **Covers:** SK13, G1
- **People involved:** Any signed-in person
- **Given:** Proposals are shown.
- **When:** The person discards all.
- **Then:** No action is created and the timeline is unchanged.
- **Status:** Not run
- **Notes:** 

### TC-19-05: Created
- **Spec scenario:** T5
- **Type:** Skill
- **Covers:** SK13, G5
- **People involved:** Responder (Meera)
- **Given:** She accepts proposal 2.
- **When:** Created.
- **Then:** The timeline reads "Meera created an action... drafted with Action extractor".
- **Status:** Not run
- **Notes:** 

### TC-19-06: Proposed
- **Spec scenario:** T6
- **Type:** Skill
- **Covers:** SK13
- **People involved:** Any signed-in person
- **Given:** The text names "Sam", who is not a user.
- **When:** Proposed.
- **Then:** Owner is "Unassigned" and a line says Sam is not a user.
- **Status:** Not run
- **Notes:** 

### TC-19-07: Suggest follow-ups is used
- **Spec scenario:** T7
- **Type:** Skill
- **Covers:** SK14
- **People involved:** Any signed-in person
- **Given:** Checkout payments failing is resolved with a recorded cause.
- **When:** Suggest follow-ups is used.
- **Then:** Each suggestion is typed Follow-up, Unassigned, and shows the recorded line it came from.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-19-08: Used
- **Spec scenario:** T8
- **Type:** Edge case
- **Covers:** SK14, SE1
- **People involved:** Any signed-in person
- **Given:** Search results slow for some users has no recorded cause.
- **When:** Used.
- **Then:** "No cause recorded yet, so no follow-ups are suggested." appears and nothing is proposed.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-19-09: Resolving
- **Spec scenario:** T9
- **Type:** Edge case
- **Covers:** SK14, E23
- **People involved:** Any signed-in person
- **Given:** Only follow-ups are open.
- **When:** Resolving.
- **Then:** No open-action warning appears, as before.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-19-10: Chase actions is used
- **Spec scenario:** T10
- **Type:** Skill
- **Covers:** SK15
- **People involved:** Responder (Meera)
- **Given:** The Checkout action due 14:40 is open at 14:45.
- **When:** Chase actions is used.
- **Then:** It lists that action under Overdue with "Ask: Meera Iyer" and changes nothing.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-19-11: She opens Actions
- **Spec scenario:** T11
- **Type:** Permission
- **Covers:** G6, SE10
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **When:** She opens Actions.
- **Then:** No skill buttons appear and a direct attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-19-12: The person selects Paste notes to find actions
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** SE3, G7
- **People involved:** Any signed-in person
- **Given:** Skills are unavailable.
- **When:** The person selects Paste notes to find actions.
- **Then:** The friendly message shows and the normal add-action form works.
- **Status:** Not run
- **Notes:** 

### TC-19-13: Proposals are made
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** SE5, G10
- **People involved:** Any signed-in person
- **Given:** The pasted text holds a password-like string.
- **When:** Proposals are made.
- **Then:** A warning shows and the string is not in any title.
- **Status:** Not run
- **Notes:** 

### TC-19-14: Another action is added
- **Spec scenario:** T14
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Any signed-in person
- **Given:** A panel is open.
- **When:** Another action is added.
- **Then:** "Incident has changed since this was drafted: refresh?" appears.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Not enough information | Must | TC-19-08 |
| SE2 | Output wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill unavailable | Must | TC-19-12 |
| SE5 | Sensitive text in pasted notes | Should | TC-19-13 |
| SE6 | Actions change while panel open | Should | TC-19-14 |
| SE7 | Two people use the skill at once | Should | **Not named by any test case** |
| SE8 | Repeated use | Should | **Not named by any test case** |
| SE10 | Viewer tries a skill | Must | TC-19-11 |
| SE13 | Proposal duplicates an existing action | Should | TC-19-03 |
| SE14 | Owner cannot be identified | Must | TC-19-02 |
| SE16 | Resolved incident | Should | **Not named by any test case** |

