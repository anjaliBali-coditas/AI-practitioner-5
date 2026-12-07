# Task list: Module 06, Incident Page & People

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 67 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M06-01** Confirm Module 01 is done: five people with roles, sample role holders, and both sample incidents (Checkout live SEV1, resolved SEV3). _Refs: Module 01._ _Done when: you can name each person, their account role and which incident each sample holds._
- [ ] **M06-02** Confirm Module 02 is done: the app knows who is signed in and can answer "may this person do this?". _Refs: Module 02._ _Done when: signing in as Arjun, Meera and Neha gives three different answers._
- [ ] **M06-03** Confirm Module 03 is done: timeline entries in standard wording, the "edited by" display, and first names with full name on hover. _Refs: Module 03, SPEC Open point 3._ _Done when: a test timeline entry shows a first name with the full name on hover._
- [ ] **M06-04** Confirm Module 05 is done: new incidents land on this page, including the "Commander needed" state. _Refs: Module 05, E3._ _Done when: a Responder-declared incident opens here with no Commander._
- [ ] **M06-05** Confirm Module 13 is available or stubbed for live refresh, "Not saved" handling and double-click protection. _Refs: Module 13._ _Done when: the team knows which of these three behaviours exist and which are stand-ins._
- [ ] **M06-06** Confirm D3 (take command when someone holds it). Default: yes, Commander only, with a confirmation, logged. _Refs: D3, E12._ _Done when: the default is accepted or a different answer is written down._
- [ ] **M06-07** Confirm D1 (Resolved) as it touches this module. Default: roles, title and take command stay locked while resolved. _Refs: D1, A7, E26._ _Done when: the lock rule is written down in one place._
- [ ] **M06-08** Confirm D11 (demo sign-in). Default: lowercase first name with the shared demo password "demo1234". _Refs: D11._ _Done when: you can sign in as each person for testing._
- [ ] **M06-09** Raise question: confirm SPEC open points 2 and 4 (the Commander role can be replaced but not cleared; roles and title locked after resolving). _Refs: SPEC Open points 2, 4._ _Done when: the user's answer is recorded under Open points._

## B. Build tasks

### Step 1: Page shell with the at-a-glance header

- [ ] **M06-10** Open an incident from the Dashboard card and show the back link, title, severity badge (colour and label) and the four status steps (display only). _Refs: FR-17, SPEC Flow A._ _Done when: Checkout and the resolved sample both open and show these items from sample data._
- [ ] **M06-11** Show the Commander line ("Commander: name" or "⚠ No commander"), time running (exact declared time on hover or tap) and affected systems as labelled chips. _Refs: FR-17, E3._ _Done when: all three show correctly on both sample incidents._
- [ ] **M06-12** Show the latest update (first 140 characters with "Show more", author, how long ago) and "No update posted yet." when there is none. Use the newest update that is not withdrawn. _Refs: FR-17, SPEC rule 17._ _Done when: an incident with no update shows the empty text._
- [ ] **M06-13** Show "We couldn't find that incident." with a "Back to dashboard" button for an unknown incident. _Refs: SPEC Flow A alternative._ _Done when: opening a made-up incident shows this message and the button works._

### Step 2: Section frame, section bar and reserved places

- [ ] **M06-14** Lay out empty frames in order People, What's broken, Updates, Actions, Timeline, Write-up, with a section bar that jumps to each. _Refs: SPEC Flow A, Header item 10._ _Done when: each shortcut lands on its section._
- [ ] **M06-15** Reserve the banner area, "Catch me up" (everyone), "Suggest people" (Commander and Responder) and the places for Module 10's controls. Nothing breaks if a later module is absent. _Refs: SPEC Header items 2, 9; SK02, SK03._ _Done when: the page works with every later module missing._

### Step 3: People section, read-only

- [ ] **M06-16** Show "Who's involved" with four rows (Commander, Communications lead, Scribe, Responders), each with name and small account role, "Unassigned" in neutral style, and "No responders yet". _Refs: FR-17, E33, E34._ _Done when: empty roles read "Unassigned" with no warning styling._
- [ ] **M06-17** Show "Reported by [name]" under the rows and "⚠ No commander" in the header when the role is vacant. _Refs: SPEC People, rules 7-8._ _Done when: both show on a Commander-less incident._

### Step 4: Assign, change and clear a role

- [ ] **M06-18** Build name-only pickers: Commander picker lists Commander accounts only, other pickers list Commanders and Responders, Viewers appear nowhere, current holder marked "(current)", hint "Choose a person from the list." _Refs: FR-18, A2._ _Done when: no picker has a free-text box and Neha is in none._
- [ ] **M06-19** Save a role as assigned, replaced (with "(was ...)") or cleared to "Unassigned", writing one timeline entry each; choosing the current holder changes nothing; the Commander can be replaced but not cleared. _Refs: FR-20, E13, E33, SPEC rules 10-13._ _Done when: each case gives the right wording, and the same holder writes no entry._
- [ ] **M06-20** Hide Assign and Change from non-Commanders and refuse a forced attempt with "Only an Incident Commander can change who is involved." _Refs: FR-4, FR-18, SPEC rule 5._ _Done when: a forced attempt by Meera shows the message and nothing changes._

