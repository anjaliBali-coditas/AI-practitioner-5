# Test cases: Module 18, Skills: Communicate Updates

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
| TC-18-01 | Meera selects Draft update, Leadership | Skill | SK09 | Not run |
| TC-18-02 | She edits one line and selects Post update | Skill | SK09, G5 | Not run |
| TC-18-03 | The draft appears | Edge case | SK09, SE9 | Not run |
| TC-18-04 | Any style is drafted | Skill | SK09, G2 | Not run |
| TC-18-05 | Draft update is used | Edge case | SK09, SE12 | Not run |
| TC-18-06 | Nobody selects Use this and Post | Skill | SK09, G1 | Not run |
| TC-18-07 | Meera posts hers | Edge case | SK09, SE7 | Not run |
| TC-18-08 | Check update is selected | Skill | SK10 | Not built |
| TC-18-09 | Checked | Edge case | SK10, SE17 | Not built |
| TC-18-10 | Meera opens Updates | Edge case | SK11, SE16 | Not built |
| TC-18-11 | A Commander opens the card | Permission | SK12 | Not built |
| TC-18-12 | She opens the Updates section | Permission | G6, SE10 | Not run |
| TC-18-13 | Meera selects Draft update | Edge case | SE3, G7 | Not run |
| TC-18-14 | Priya changes status | Permission | SE6 | Not run |
| TC-18-15 | The prompt appears | Functional | FR-29, A9 | Not run |

## Test cases

### TC-18-01: Meera selects Draft update, Leadership
- **Spec scenario:** T1
- **Type:** Skill
- **Covers:** SK09
- **People involved:** Responder (Meera)
- **Given:** Checkout payments failing.
- **When:** Meera selects Draft update, Leadership.
- **Then:** A 3 to 4 sentence draft in the five-part order appears, ends with "Next update by 15:00", and is tagged "Drafted by assistant".
- **Status:** Not run
- **Notes:** 

### TC-18-02: She edits one line and selects Post update
- **Spec scenario:** T2
- **Type:** Skill
- **Covers:** SK09, G5
- **People involved:** Responder (Meera)
- **Given:** T1.
- **When:** She edits one line and selects Post update.
- **Then:** The update shows Meera as author with "assistant-drafted", and the timeline reads "Meera posted an update drafted with Draft update (Leadership)".
- **Status:** Not run
- **Notes:** 

### TC-18-03: The draft appears
- **Spec scenario:** T3
- **Type:** Edge case
- **Covers:** SK09, SE9
- **People involved:** Any signed-in person
- **Given:** Customer-facing is picked.
- **When:** The draft appears.
- **Then:** It has no "Payments Team", "Platform Team", "deploy", cause detail, names or blame, and is marked copy-only.
- **Status:** Not run
- **Notes:** 

### TC-18-04: Any style is drafted
- **Spec scenario:** T4
- **Type:** Skill
- **Covers:** SK09, G2
- **People involved:** Any signed-in person
- **Given:** No fix time is recorded.
- **When:** Any style is drafted.
- **Then:** No fix time appears.
- **Status:** Not run
- **Notes:** 

### TC-18-05: Draft update is used
- **Spec scenario:** T5
- **Type:** Edge case
- **Covers:** SK09, SE12
- **People involved:** Any signed-in person
- **Given:** No change since the 14:32 update.
- **When:** Draft update is used.
- **Then:** "No change since last update" and a short message appear.
- **Status:** Not run
- **Notes:** 

### TC-18-06: Nobody selects Use this and Post
- **Spec scenario:** T6
- **Type:** Skill
- **Covers:** SK09, G1
- **People involved:** Any signed-in person
- **Given:** A draft is open.
- **When:** Nobody selects Use this and Post.
- **Then:** Nothing appears in the updates list.
- **Status:** Not run
- **Notes:** 

### TC-18-07: Meera posts hers
- **Spec scenario:** T7
- **Type:** Edge case
- **Covers:** SK09, SE7
- **People involved:** Responder (Meera), Responder (Karan)
- **Given:** Meera and Karan draft at the same time.
- **When:** Meera posts hers.
- **Then:** Karan's panel still works and can be discarded; only Meera's is logged.
- **Status:** Not run
- **Notes:** 

