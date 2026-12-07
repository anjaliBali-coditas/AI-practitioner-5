# Test cases: Module 15, Skills Framework & Safety

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 18 |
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
| TC-15-01 | Meera clicks "Draft update" | Skill | G1, G3, G4, SK09 | Not run |
| TC-15-02 | She edits one line, uses it and posts | Skill | G3, G5 | Not run |
| TC-15-03 | She discards a draft | Skill | G4 | Not run |
| TC-15-04 | Neha (Viewer) opens an incident | Permission | G6, SE10, A15 | Not run |
| TC-15-05 | Neha reaches Draft update by another route | Permission | SE10, permission | Not run |
| TC-15-06 | Neha clicks "Catch me up" | Skill | SK03, G1 | Not run |
| TC-15-07 | Skills are unavailable | Edge case | G7, SE3 | Not run |
| TC-15-08 | Catch me up runs | Edge case | SE1, G2 | Not run |
| TC-15-09 | Notes contain two different theories | Edge case | SE4 | Not run |
| TC-15-10 | Meera pastes "password: hunter2" in the update box and… | Edge case | SK20, G10, SE5 | Not run |
| TC-15-11 | She clicks "Hide flagged text" | Skill | SK20 | Not run |
| TC-15-12 | She clicks "Post anyway" | Skill | SK20 | Not run |
| TC-15-13 | Karan posts an update while Meera's draft is open | Permission | SE6 | Not run |
| TC-15-14 | Meera and Karan both draft | Edge case | SE7 | Not run |
| TC-15-15 | A note says a named person broke the system | Edge case | G8, N15-1 | Not run |
| TC-15-16 | A Customer-facing draft | Edge case | SE9, A17 | Not run |
| TC-15-17 | Responder Meera sees a severity suggestion | Permission | permission, SE11 | Not run |
| TC-15-18 | The assistant has not replied after 30 seconds | Edge case | G11, SE3 | Not run |

## Test cases

### TC-15-01: Meera clicks "Draft update"
- **Spec scenario:** Scenario 1
- **Type:** Skill
- **Covers:** G1, G3, G4, SK09
- **People involved:** Responder (Meera)
- **Given:** Meera clicks "Draft update"
- **Then:** The panel shows the result tagged "Drafted by assistant" with Use this, Edit, Try again, Discard, and no update exists until she posts..
- **Status:** Not run
- **Notes:** 

### TC-15-02: She edits one line, uses it and posts
- **Spec scenario:** Scenario 2
- **Type:** Skill
- **Covers:** G3, G5
- **People involved:** Any signed-in person
- **Given:** She edits one line, uses it and posts.
- **Then:** The timeline entry shows her as author with "assistant-drafted using Draft update"..
- **Status:** Not run
- **Notes:** 

### TC-15-03: She discards a draft
- **Spec scenario:** Scenario 3
- **Type:** Skill
- **Covers:** G4
- **People involved:** Any signed-in person
- **Given:** She discards a draft.
- **Then:** Nothing is added to the timeline..
- **Status:** Not run
- **Notes:** 

### TC-15-04: Neha (Viewer) opens an incident
- **Spec scenario:** Scenario 4
- **Type:** Permission
- **Covers:** G6, SE10, A15
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer) opens an incident.
- **Then:** She sees only Catch me up, Timeline narrative and Leadership summary..
- **Status:** Not run
- **Notes:** 

### TC-15-05: Neha reaches Draft update by another route
- **Spec scenario:** Scenario 5
- **Type:** Permission
- **Covers:** SE10, permission
- **People involved:** Viewer (Neha)
- **Given:** Neha reaches Draft update by another route.
- **Then:** It is refused..
- **Status:** Not run
- **Notes:** 

### TC-15-06: Neha clicks "Catch me up"
- **Spec scenario:** Scenario 6
- **Type:** Skill
- **Covers:** SK03, G1
- **People involved:** Viewer (Neha)
- **Given:** Neha clicks "Catch me up"
- **Then:** A briefing shows and nothing is written to the incident..
- **Status:** Not run
- **Notes:** 

### TC-15-07: Skills are unavailable
- **Spec scenario:** Scenario 7
- **Type:** Edge case
- **Covers:** G7, SE3
- **People involved:** Commander (Arjun), Responder (Meera)
- **Given:** Skills are unavailable.
- **Then:** Meera can declare, post an update, and Arjun can resolve, and the write-up can be completed..
- **Status:** Not run
- **Notes:** 

### TC-15-08: Catch me up runs
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** SE1, G2
- **People involved:** Any signed-in person
- **Given:** A new incident with no notes.
- **When:** Catch me up runs.
- **Then:** It says what is missing ("No findings recorded yet") and invents nothing..
- **Status:** Not run
- **Notes:** 

