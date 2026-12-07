# Test cases: Module 03, Timeline & Audit Trail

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
| TC-03-01 | Entries are added | Functional | FR-35, FR-36 | Not run |
| TC-03-02 | Every event type | Functional | FR-35 | Not run |
| TC-03-03 | Severity wording | Functional | FR-40, FR-35 | Not run |
| TC-03-04 | Order toggle | Functional | FR-35 | Not run |
| TC-03-05 | Filters | Edge case | E38 | Not run |
| TC-03-06 | Jump to latest | Edge case | E38 | Not run |
| TC-03-07 | No delete | Functional | FR-36, FR-50, A8 | Not run |
| TC-03-08 | Withdraw keeps the original | Edge case | FR-50, E15 | Not run |
| TC-03-09 | Edit shows editor | Edge case | FR-51, E15 | Not run |
| TC-03-10 | Simultaneous edit | Edge case | E8 | Not run |
| TC-03-11 | Viewer cannot edit or withdraw | Permission | FR-4, Sec 3.3 | Not run |
| TC-03-12 | Time display | Edge case | A10, E19, Sec 9 | Not run |
| TC-03-13 | Timeline in write-up | Functional | FR-37 | Not run |
| TC-03-14 | Assistant tag | Skill | G3, G5 | Not run |
| TC-03-15 | Live entry | Edge case | FR-35, E9 | Not run |

## Test cases

### TC-03-01: Entries are added
- **Spec scenario:** Scenario 1
- **Type:** Functional
- **Covers:** FR-35, FR-36
- **People involved:** Responder (Meera)
- **Given:** Meera declares an incident, posts an update, adds a note and creates an action.
- **When:** The timeline is opened.
- **Then:** Four entries appear with her name and the time.
- **Status:** Not run
- **Notes:** 

### TC-03-02: Every event type
- **Spec scenario:** Scenario 2
- **Type:** Functional
- **Covers:** FR-35
- **People involved:** Any signed-in person
- **Given:** Status change, severity change, role assignment, system change, action completion, resolve, reopen and write-up save each done once.
- **Then:** Each adds an entry in the standard wording.
- **Status:** Not run
- **Notes:** 

### TC-03-03: Severity wording
- **Spec scenario:** Scenario 3
- **Type:** Functional
- **Covers:** FR-40, FR-35
- **People involved:** Commander (Arjun)
- **Given:** Arjun changes severity SEV3 to SEV2.
- **Then:** The entry reads "SEV3 → SEV2 by Arjun".
- **Status:** Not run
- **Notes:** 

### TC-03-04: Order toggle
- **Spec scenario:** Scenario 4
- **Type:** Functional
- **Covers:** FR-35
- **People involved:** Any signed-in person
- **Given:** A timeline with several entries.
- **When:** "Newest first" is chosen.
- **Then:** The order reverses; choosing "Oldest first" restores it.
- **Status:** Not run
- **Notes:** 

### TC-03-05: Filters
- **Spec scenario:** Scenario 5
- **Type:** Edge case
- **Covers:** E38
- **People involved:** Any signed-in person
- **Given:** The live incident.
- **When:** "Updates" is chosen.
- **Then:** Only update entries show; when "Actions" is chosen, only action entries show.
- **Status:** Not run
- **Notes:** 

### TC-03-06: Jump to latest
- **Spec scenario:** Scenario 6
- **Type:** Edge case
- **Covers:** E38
- **People involved:** Any signed-in person
- **Given:** A long timeline.
- **When:** "Jump to latest" is pressed.
- **Then:** The newest entry is shown.
- **Status:** Not run
- **Notes:** 

### TC-03-07: No delete
- **Spec scenario:** Scenario 7
- **Type:** Functional
- **Covers:** FR-36, FR-50, A8
- **People involved:** Any signed-in person
- **Given:** Any role.
- **When:** Looking at timeline entries, notes, updates and actions.
- **Then:** No Delete control exists.
- **Status:** Not run
- **Notes:** 

### TC-03-08: Withdraw keeps the original
- **Spec scenario:** Scenario 8
- **Type:** Edge case
- **Covers:** FR-50, E15
- **People involved:** Responder (Karan)
- **Given:** Karan withdraws his note and confirms.
- **Then:** It is struck through with "Withdrawn by Karan at [time]" and "Show original" shows the full text.
- **Status:** Not run
- **Notes:** 

### TC-03-09: Edit shows editor
- **Spec scenario:** Scenario 9
- **Type:** Edge case
- **Covers:** FR-51, E15
- **People involved:** Responder (Meera)
- **Given:** Meera edits an update.
- **Then:** It shows "edited by Meera Iyer at [time]" and history shows the earlier text.
- **Status:** Not run
- **Notes:** 

### TC-03-10: Simultaneous edit
- **Spec scenario:** Scenario 10
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Meera and Karan edit the same note and both save.
- **Then:** The later save is shown, history holds both, and two edit entries are on the timeline.
- **Status:** Not run
- **Notes:** 

### TC-03-11: Viewer cannot edit or withdraw
- **Spec scenario:** Scenario 11
- **Type:** Permission
- **Covers:** FR-4, Sec 3.3
- **People involved:** Viewer (Neha)
- **Given:** Neha views a note.
- **Then:** No Edit or Withdraw button is shown, and an attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-03-12: Time display
- **Spec scenario:** Scenario 12
- **Type:** Edge case
- **Covers:** A10, E19, Sec 9
- **People involved:** Any signed-in person
- **Given:** Any entry.
- **Then:** It shows "x min ago" and the exact time with zone on hover or tap.
- **Status:** Not run
- **Notes:** 

### TC-03-13: Timeline in write-up
- **Spec scenario:** Scenario 13
- **Type:** Functional
- **Covers:** FR-37
- **People involved:** Any signed-in person
- **Given:** The resolved incident's write-up.
- **Then:** The full timeline is shown.
- **Status:** Not run
- **Notes:** 

### TC-03-14: Assistant tag
- **Spec scenario:** Scenario 14
- **Type:** Skill
- **Covers:** G3, G5
- **People involved:** Responder (Meera)
- **Given:** A Draft update accepted by Meera.
- **Then:** The entry names Meera and carries the "assistant-drafted" tag.
- **Status:** Not run
- **Notes:** 

### TC-03-15: Live entry
- **Spec scenario:** Scenario 15
- **Type:** Edge case
- **Covers:** FR-35, E9
- **People involved:** Commander (Priya), Viewer (Neha)
- **Given:** Neha is viewing.
- **When:** Priya posts an update.
- **Then:** The entry appears without refresh.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E8 | Two people edit the same thing at once | Must | TC-03-10 |
| E15 | A note or update has a mistake | Must | TC-03-08, TC-03-09 |
| E19 | Time zones | Should | TC-03-12 |
| E38 | Very long timeline | Should | TC-03-05, TC-03-06 |
| N1 | Sensitive information pasted in a note by mistake | Must | **Not named by any test case** |
| N2 | An item is withdrawn after being edited | Should | **Not named by any test case** |
| N3 | Someone tries to remove a timeline entry | Must | **Not named by any test case** |
| N4 | Viewer opens the timeline while an entry is being added | Should | **Not named by any test case** |
| N5 | Incident spans midnight or several days | Could | **Not named by any test case** |
| N6 | An entry's person is the same as another's | Must | **Not named by any test case** |
| N7 | Two entries have the same time to the second | Must | **Not named by any test case** |

