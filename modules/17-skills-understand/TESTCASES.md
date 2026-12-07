# Test cases: Module 17, Skills: Understand What's Broken

| | |
|---|---|
| **Spec** | [SPEC.md](SPEC.md) (section 12 holds the scenarios these cases expand) |
| **Test cases** | 14 |
| **Status** | Not built |

## How to use this file
- Each test case expands one scenario from SPEC section 12 into Given / When / Then. The scenario's own id (for example "Scenario 3" or "T3") is shown so TASKLIST.md and PLAN.md references still work.
- Set each case's **Status** to Pass, Fail or Blocked as you run it, and write what you saw under **Notes**. Update the table below to match.
- Use the sample data in Module 01 (Priya Nair and Arjun Mehta are Commanders, Meera Iyer and Karan Shah are Responders, Neha Kapoor is a Viewer; the live "Checkout payments failing" incident and the resolved "Search results slow for some users" incident).
- Where a case needs a later module, mark it Blocked and say which.
- If the spec and a test case disagree, the spec wins; fix this file.

## Index
| ID | Title | Type | Covers | Status |
|---|---|---|---|---|
| TC-17-01 | Meera selects Suggest impact | Skill | SK05, G1 | Not built |
| TC-17-02 | The sentence is drafted | Skill | SK05, G2 | Not built |
| TC-17-03 | The person selects Seen this before? | Skill | SK06 | Not built |
| TC-17-04 | Selected | Edge case | SK06, SE15 | Not built |
| TC-17-05 | The person discards | Skill | SK06, G1 | Not built |
| TC-17-06 | Need ideas? is used | Edge case | SK07, SE4 | Not built |
| TC-17-07 | Used | Skill | SK07 | Not built |
| TC-17-08 | Tidied and posted | Skill | SK08, FR-50 | Not built |
| TC-17-09 | Tidied | Skill | SK08, G2 | Not built |
| TC-17-10 | She opens What's broken | Permission | SE10, G6 | Not built |
| TC-17-11 | Any button is used | Edge case | SE3, G7 | Not built |
| TC-17-12 | Tidy note is selected | Edge case | SE5, G10 | Not built |
| TC-17-13 | Another person adds a note | Permission | SE6 | Not built |
| TC-17-14 | Saved | Skill | SK05, G5 | Not built |

## Test cases

### TC-17-01: Meera selects Suggest impact
- **Spec scenario:** T1
- **Type:** Skill
- **Covers:** SK05, G1
- **People involved:** Responder (Meera)
- **Given:** The Declare form with description "payments erroring"
- **When:** Meera selects Suggest impact.
- **Then:** A plain sentence of at most 25 words appears with "Not known yet" items; the field is unchanged until Use this.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-02: The sentence is drafted
- **Spec scenario:** T2
- **Type:** Skill
- **Covers:** SK05, G2
- **People involved:** Any signed-in person
- **Given:** The record does not say browsing is fine.
- **When:** The sentence is drafted.
- **Then:** It does not claim browsing is unaffected.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-03: The person selects Seen this before?
- **Spec scenario:** T3
- **Type:** Skill
- **Covers:** SK06
- **People involved:** Any signed-in person
- **Given:** A new incident on the Search system.
- **When:** The person selects Seen this before?
- **Then:** "Search results slow for some users" appears with severity, duration, what was found, fix and lessons, or "Not stated" where empty.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-04: Selected
- **Spec scenario:** T4
- **Type:** Edge case
- **Covers:** SK06, SE15
- **People involved:** Any signed-in person
- **Given:** Checkout payments failing.
- **When:** Selected.
- **Then:** "No similar past incidents" is shown.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-05: The person discards
- **Spec scenario:** T5
- **Type:** Skill
- **Covers:** SK06, G1
- **People involved:** Any signed-in person
- **Given:** A match is shown.
- **When:** The person discards.
- **Then:** The incident has no new note.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-06: Need ideas? is used
- **Spec scenario:** T6
- **Type:** Edge case
- **Covers:** SK07, SE4
- **People involved:** Any signed-in person
- **Given:** Notes naming two theories.
- **When:** Need ideas? is used.
- **Then:** Both are listed as possibilities and no one is chosen.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-07: Used
- **Spec scenario:** T7
- **Type:** Skill
- **Covers:** SK07
- **People involved:** Any signed-in person
- **Given:** An empty incident.
- **When:** Used.
- **Then:** The three general questions appear with "No findings recorded yet".
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-08: Tidied and posted
- **Spec scenario:** T8
- **Type:** Skill
- **Covers:** SK08, FR-50
- **People involved:** Any signed-in person
- **Given:** A typed rough note.
- **When:** Tidied and posted.
- **Then:** The posted note shows the tidied text and "View original" shows the typed text.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-09: Tidied
- **Spec scenario:** T9
- **Type:** Skill
- **Covers:** SK08, G2
- **People involved:** Any signed-in person
- **Given:** "maybe" in the note.
- **When:** Tidied.
- **Then:** The tidied note still says "may" or "not confirmed".
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-10: She opens What's broken
- **Spec scenario:** T10
- **Type:** Permission
- **Covers:** SE10, G6
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **When:** She opens What's broken.
- **Then:** None of the four buttons appear, and a direct attempt is refused.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-11: Any button is used
- **Spec scenario:** T11
- **Type:** Edge case
- **Covers:** SE3, G7
- **People involved:** Any signed-in person
- **Given:** Skills are unavailable.
- **When:** Any button is used.
- **Then:** The friendly message appears and notes, impact edits and declaring still work.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-12: Tidy note is selected
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** SE5, G10
- **People involved:** Any signed-in person
- **Given:** A note containing a password-like text.
- **When:** Tidy note is selected.
- **Then:** A warning appears before use and the text is not repeated outside the note.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-13: Another person adds a note
- **Spec scenario:** T13
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Any signed-in person
- **Given:** A panel is open.
- **When:** Another person adds a note.
- **Then:** "Incident has changed since this was drafted: refresh?" appears.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-17-14: Saved
- **Spec scenario:** T14
- **Type:** Skill
- **Covers:** SK05, G5
- **People involved:** Any signed-in person
- **Given:** Use this on the incident page.
- **When:** Saved.
- **Then:** The timeline shows the impact edit and the skill name.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Not enough information | Must | **Not named by any test case** |
| SE2 | Output wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill unavailable or slow | Must | TC-17-11 |
| SE4 | Notes contain conflicting theories | Must | TC-17-06 |
| SE5 | Sensitive information in the input | Should | TC-17-12 |
| SE6 | Incident changes while panel open | Should | TC-17-13 |
| SE8 | Same skill used repeatedly | Should | **Not named by any test case** |
| SE10 | Viewer tries these skills | Must | TC-17-10 |
| SE15 | No similar past incident | Should | TC-17-04 |