### Step 5: Add and remove Responders

- [ ] **M06-21** Add "Add responder" and "Remove" (no confirmation) for Commanders, with timeline entries "added as Responder" and "removed as Responder". _Refs: SPEC Flow C._ _Done when: Meera is added then removed and both are on the timeline._
- [ ] **M06-22** Allow one person to hold several roles at once (for example Scribe and Responder). _Refs: E34._ _Done when: Karan can be Scribe and Responder together._

### Step 6: Take command

- [ ] **M06-23** When there is no Commander, show the "⚠ Commander needed" banner and a "Take command" button to every Commander; taking command applies at once, the banner clears for everyone and the timeline reads "Arjun took command". _Refs: FR-19, E3._ _Done when: the banner disappears on another person's screen too._
- [ ] **M06-24** When someone holds command, ask "Priya is the current Commander. Take command from Priya?" with "Yes, take command" and "Cancel"; log "Arjun took command from Priya" (D3 default). _Refs: E12, D3._ _Done when: confirming logs the right wording and Cancel changes nothing._
- [ ] **M06-25** Hide "Take command" from Responders and Viewers and refuse a forced attempt with "Only an Incident Commander can take command." _Refs: FR-4, A2._ _Done when: a forced attempt by Meera is refused._

### Step 7: Edit the title

- [ ] **M06-26** Add "Edit title" and "Save title" for Commander and Responder, with a character counter; a blank title shows "Please give the incident a title." and is not saved. _Refs: A12, SPEC rule 14._ _Done when: Meera can edit, blank is refused, Neha sees no button._
- [ ] **M06-27** Show "edited by [name] at [time]" in the header and record old and new wording on the timeline. _Refs: A12._ _Done when: the timeline shows both wordings._

### Step 8: Resolved lock and co-commanding notice

- [ ] **M06-28** While Resolved, lock roles, title and Take command for everyone and show "This incident is resolved. Reopen it to change people." Keep the rule in one place. _Refs: A7, E26, D1._ _Done when: the resolved sample shows no editing controls._
- [ ] **M06-29** Show "also commanding: [other incident title]" when the Commander holds the role on another active incident (Could; build last). _Refs: E35, SPEC rule 19._ _Done when: two active incidents with the same Commander each show the notice._

### Step 9: Live refresh and safe saving

- [ ] **M06-30** Refresh the header and People live when others change them, and refresh an open picker to the current holder. _Refs: SPEC rule 18; E9; Module 13._ _Done when: a second window updates without reload and the open picker marks the new holder._
- [ ] **M06-31** Make a double-click on Save give one change and one entry; a failed save shows "Not saved. Please try again." and keeps the picker open. _Refs: E4, E21._ _Done when: one entry per double-click and the picker survives a failed save._
- [ ] **M06-32** Make simultaneous changes follow last save wins, with both changes logged in true order. _Refs: E8._ _Done when: two Commanders saving together leave both entries._

### Step 10: Phone layout and long titles

- [ ] **M06-33** Build the single-column phone order: title, severity, Commander, status, time running, systems, latest update, buttons, then sections. _Refs: E39, SPEC Phone-size screen._ _Done when: the first screen shows title, severity, Commander and status._
- [ ] **M06-34** Make section shortcuts wrap, tap targets thumb-friendly, and Timeline and Actions one tap away with no sideways scrolling. _Refs: E39._ _Done when: every shortcut works on a phone-size window._
- [ ] **M06-35** Make very long titles wrap without breaking the layout. _Refs: M06-4._ _Done when: a title at the limit shows cleanly on laptop and phone._

## C. Test tasks

**After Step 1**
- [ ] **M06-36** Run T12 (and M06-6): on a laptop-size window check title, severity, status, systems, Commander, time running and latest update; open an incident with no update. _Refs: T12, M06-6._ _Done when: everything shows without scrolling and "No update posted yet." appears._

**After Step 2**
- [ ] **M06-37** Run T11: sign in as Neha. _Refs: T11, FR-4, E32._ _Done when: she sees every section and only "Catch me up" (or its reserved place) as a control._

**After Step 3**
- [ ] **M06-38** Run T1: open People on Checkout as anyone. _Refs: T1, FR-17, E33, E34._ _Done when: four roles show holders and empty ones read "Unassigned" without warning styling._

**After Step 4**
- [ ] **M06-39** Run T2: as Arjun assign Karan as Scribe and Meera as Communications lead. _Refs: T2, FR-18, FR-20._ _Done when: both show and both timeline entries exist._
- [ ] **M06-40** Run T3: open the Commander picker. _Refs: T3, A2._ _Done when: only Priya and Arjun are listed._
- [ ] **M06-41** Run T4: open the Scribe picker. _Refs: T4, A2._ _Done when: Priya, Arjun, Meera and Karan are listed with no free-text box._
- [ ] **M06-42** Run T5: as Meera look for Assign, Change and Take command, then try one directly. _Refs: T5, FR-4, FR-18._ _Done when: no controls show and the forced attempt is refused with a friendly message._
- [ ] **M06-43** Run T8: with Meera as Scribe, Arjun reassigns Scribe to Karan. _Refs: T8, E13._ _Done when: the timeline shows "(was Meera)" and Meera's earlier entries remain._

