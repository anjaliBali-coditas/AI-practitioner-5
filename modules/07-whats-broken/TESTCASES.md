# Test cases: Module 07, What's Broken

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
| TC-07-01 | Anyone opens What's broken | Functional | FR-21 | Not run |
| TC-07-02 | He adds Notifications, removes it | Functional | FR-22, A4 | Not run |
| TC-07-03 | Arjun tries to remove it | Functional | FR-22, A4 | Not run |
| TC-07-04 | Meera (Responder) | Permission | FR-22, FR-4 | Not run |
| TC-07-05 | She edits customer impact | Functional | FR-23 | Not run |
| TC-07-06 | Karan adds a note | Functional | FR-24 | Not run |
| TC-07-07 | Karan withdraws it and confirms | Edge case | E15, FR-50 | Not run |
| TC-07-08 | Meera corrects it | Edge case | E15, FR-51 | Not run |
| TC-07-09 | The note box | Edge case | E40 | Not run |
| TC-07-10 | Neha (Viewer) | Permission | FR-4, E32 | Not run |
| TC-07-11 | Meera and Karan edit impact at the same time | Edge case | E8 | Not run |
| TC-07-12 | The connection drops while adding a note | Edge case | E21 | Not run |
| TC-07-13 | A Resolved incident | Functional | A7 | Not run |
| TC-07-14 | A phone-size window | Edge case | E39 | Not run |

## Test cases

### TC-07-01: Anyone opens What's broken
- **Spec scenario:** T1
- **Type:** Functional
- **Covers:** FR-21
- **People involved:** Any signed-in person
- **Given:** The Checkout incident.
- **When:** Anyone opens What's broken.
- **Then:** Payments and Database/Storage show owner team and on-call contact.
- **Status:** Not run
- **Notes:** 

### TC-07-02: He adds Notifications, removes it
- **Spec scenario:** T2
- **Type:** Functional
- **Covers:** FR-22, A4
- **People involved:** Commander (Arjun)
- **Given:** Arjun.
- **When:** He adds Notifications, removes it.
- **Then:** Both steps show on the timeline.
- **Status:** Not run
- **Notes:** 

### TC-07-03: Arjun tries to remove it
- **Spec scenario:** T3
- **Type:** Functional
- **Covers:** FR-22, A4
- **People involved:** Commander (Arjun)
- **Given:** Only Payments remains.
- **When:** Arjun tries to remove it.
- **Then:** It is blocked with "An incident needs at least one affected system."
- **Status:** Not run
- **Notes:** 

### TC-07-04: Meera (Responder)
- **Spec scenario:** T4
- **Type:** Permission
- **Covers:** FR-22, FR-4
- **People involved:** Responder (Meera)
- **Given:** Meera (Responder)
- **Then:** She sees no Add system or Remove; when she forces it, then it is refused.
- **Status:** Not run
- **Notes:** 

### TC-07-05: She edits customer impact
- **Spec scenario:** T5
- **Type:** Functional
- **Covers:** FR-23
- **People involved:** Responder (Meera)
- **Given:** Meera.
- **When:** She edits customer impact.
- **Then:** The new text shows with "edited by Meera at [time]" and the timeline logs it.
- **Status:** Not run
- **Notes:** 

### TC-07-06: Karan adds a note
- **Spec scenario:** T6
- **Type:** Functional
- **Covers:** FR-24
- **People involved:** Responder (Karan)
- **Given:** Karan adds a note.
- **Then:** It shows his name and time and is separate from the Updates section.
- **Status:** Not run
- **Notes:** 

### TC-07-07: Karan withdraws it and confirms
- **Spec scenario:** T7
- **Type:** Edge case
- **Covers:** E15, FR-50
- **People involved:** Responder (Karan)
- **Given:** A wrong note.
- **When:** Karan withdraws it and confirms.
- **Then:** It stays visible, struck through with who and when, and "Show original" reveals the text.
- **Status:** Not run
- **Notes:** 

### TC-07-08: Meera corrects it
- **Spec scenario:** T8
- **Type:** Edge case
- **Covers:** E15, FR-51
- **People involved:** Responder (Meera)
- **Given:** A note with a typo.
- **When:** Meera corrects it.
- **Then:** "edited by Meera at [time]" shows and the original is viewable.
- **Status:** Not run
- **Notes:** 

### TC-07-09: The note box
- **Spec scenario:** T9
- **Type:** Edge case
- **Covers:** E40
- **People involved:** Any signed-in person
- **Given:** The note box.
- **Then:** The line "Don't paste passwords or customer personal data" is visible beneath it.
- **Status:** Not run
- **Notes:** 

### TC-07-10: Neha (Viewer)
- **Spec scenario:** T10
- **Type:** Permission
- **Covers:** FR-4, E32
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **Then:** She sees systems, impact and notes with no edit controls; a forced attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-07-11: Meera and Karan edit impact at the same time
- **Spec scenario:** T11
- **Type:** Edge case
- **Covers:** E8
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Meera and Karan edit impact at the same time.
- **Then:** Last save wins and both edits are logged.
- **Status:** Not run
- **Notes:** 

### TC-07-12: The connection drops while adding a note
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** E21
- **People involved:** Any signed-in person
- **Given:** The connection drops while adding a note.
- **Then:** "Not sent. Your text is still here." shows and the text remains.
- **Status:** Not run
- **Notes:** 

### TC-07-13: A Resolved incident
- **Spec scenario:** T13
- **Type:** Functional
- **Covers:** A7
- **People involved:** Any signed-in person
- **Given:** A Resolved incident.
- **Then:** Notes, impact and systems cannot be changed.
- **Status:** Not run
- **Notes:** 

### TC-07-14: A phone-size window
- **Spec scenario:** T14
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** The section is one column and readable without sideways scrolling.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E15 | Mistake in a note | Must | TC-07-07, TC-07-08 |
| E40 | Sensitive information typed into notes | Could | TC-07-09 |

