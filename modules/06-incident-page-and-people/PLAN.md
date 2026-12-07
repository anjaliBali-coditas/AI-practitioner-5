# Plan: Module 06, Incident Page & People

| | |
|---|---|
| **Phase** | 3-4 |
| **Effort** | L |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Every incident has one page that shows, without scrolling, what is wrong, how bad it is and who is in charge, with a "Who's involved" section where Commanders assign roles, add responders, take command and anyone with permission edits the title. The page also has ready places for the sections owned by Modules 07 to 12, so the whole response can be followed in one place.

## 2. Before you start
- [ ] Module 01 done: the five people with roles, and both sample incidents (Checkout live SEV1, resolved SEV3). Needed: names, account roles, sample role holders, severity and status names.
- [ ] Module 02 done: who is signed in, and the "may this person do this?" answer.
- [ ] Module 03 done: a way to add timeline entries in the standard wording, and the "edited by" display.
- [ ] Module 05 done: new incidents land on this page, including the "Commander needed" state.
- [ ] Module 13 available (or stubbed) for live refresh, "Not saved" handling and double-click protection. Steps 9 and 10 depend on it.
- Open decisions:
  - D3 (take command when someone holds it): default is yes, Commander only, with a confirmation, logged. Changes Step 6.
  - D1 (Resolved): default keeps roles and title locked after resolving, so this module's lock stays as the SPEC says. Only the wording of A7/E26 is touched elsewhere.
  - D11 (demo sign-in): default lowercase first name with the shared demo password. Only affects how you sign in to test.
- Needed wording: all text in SPEC section 7, and the timeline wording in SPEC section 10.

## 3. Build steps

**Step 1: Page shell with the at-a-glance header** (M)
Do: open an incident from the Dashboard card; show back link, title, severity badge (colour and label), status steps (display only), Commander line, time running, affected systems as chips, latest update with "Show more", and "No update posted yet." when none. Add the "We couldn't find that incident." state. Read everything from the sample data for now.
Uses: SPEC 5 Flow A, 6 Header, 8 rules 16-17; FR-17; E3 display.
Check: T12 on a laptop-size window; M06-6; open the Checkout and the resolved incident.

**Step 2: Section frame, section bar and reserved places** (S)
Do: lay out empty frames in order People, What's broken, Updates, Actions, Timeline, Write-up with the jump bar. Reserve the banner area, "Catch me up" (everyone) and "Suggest people" (Commander and Responder) places, and the places for Module 10 controls. Nothing breaks if a later module is absent.
Uses: SPEC 5 Flow A, 6 Header items 2, 9, 10.
Check: T11 (Viewer sees everything, only "Catch me up" shows); jump bar reaches each section.

**Step 3: People section, read-only** (S)
Do: four rows (Commander, Communications lead, Scribe, Responders) with name and account role, "Unassigned" in a neutral style, "No responders yet", and "Reported by". Header Commander line shows "No commander" when vacant.
Uses: SPEC 6 People, 8 rules 7-8; E33, E34.
Check: T1.

**Step 4: Assign, change and clear a role** (M)
Do: name-only pickers (no typing); Commander picker lists Commander accounts only; other pickers list Commanders and Responders; Viewers appear nowhere; "(current)" marked. Save writes one timeline entry (assigned, replaced with "(was ...)", cleared). Choosing the current holder changes nothing. The Commander role can be replaced but not cleared. Hide controls for non-Commanders and also refuse the attempt with the friendly message.
Uses: SPEC 5 Flows B, D; 8 rules 1-6, 10-13; FR-18, FR-20; E13, E33.
Check: T2, T3, T4, T5, T8.

**Step 5: Add and remove Responders** (S)
Do: "Add responder" picker and "Remove" with no confirmation; same permission and timeline rules; one person may hold several roles.
Uses: SPEC 5 Flow C; E34.
Check: T9.

**Step 6: Take command** (M)
Do: banner "Commander needed" with a "Take command" button for every Commander when vacant; applies at once. When someone holds it, ask for confirmation naming the holder (D3 default). Banner clears for everyone. Refuse Responders and Viewers.
Uses: SPEC 5 Flow E, 8 rules 8-9; FR-19; E3, E12.
Check: T6, T7, T5 (forced attempt refused).