### TC-15-09: Notes contain two different theories
- **Spec scenario:** Scenario 9
- **Type:** Edge case
- **Covers:** SE4
- **People involved:** Any signed-in person
- **Given:** Notes contain two different theories.
- **Then:** Both appear as possibilities..
- **Status:** Not run
- **Notes:** 

### TC-15-10: Meera pastes "password: hunter2" in the update box and…
- **Spec scenario:** Scenario 10
- **Type:** Edge case
- **Covers:** SK20, G10, SE5
- **People involved:** Responder (Meera)
- **Given:** Meera pastes "password: hunter2" in the update box and clicks "Post update"
- **Then:** The warning appears with three choices and nothing is posted yet..
- **Status:** Not run
- **Notes:** 

### TC-15-11: She clicks "Hide flagged text"
- **Spec scenario:** Scenario 11
- **Type:** Skill
- **Covers:** SK20
- **People involved:** Any signed-in person
- **Given:** She clicks "Hide flagged text"
- **Then:** The box shows "[removed]" and still needs "Post update"..
- **Status:** Not run
- **Notes:** 

### TC-15-12: She clicks "Post anyway"
- **Spec scenario:** Scenario 12
- **Type:** Skill
- **Covers:** SK20
- **People involved:** Any signed-in person
- **Given:** She clicks "Post anyway"
- **Then:** It posts and the use record notes the warning..
- **Status:** Not run
- **Notes:** 

### TC-15-13: Karan posts an update while Meera's draft is open
- **Spec scenario:** Scenario 13
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Karan posts an update while Meera's draft is open.
- **Then:** Her panel shows "Incident has changed since this was drafted: refresh?".
- **Status:** Not run
- **Notes:** 

### TC-15-14: Meera and Karan both draft
- **Spec scenario:** Scenario 14
- **Type:** Edge case
- **Covers:** SE7
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Meera and Karan both draft.
- **Then:** Each sees only their own and posting one does not remove the other..
- **Status:** Not run
- **Notes:** 

### TC-15-15: A note says a named person broke the system
- **Spec scenario:** Scenario 15
- **Type:** Edge case
- **Covers:** G8, N15-1
- **People involved:** Any signed-in person
- **Given:** A note says a named person broke the system.
- **Then:** The draft refers to the change, not the person..
- **Status:** Not run
- **Notes:** 

### TC-15-16: A Customer-facing draft
- **Spec scenario:** Scenario 16
- **Type:** Edge case
- **Covers:** SE9, A17
- **People involved:** Any signed-in person
- **Given:** A Customer-facing draft.
- **Then:** It can be copied but nothing leaves the app..
- **Status:** Not run
- **Notes:** 

### TC-15-17: Responder Meera sees a severity suggestion
- **Spec scenario:** Scenario 17
- **Type:** Permission
- **Covers:** permission, SE11
- **People involved:** Responder (Meera)
- **Given:** Responder Meera sees a severity suggestion.
- **Then:** She cannot apply it..
- **Status:** Not run
- **Notes:** 

### TC-15-18: The assistant has not replied after 30 seconds
- **Spec scenario:** Scenario 18
- **Type:** Edge case
- **Covers:** G11, SE3
- **People involved:** Any signed-in person
- **Given:** The assistant has not replied after 30 seconds.
- **Then:** The unavailable message shows and the boxes remain usable..
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Not enough information | Must | TC-15-08 |
| SE2 | Output wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill slow or unavailable | Must | TC-15-07, TC-15-18 |
| SE4 | Conflicting theories in notes | Must | TC-15-09 |
| SE5 | Sensitive information appears | Should | TC-15-10 |
| SE6 | Incident changes while draft is open | Should | TC-15-13 |
| SE7 | Two people use the same skill | Should | TC-15-14 |
| SE8 | Same skill repeatedly | Should | **Not named by any test case** |
| SE9 | Customer-facing draft | Must | TC-15-16 |
| SE10 | Viewer tries a restricted skill | Must | TC-15-04, TC-15-05 |
| SE11 | Severity advisor disagrees with Commander | Must | TC-15-17 |
| SE12 to SE17 | Skill-specific cases (nothing changed; duplicate action; unknown owner left "Una | as in Section 12.5 | **Not named by any test case** |
| N15-1 | A note blames a named person | Must | TC-15-15 |
| N15-2 | Person signs out or leaves with a draft waiting | Should | **Not named by any test case** |
| N15-3 | Result arrives after the person left the screen | Should | **Not named by any test case** |
| N15-4 | Skill asked on a Resolved incident | Should | **Not named by any test case** |
| N15-5 | The sensitive check flags something harmless | Should | **Not named by any test case** |
| N15-6 | Sensitive content already posted | Should | **Not named by any test case** |
| N15-7 | Person presses Use this twice | Must | **Not named by any test case** |