**After Step 5**
- [ ] **M06-44** Run T9: with Karan as Scribe, add Karan as Responder. _Refs: T9, E34._ _Done when: both roles are accepted._

**After Step 6**
- [ ] **M06-45** Run T6: on a Responder-declared incident press "Take command" as Arjun. _Refs: T6, FR-19, E3._ _Done when: he is Commander, the banner is gone and the timeline reads "Arjun took command"._
- [ ] **M06-46** Run T7: with Priya as Commander, Arjun takes command and confirms. _Refs: T7, E12._ _Done when: the timeline reads "Arjun took command from Priya"._

**After Step 7**
- [ ] **M06-47** Run T10: Meera edits the title, then tries a blank one. _Refs: T10, A12._ _Done when: the header shows the new title with "edited by Meera at [time]", the timeline holds old and new wording, and blank is rejected._

**After Step 8**
- [ ] **M06-48** Run T14: open the resolved incident as each role. _Refs: T14, A7, E26._ _Done when: roles, title and Take command are locked for everyone._
- [ ] **M06-49** Run T16: make Priya Commander of two active incidents. _Refs: T16, E35._ _Done when: each shows "also commanding: [other title]"._

**After Step 9**
- [ ] **M06-50** Run T15 (and M06-1, M06-2, M06-5): Priya and Arjun set Scribe at once; also keep a picker open while another person changes the role; double-click Save. _Refs: T15, E8, E9, E4._ _Done when: last save wins with both logged, the picker shows the current holder, and a double-click gives one entry._

**After Step 10**
- [ ] **M06-51** Run T13 (and M06-4): use a phone-size window and a very long title. _Refs: T13, E39, M06-4._ _Done when: the page is one column, Timeline and Actions are reachable and nothing scrolls sideways._

## D. Wrap-up tasks

- [ ] **M06-52** Tick: Header shows all at-a-glance items without scrolling on a laptop. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-53** Tick: Commander assigns Karan as Scribe and Meera as Comms lead; timeline records both. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-54** Tick: Responder cannot assign roles. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-55** Tick: A Commander takes command of a Commander-less incident; timeline records it. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-56** Tick: Unassigned roles display "Unassigned". _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-57** Tick: Title edit by Commander or Responder is logged (A12). _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-58** Tick: Same person can hold several roles; a Commander can take command at a shift change. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-59** Tick: Phone-size layout is a single column with key facts first. _Refs: SPEC section 13._ _Done when: the box is ticked in SPEC.md._
- [ ] **M06-60** Hand-off check: the incident page has named places for Modules 07, 08, 09 and 12 and for Module 10's status and severity controls and step indicator. _Refs: PLAN section 4._ _Done when: each later module can place its section without changing this page._
- [ ] **M06-61** Hand-off check: a banner area others can fill ("Update overdue", Resolved banner, "Reopened N times"). _Refs: PLAN section 4._ _Done when: a stand-in banner shows in the area._
- [ ] **M06-62** Hand-off check: who holds each role (Commander, Comms lead, Scribe, Responders) and the title are readable by Dashboard cards, write-up and skills. _Refs: PLAN section 4._ _Done when: another module can read each value._
- [ ] **M06-63** Hand-off check: places for "Catch me up" and "Suggest people" are reserved. _Refs: PLAN section 4, SK02, SK03._ _Done when: both places exist and nothing breaks without Module 16._
- [ ] **M06-64** Hand-off check: the "Take command" entry point can be reused by Module 05's "Take command now" and writes the same timeline entry. _Refs: PLAN section 4._ _Done when: both routes give "Arjun took command"._
- [ ] **M06-65** Hand-off check: header slots read latest update, affected systems, severity and status from other modules. _Refs: PLAN section 4._ _Done when: each slot shows real data once its module exists._
- [ ] **M06-66** Record any new questions under "Open points" in SPEC.md. _Refs: CLAUDE.md._ _Done when: every new question is written down or "none" is confirmed._
- [ ] **M06-67** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: CLAUDE.md._ _Done when: all three show Done and the PLAN progress tracker is ticked._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 9 |
| B. Build tasks | 26 |
| C. Test tasks | 16 |
| D. Wrap-up tasks | 16 |
| **Total** | **67** |

**Blocked / waiting:** none at the start. Module 13 may be a stand-in; header slots for Modules 07, 08, 10 and 11 use sample data until those modules exist.

**Notes:** The PLAN has no "needs technology decision" step. The task count is above the usual range because every test, done-when item and hand-off has its own task. Cut line if short of effort: M06-29 and M06-35 first.