**Step 7: Edit the title** (S)
Do: "Edit title" for Commander and Responder, counter, blank blocked, header shows "edited by [name] at [time]", timeline records old and new wording.
Uses: SPEC 5 Flow F, 8 rule 14; A12.
Check: T10.

**Step 8: Resolved lock and co-commanding notice** (S)
Do: while Resolved, hide or lock roles, title and Take command and show the locked line. Add "also commanding: [title]" (Could, build last).
Uses: SPEC 5 Flow G, 8 rules 15, 19; A7, E26, E35.
Check: T14, T16.

**Step 9: Live refresh and safe saving** (M)
Do: header and People refresh when others change them; an open picker refreshes to show the current holder; double-click on Save gives one change and one entry; failed save shows "Not saved. Please try again." and keeps the picker open; simultaneous changes: last save wins, both logged.
Uses: SPEC 5 Flow B step 7, 8 rule 18; E8, E9.
Check: T15, M06-1, M06-2, M06-5.

**Step 10: Phone layout and long titles** (M)
Do: single column in the SPEC order (title, severity, Commander, status, time running, systems, latest update, buttons, sections); section shortcuts wrap; comfortable tap targets; very long titles wrap.
Uses: SPEC 6 Phone-size screen; E39.
Check: T13, M06-4, T12 again.

## 4. What this module must expose to others
- The incident page with named places for Modules 07, 08, 09, 12 sections and Module 10's status and severity controls and step indicator.
- A banner area others can fill ("Update overdue", Resolved banner, "Reopened N times").
- Who holds each role (Commander, Comms lead, Scribe, Responders) and the title, for Dashboard cards, write-up and skills.
- Reserved places for "Catch me up" and "Suggest people".
- "Take command" entry point reused by Module 05's "Take command now", writing the same timeline entry.
- Header slots that read latest update, affected systems, severity and status from other modules.

## 5. Test plan

| After step | Run | Pass means |
|---|---|---|
| 1 | T12, M06-6 | Every at-a-glance fact visible without scrolling; empty update text correct |
| 2 | T11 | Viewer sees all sections, no edit controls |
| 3 | T1 | Roles and "Unassigned" correct, no warning styling |
| 4 | T2, T3, T4, T5, T8 | Assignments logged; pickers hold the right people; Responder refused |
| 5 | T9 | Same person can hold several roles |
| 6 | T6, T7 | Banner clears; both timeline wordings correct |
| 7 | T10 | Title edit logged; blank refused |
| 8 | T14, T16 | Locked on Resolved; co-commanding notice shows |
| 9 | T15, M06-1, M06-2, M06-5 | Last save wins, both logged; one entry per click |
| 10 | T13, M06-4 | One column, no sideways scrolling |
| End | All T1-T16 | Every SPEC "Done when" box can be ticked |

## 6. Risks and watch-outs
- Header packs many facts from other modules that may not exist yet. Use stand-ins from sample data and keep the slots stable.
- Who may take command and assign is by account role, not the incident's Commander (A1, A2). Test with a second Commander who is not the incident's Commander.
- Pickers can go stale when someone else changes a role. Build refresh in Step 9, not as an afterthought.
- Role locking on Resolved is a stated assumption (SPEC open point 4). Keep it in one place so D1 changes are easy.
- The Commander cannot be cleared, so a Commander-less incident only arises from a Responder declaring it. Test that route.
- "Edited title" and role wording use first names with full name on hover; check Module 03 supports this.

## 7. Cut line
Drop first: 1) "also commanding" notice (Could, E35); 2) long-title polish (M06-4, Should); 3) the "Show more" fold on the latest update (shorten to plain text). Never drop: the at-a-glance header, role assignment and its refusal for non-Commanders, Take command, "Unassigned" display, title logging, the phone single-column layout.

## 8. Progress tracker
- [ ] Step 1: Page shell and header
- [ ] Step 2: Section frame and reserved places
- [ ] Step 3: People section, read-only
- [ ] Step 4: Assign, change, clear roles
- [ ] Step 5: Add and remove Responders
- [ ] Step 6: Take command
- [ ] Step 7: Edit the title
- [ ] Step 8: Resolved lock and co-commanding notice
- [ ] Step 9: Live refresh and safe saving
- [ ] Step 10: Phone layout and long titles
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