### TC-18-08: Check update is selected
- **Spec scenario:** T8
- **Type:** Skill
- **Covers:** SK10
- **People involved:** Any signed-in person
- **Given:** An update with no next-update time.
- **When:** Check update is selected.
- **Then:** A "No next-update time" flag appears and Post anyway works.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-18-09: Checked
- **Spec scenario:** T9
- **Type:** Edge case
- **Covers:** SK10, SE17
- **People involved:** Any signed-in person
- **Given:** The text "Should be fixed by 3 pm" with no recorded time.
- **When:** Checked.
- **Then:** It is flagged as an unverified promise.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-18-10: Meera opens Updates
- **Spec scenario:** T10
- **Type:** Edge case
- **Covers:** SK11, SE16
- **People involved:** Responder (Meera)
- **Given:** Search results slow for some users is Resolved.
- **When:** Meera opens Updates.
- **Then:** Only Resolution announcement is offered; Draft update is not; "What fixed it" says "Not stated: please complete".
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-18-11: A Commander opens the card
- **Spec scenario:** T11
- **Type:** Permission
- **Covers:** SK12
- **People involved:** Viewer (Neha), Commander
- **Given:** The next update was due 15:00 and it is 15:12.
- **When:** A Commander opens the card.
- **Then:** The reminder shows minutes since the last update; Neha (Viewer) sees no reminder.
- **Status:** Not built (skill not delivered, requirements Section 12.8)
- **Notes:** 

### TC-18-12: She opens the Updates section
- **Spec scenario:** T12
- **Type:** Permission
- **Covers:** G6, SE10
- **People involved:** Viewer (Neha)
- **Given:** Neha is signed in.
- **When:** She opens the Updates section.
- **Then:** She sees no Draft update, Check update or Resolution announcement and a direct attempt is refused.
- **Status:** Not run
- **Notes:** 

### TC-18-13: Meera selects Draft update
- **Spec scenario:** T13
- **Type:** Edge case
- **Covers:** SE3, G7
- **People involved:** Responder (Meera)
- **Given:** Skills are unavailable.
- **When:** Meera selects Draft update.
- **Then:** The friendly message shows and she can still type, post and copy an update.
- **Status:** Not run
- **Notes:** 

### TC-18-14: Priya changes status
- **Spec scenario:** T14
- **Type:** Permission
- **Covers:** SE6
- **People involved:** Commander (Priya)
- **Given:** A draft panel is open.
- **When:** Priya changes status.
- **Then:** "Incident has changed since this was drafted: refresh?" appears.
- **Status:** Not run
- **Notes:** 

### TC-18-15: The prompt appears
- **Spec scenario:** T15
- **Type:** Functional
- **Covers:** FR-29, A9
- **People involved:** Commander (Priya)
- **Given:** Priya changes status.
- **When:** The prompt appears.
- **Then:** Draft update is offered and skipping works.
- **Status:** Not run
- **Notes:** 

## Edge-case coverage
Every edge case in SPEC section 9, and which test cases name it in their "Covers" line. "Not named by any test case" means either a gap to fill or a case covered under another id: review it and add a test case, or note where it is checked. Edge cases marked "(new, please confirm)" in the spec are still unconfirmed.

| Edge case | Situation | Priority | Test cases |
|---|---|---|---|
| SE1 | Almost empty incident | Must | **Not named by any test case** |
| SE2 | Draft wrong or misleading | Must | **Not named by any test case** |
| SE3 | Skill slow or unavailable | Must | TC-18-13 |
| SE5 | Sensitive information in notes or draft | Should | **Not named by any test case** |
| SE6 | Incident changes while panel open | Should | TC-18-14 |
| SE7 | Two people draft at once | Should | TC-18-07 |
| SE8 | Draft requested repeatedly | Should | **Not named by any test case** |
| SE9 | Customer-facing draft | Must | TC-18-03 |
| SE10 | Viewer tries a skill here | Must | TC-18-12 |
| SE12 | Nothing changed since last update | Should | TC-18-05 |
| SE16 | Incident already Resolved | Should | TC-18-10 |
| SE17 | Unrecorded promise ("fixed by 3 pm") | Could | TC-18-09 |

