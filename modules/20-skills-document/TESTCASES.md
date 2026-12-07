# Test cases: Module 20, Skills: Document What Happened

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
| TC-20-01 | Meera selects Draft write-up | Skill | SK17 | Not run |
| TC-20-02 | No one selects Use this | Skill | SK17, G1 | Not run |
| TC-20-03 | The draft is made | Skill | SK17, G2 | Not run |
| TC-20-04 | Drafted | Edge case | SK17, SE4 | Not run |
| TC-20-05 | She opens the write-up | Permission | SK17, G6 | Not run |
| TC-20-06 | Draft write-up is used | Skill | SK17, SD2 | Not run |
| TC-20-07 | The write-up is saved as Draft | Skill | SK17, G5 | Not run |
| TC-20-08 | Drafted | Edge case | SK17, SE1 | Not run |
| TC-20-09 | Neha selects Tell the story | Skill | SK16 | Not built |
| TC-20-10 | The narrative is made | Skill | SK16, SD5 | Not built |
| TC-20-11 | She selects Leadership summary | Permission | SK18 | Not built |
| TC-20-12 | The summary is made | Skill | SK18, G2 | Not built |
| TC-20-13 | Any button is used | Edge case | SE3, G7 | Not run |
| TC-20-14 | Priya changes severity | Permission | SE6 | Not run |
| TC-20-15 | A Responder opens the write-up | Edge case | SE16 | Not run |
| TC-20-16 | Karan saves | Edge case | SE7 | Not run |

## Test cases

### TC-20-01: Meera selects Draft write-up
- **Spec scenario:** T1
- **Type:** Skill
- **Covers:** SK17
- **People involved:** Responder (Meera)
- **Given:** The resolved Search results slow for some users with no recorded cause.
- **When:** Meera selects Draft write-up.
- **Then:** Summary, Customer impact, What went well, What could be better and Suggested follow-ups are pre-filled, Root cause says "Not stated: please complete", and judgement fields say "Needs your confirmation".
- **Status:** Not run
- **Notes:** 

### TC-20-02: No one selects Use this
- **Spec scenario:** T2
- **Type:** Skill
- **Covers:** SK17, G1
- **People involved:** Any signed-in person
- **Given:** The panel is open.
- **When:** No one selects Use this.
- **Then:** The form and the write-up are unchanged.
- **Status:** Not run
- **Notes:** 

### TC-20-03: The draft is made
- **Spec scenario:** T3
- **Type:** Skill
- **Covers:** SK17, G2
- **People involved:** Any signed-in person
- **Given:** No note or update states a cause.
- **When:** The draft is made.
- **Then:** No cause appears anywhere in it.
- **Status:** Not run
- **Notes:** 

### TC-20-04: Drafted
- **Spec scenario:** T4
- **Type:** Edge case
- **Covers:** SK17, SE4
- **People involved:** Any signed-in person
- **Given:** Two notes name different causes.
- **When:** Drafted.
- **Then:** Root cause lists both as possibilities and picks neither.
- **Status:** Not run
- **Notes:** 

### TC-20-05: She opens the write-up
- **Spec scenario:** T5
- **Type:** Permission
- **Covers:** SK17, G6
- **People involved:** Viewer (Neha)
- **Given:** Neha (Viewer)
- **When:** She opens the write-up.
- **Then:** Draft write-up is not shown and a direct attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-20-06: Draft write-up is used
- **Spec scenario:** T6
- **Type:** Skill
- **Covers:** SK17, SD2
- **People involved:** Any signed-in person
- **Given:** A Final write-up exists.
- **When:** Draft write-up is used.
- **Then:** A warning shows and nothing is replaced without a yes.
- **Status:** Not run
- **Notes:** 

### TC-20-07: The write-up is saved as Draft
- **Spec scenario:** T7
- **Type:** Skill
- **Covers:** SK17, G5
- **People involved:** Responder (Meera)
- **Given:** Meera uses the draft and saves.
- **When:** The write-up is saved as Draft.
- **Then:** The timeline names Meera and Draft write-up.
- **Status:** Not run
- **Notes:** 

### TC-20-08: Drafted
- **Spec scenario:** T8
- **Type:** Edge case
- **Covers:** SK17, SE1
- **People involved:** Any signed-in person
- **Given:** An incident declared minutes ago.
- **When:** Drafted.
- **Then:** The result is short, honest and shows "Not known yet" in most fields.
- **Status:** Not run
- **Notes:** 

### TC-20-09: Neha selects Tell the story
- **Spec scenario:** T9
- **Type:** Skill
- **Covers:** SK16
- **People involved:** Viewer (Neha)
- **Given:** Checkout payments failing.
- **When:** Neha selects Tell the story.
- **Then:** A short story in time order appears with the zone shown; nothing is saved or added to the timeline.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-20-10: The narrative is made
- **Spec scenario:** T10
- **Type:** Skill
- **Covers:** SK16, SD5
- **People involved:** Any signed-in person
- **Given:** A withdrawn note.
- **When:** The narrative is made.
- **Then:** The note's text is not used and "1 entry was withdrawn" is noted.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-20-11: She selects Leadership summary
- **Spec scenario:** T11
- **Type:** Permission
- **Covers:** SK18
- **People involved:** Viewer (Neha)
- **Given:** Neha opens Checkout payments failing.
- **When:** She selects Leadership summary.
- **Then:** One paragraph appears with impact, duration, recorded cause and follow-ups, and "Not known yet" for orders affected.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-20-12: The summary is made
- **Spec scenario:** T12
- **Type:** Skill
- **Covers:** SK18, G2
- **People involved:** Any signed-in person
- **Given:** No cause recorded.
- **When:** The summary is made.
- **Then:** It says "The cause has not been recorded."
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-20-13: Any button is used
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** SE3, G7
- **People involved:** Any signed-in person
- **Given:** Skills are unavailable.
- **When:** Any button is used.
- **Then:** The friendly message shows and the write-up can be filled and saved by hand.
- **Status:** Not run
- **Notes:** 

### TC-20-14: Priya changes severity
- **Spec scenario:** T14
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Commander (Priya)
- **Given:** A panel is open on an active incident.
- **When:** Priya changes severity.
- **Then:** "Incident has changed since this was drafted: refresh?" appears.
- **Status:** Not run
- **Notes:** 

### TC-20-15: A Responder opens the write-up
- **Spec scenario:** T15
- **Type:** Edge case
- **Covers:** SE16
- **People involved:** Responder
- **Given:** The incident is Resolved.
- **When:** A Responder opens the write-up.
- **Then:** Draft write-up, Tell the story and Leadership summary all work.
- **Status:** Not run
- **Notes:** 

### TC-20-16: Karan saves
- **Spec scenario:** T16
- **Type:** Edge case
- **Covers:** SE7
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Meera and Karan both draft.
- **When:** Karan saves.
- **Then:** Meera's draft is still discardable and only Karan's save is logged.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Not enough information | Must | TC-20-08 |
| SE2 | Output wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill unavailable or slow | Must | TC-20-13 |
| SE4 | Conflicting theories about cause | Must | TC-20-04 |
| SE5 | Sensitive information in notes or draft | Should | **Not named by any test case** |
| SE6 | Incident changes while panel open | Should | TC-20-14 |
| SE7 | Two people draft at once | Should | TC-20-16 |
| SE8 | Skill used repeatedly | Should | **Not named by any test case** |
| SE10 | Viewer tries Draft write-up | Must | **Not named by any test case** |
| SE16 | Incident already Resolved | Should | TC-20-15 |

