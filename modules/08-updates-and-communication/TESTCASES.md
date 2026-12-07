# Test cases: Module 08, Updates & Communication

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
| TC-08-01 | She posts an update | Functional | FR-25 | Not run |
| TC-08-02 | Three updates and several notes | Functional | FR-26 | Not run |
| TC-08-03 | Anyone presses "Copy update" | Edge case | FR-27, E16 | Not run |
| TC-08-04 | Neha (Viewer) | Permission | FR-27, G6 | Not run |
| TC-08-05 | Meera sets next update due in the past | Edge case | FR-28, E17 | Not run |
| TC-08-06 | An update is posted | Edge case | E17 | Not run |
| TC-08-07 | Arjun changes status | Functional | FR-29, A9 | Not run |
| TC-08-08 | Meera presses "Post update" | Edge case | E21 | Not run |
| TC-08-09 | A double-click on "Post update" | Edge case | E4 | Not run |
| TC-08-10 | Meera withdraws it | Edge case | E15, FR-50 | Not run |
| TC-08-11 | An edited update | Functional | FR-51 | Not run |
| TC-08-12 | The update box | Edge case | E40 | Not run |
| TC-08-13 | A Resolved incident | Functional | A7 | Not run |
| TC-08-14 | A phone-size window | Edge case | E39 | Not run |
| TC-08-15 | A viewer in another time zone | Edge case | FR-27, E19 | Not run |

## Test cases

### TC-08-01: She posts an update
- **Spec scenario:** T1
- **Type:** Functional
- **Covers:** FR-25
- **People involved:** Responder (Meera)
- **Given:** Meera.
- **When:** She posts an update.
- **Then:** It shows her name, time, and the status and severity at that moment, and the timeline logs it.
- **Status:** Not run
- **Notes:** 

### TC-08-02: Three updates and several notes
- **Spec scenario:** T2
- **Type:** Functional
- **Covers:** FR-26
- **People involved:** Any signed-in person
- **Given:** Three updates and several notes.
- **Then:** Updates list newest first and notes are in a separate area.
- **Status:** Not run
- **Notes:** 

### TC-08-03: Anyone presses "Copy update"
- **Spec scenario:** T3
- **Type:** Edge case
- **Covers:** FR-27, E16
- **People involved:** Commander
- **Given:** An update on the Checkout incident.
- **When:** Anyone presses "Copy update"
- **Then:** The clipboard holds the headline with severity, the update line with time and next-update time, and the Affected and Commander line.
- **Status:** Not run
- **Notes:** 

### TC-08-04: Neha (Viewer)
- **Spec scenario:** T4
- **Type:** Permission
- **Covers:** FR-27, G6
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **Then:** "Copy update" works but no box or Post button shows; a forced post is refused.
- **Status:** Not run
- **Notes:** 

### TC-08-05: Meera sets next update due in the past
- **Spec scenario:** T5
- **Type:** Edge case
- **Covers:** FR-28, E17
- **People involved:** Responder (Meera)
- **Given:** Meera sets next update due in the past.
- **Then:** "Update overdue" shows on the incident header and Dashboard card.
- **Status:** Not run
- **Notes:** 

### TC-08-06: An update is posted
- **Spec scenario:** T6
- **Type:** Edge case
- **Covers:** E17
- **People involved:** Any signed-in person
- **Given:** The incident is overdue.
- **When:** An update is posted.
- **Then:** The marker disappears.
- **Status:** Not run
- **Notes:** 

### TC-08-07: Arjun changes status
- **Spec scenario:** T7
- **Type:** Functional
- **Covers:** FR-29, A9
- **People involved:** Commander (Arjun)
- **Given:** Arjun changes status.
- **Then:** A prompt offers a short update; when he presses "Skip", then the change stands and nothing is forced.
- **Status:** Not run
- **Notes:** 

### TC-08-08: Meera presses "Post update"
- **Spec scenario:** T8
- **Type:** Edge case
- **Covers:** E21
- **People involved:** Responder (Meera)
- **Given:** The connection drops.
- **When:** Meera presses "Post update"
- **Then:** "Not sent. Your text is still here." shows and the text remains.
- **Status:** Not run
- **Notes:** 

### TC-08-09: A double-click on "Post update"
- **Spec scenario:** T9
- **Type:** Edge case
- **Covers:** E4
- **People involved:** Any signed-in person
- **Given:** A double-click on "Post update"
- **Then:** Exactly one update exists.
- **Status:** Not run
- **Notes:** 

### TC-08-10: Meera withdraws it
- **Spec scenario:** T10
- **Type:** Edge case
- **Covers:** E15, FR-50
- **People involved:** Responder (Meera)
- **Given:** A wrong update.
- **When:** Meera withdraws it.
- **Then:** It stays visible, struck through with who and when, and its original text can be read.
- **Status:** Not run
- **Notes:** 

### TC-08-11: An edited update
- **Spec scenario:** T11
- **Type:** Functional
- **Covers:** FR-51
- **People involved:** Any signed-in person
- **Given:** An edited update.
- **Then:** "edited by [name] at [time]" shows and the original snapshot of status and severity is unchanged.
- **Status:** Not run
- **Notes:** 

### TC-08-12: The update box
- **Spec scenario:** T12
- **Type:** Edge case
- **Covers:** E40
- **People involved:** Any signed-in person
- **Given:** The update box.
- **Then:** The reminder about passwords is visible.
- **Status:** Not run
- **Notes:** 

### TC-08-13: A Resolved incident
- **Spec scenario:** T13
- **Type:** Functional
- **Covers:** A7
- **People involved:** Any signed-in person
- **Given:** A Resolved incident.
- **Then:** Posting and editing are locked and copying still works.
- **Status:** Not run
- **Notes:** 

### TC-08-14: A phone-size window
- **Spec scenario:** T14
- **Type:** Edge case
- **Covers:** E39
- **People involved:** Any signed-in person
- **Given:** A phone-size window.
- **Then:** Posting and copying work in one column without sideways scrolling.
- **Status:** Not run
- **Notes:** 

### TC-08-15: A viewer in another time zone
- **Spec scenario:** T15
- **Type:** Edge case
- **Covers:** FR-27, E19
- **People involved:** Any signed-in person
- **Given:** A viewer in another time zone.
- **Then:** Copied time is in their local time with the zone shown.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| E16 | Update posted with nobody reading the app | Must | TC-08-03 |
| E17 | Next update due passes | Should | TC-08-05, TC-08-06 |
| E21 | Poor or lost connection while posting | Should | TC-08-08 |
| E40 | Sensitive information typed | Could | TC-08-12 |

