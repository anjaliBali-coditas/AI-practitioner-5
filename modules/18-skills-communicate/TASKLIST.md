# Task list: Module 18, Skills: Communicate Updates

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 74 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

All build tasks in section B start as `[!]` because they wait on M18-01. Change them to `[ ]` once M18-01 is ticked.

- [ ] **M18-01** Confirm Module 15 (Skills Framework & Safety) readiness gate has passed. _Refs: G1-G12, SE1-SE4, SE10._ _Done when: every item in Module 15's "Done when" list is ticked and its Status is Done._
- [ ] **M18-02** Confirm Module 08 (Updates & Communication) is finished: update box, Post update, Copy update, next-update time, "Update overdue" marker and "Not sent" handling. _Refs: SK09, SK10, SK12._ _Done when: an update can be posted and copied on the live sample incident._
- [ ] **M18-03** Confirm Module 10 (Status & Severity Changes) is finished, with the offer shown after a change that has a Skip option. _Refs: SK09, FR-29, A9._ _Done when: changing status shows the offer and skipping works._
- [ ] **M18-04** Confirm Module 11 (Resolve & Reopen) is finished, with the resolve step, the "Add a final update?" offer and the Resolved lock. _Refs: SK11, SE16._ _Done when: resolving the live sample shows the final-update prompt._
- [ ] **M18-05** Confirm Modules 04, 07, 09 and 03 can be read: dashboard card, notes, actions and timeline. _Refs: SK09, SK12._ _Done when: each can be read for the sample incidents._
- [ ] **M18-06** Confirm the sample data holds the facts the examples need: the 14:15 update, 14:20 note, 14:30 status change, 14:32 update, next-update time 15:00, and the resolved Search incident with no recorded fix. _Refs: SPEC Open point 6._ _Done when: each fact is present in the sample data._
- [ ] **M18-07** Confirm decision D9 (customer-facing drafts). Default: copy-only, may also be posted as an update inside the app with the panel stressing copying. _Refs: SE9, A17, SPEC Open point 1._ _Done when: the answer is noted and decides Steps 2 and 3._
- [ ] **M18-08** Confirm decision D1 (edits on a Resolved incident). Default: updates allowed, so the final announcement can be posted. _Refs: SC5, SPEC Open point 2._ _Done when: the answer is noted and decides Step 8._
- [ ] **M18-09** Confirm decision D8 (information-only skill panel). Default: Update check offers Edit (back to the box), Post anyway and Discard, with no Use this. _Refs: SK10._ _Done when: the answer is noted and recorded on the Update check card._
- [ ] **M18-10** Confirm decision D12 (numbers). Default: reminder window 10 minutes, slow message 10 seconds, unavailable 30 seconds. _Refs: SK12, SPEC Open point 5._ _Done when: the numbers are noted and used in Step 9._
- [ ] **M18-11** Confirm decision D10 (demo-only switch to turn skills off). Default: yes. _Refs: SE3, G7._ _Done when: the answer is noted and the switch is available for Step 10._
- [ ] **M18-12** Confirm decision D11 (demo sign-in). Default: lowercase first name, shared demo password "demo1234". _Refs: tests T1-T15._ _Done when: you can sign in as Meera, Karan, Priya and Neha._
- [ ] **M18-13** Raise question: are the headline colour marks for SEV2 to SEV4 (orange, yellow, blue) acceptable, given the requirements show only red? Text label is always included. _Refs: SPEC Open point 3._ _Done when: the answer is recorded under Open points in SPEC.md._
- [ ] **M18-14** Raise question: which audience should Resolution announcement use? Proposed: one plain, outward-safe style. _Refs: SPEC Open point 4, SK11._ _Done when: the answer is recorded under Open points in SPEC.md._

## B. Build tasks

### Step 1: Draft update, Team style, end to end without posting (SK09, Must)
- [!] **M18-15** Add the "Draft update" button beside the update box. _Refs: SK09, G12._ _Done when: the button shows for Commanders and Responders on the live sample._
- [!] **M18-16** Produce the Team draft from the live incident in the fixed five-part order, ending with the next-update line. _Refs: SK09, rules 9, 13, G9._ _Done when: the draft shows What's happening, Who/what is affected, What we're doing, What we don't know yet and the next-update line, in order._
- [!] **M18-17** Show the draft in the review panel with the tag and hint, and make Use this move the text into the update box only. _Refs: SK09, Flow A steps 1-4, G1, G3._ _Done when: nothing exists in the updates list until Post update is selected._

### Step 2: Audience choices (SK09, Must)
- [!] **M18-18** Show Team, Leadership and Customer-facing as the first click, which also starts the draft. _Refs: SK09, Flow A._ _Done when: one click on an audience produces a draft._
- [!] **M18-19** Make Leadership a 3 to 4 sentence, impact-focused draft. _Refs: SK09, rule 9._ _Done when: the Leadership draft stays within 3 to 4 sentences._
- [!] **M18-20** Make Customer-facing a 3 to 5 sentence draft with a plain headline, no team or system names, no cause detail, no person names, plus "Copy-only. This app does not send it." and Copy text. _Refs: SK09, rule 15, SE9, D9._ _Done when: the draft is clean and marked copy-only._
- [!] **M18-21** Make the same audience always produce the same sections in the same order. _Refs: G9._ _Done when: repeated runs give an identical structure._

### Step 3: Post, tag and timeline (SK09, Must)
- [!] **M18-22** Show the person as author with "assistant-drafted" on a posted drafted update, even after editing. _Refs: SK09, G3, SC4._ _Done when: a heavily edited post still carries the tag._
- [!] **M18-23** Make the timeline entry name the person, the skill and the audience. _Refs: SK09, section 10, G5._ _Done when: the entry reads "posted an update drafted with Draft update (Leadership)"._
- [!] **M18-24** Let two people draft at once and log only the one that is posted. _Refs: SE7, SC3._ _Done when: the other draft can still be discarded or copied and a freshly typed update has no tag._

### Step 4: Draft update, missing information (SK09, Must)
- [!] **M18-25** Handle nothing changed since the last update with "No change since last update" and the short alternative, worded to follow the status. _Refs: SE12, rule 16._ _Done when: Investigating says "still investigating" and Identified says "still working on the fix"._
- [!] **M18-26** Handle a just-declared incident and a missing next-update time (highlighted blank "Next update by [add time]."). _Refs: SE1, SC1, rule 13._ _Done when: the draft is honest and minimal with a visible blank._
- [!] **M18-27** Make unknown facts say "Not known yet", never promise a fix time and never copy the previous update word for word. _Refs: rules 2, 14, G2._ _Done when: no fix time appears unless recorded and the draft differs from the last update._

### Step 5: Offer after status or severity change (SK09, Must)
- [!] **M18-28** Add "Draft update" with the three audience choices to the offer shown after a status or severity change; skipping must always work. _Refs: SK09, rule 19, A9, FR-29._ _Done when: the offer shows after a change and Skip leaves nothing forced._
- [!] **M18-29** Show "Incident has changed since this was drafted: refresh?" if the incident changes while a draft is open. _Refs: SE6._ _Done when: the notice shows and the existing text is untouched._

### Step 6: Quality check, Draft update (Must)
- [!] **M18-30** Draft all three audiences on the live incident, the resolved incident, a brand-new incident and one with no next-update time, and compare with "Good output looks like". _Refs: SK09 Good output._ _Done when: Leadership is 3 to 4 sentences, Customer-facing has no internal names, there is always a next-update line and each draft says what is new._
- [!] **M18-31** Check each "Bad output (must never happen)" item is absent on all four incidents. _Refs: SK09 Bad output, G2, G8, SE9._ _Done when: no blame, no unrecorded fix time, no invented order count, no "Platform Team" or "deploy" in Customer-facing, no posting by itself, no parts out of order._
- [!] **M18-32** Repeat each draft several times and check the structure is the same; rerun T1, T3, T4 and T5 after any fix. _Refs: G9._ _Done when: every run matches and no Bad item appears._

### Step 7: Update check (SK10, Should)
- [!] **M18-33** Add "Check update" beside Post update, never opening by itself. _Refs: SK10._ _Done when: the button shows for Commanders and Responders only._
- [!] **M18-34** List at most six flags, each quoting the words with one suggestion: missing next-update time, missing impact, blame or speculation, jargon (Leadership and Customer-facing only), sensitive information, unverified promise. _Refs: SK10, rule 20, SE17._ _Done when: each flag type shows on a test text._
- [!] **M18-35** Show "Nothing to flag" for a clean update and "Nothing to check yet" for an empty box. _Refs: SK10._ _Done when: both messages appear in the right cases._
- [!] **M18-36** Make sure Update check never rewrites the text or blocks posting, with Edit, Post anyway and Discard always available. _Refs: SK10, rule 18, D8._ _Done when: posting works after any check result._

### Step 8: Resolution announcement and Resolved gating (SK11, Should)
- [!] **M18-37** Add "Draft resolution announcement" in the resolve step and in a Resolved incident's Updates section until one is posted. _Refs: SK11, Flow C, SE16._ _Done when: the button shows in both places and goes after posting._
- [!] **M18-38** Produce the headline plus four short parts (What was wrong, What fixed it, Where things stand, What happens next) in at most five sentences, with an unrecorded fix left as "Not stated: please complete". _Refs: SK11, G2._ _Done when: the Search sample shows the blank fix line._
- [!] **M18-39** On a Resolved incident, offer only this skill and not Draft update, and allow the final announcement to be posted (D1). _Refs: SE16, SC5, rule 17._ _Done when: Draft update is absent on the resolved sample and the announcement posts._

### Step 9: Update reminder (SK12, Could)
- [!] **M18-40** Show the one-line reminder (at most 20 words) on the incident card and under the header when the next-update time is within the D12 window or past, to Commanders and Responders only. _Refs: SK12, D12._ _Done when: Neha sees no reminder._
- [!] **M18-41** Make selecting the reminder open a Team draft, show it once per due time, add Dismiss, and show no reminder when no next-update time is set. _Refs: SK12, Flow D, SC6._ _Done when: the reminder does not return after Dismiss for the same due time._

### Step 10: Gating, fallback, sign-off
- [!] **M18-42** Hide all four skills from Viewers and refuse direct attempts. _Refs: SE10, G6._ _Done when: Neha sees nothing and a direct attempt is refused._
- [!] **M18-43** With skills off (D10), check typing, posting and copying still work. _Refs: SE3, G7._ _Done when: all three work and the friendly message shows._
- [!] **M18-44** Warn about sensitive text before posting and leave it out of outward-facing drafts. _Refs: SC2, SE5, G10._ _Done when: a password-like string triggers the warning and is missing from the Customer-facing draft._
- [!] **M18-45** Tick the SPEC "Done when" list using the tasks in section D. _Refs: SPEC section 13._ _Done when: all eight items are ticked or a gap is recorded._

## C. Test tasks

### After Step 1
- [ ] **M18-46** Run T6: open a draft and do not select Use this or Post. _Refs: T6, SK09, G1._ _Done when: nothing appears in the updates list._

### After Step 2
- [ ] **M18-47** Run T1: Meera selects Draft update then Leadership on Checkout payments failing. _Refs: T1, SK09._ _Done when: a 3 to 4 sentence draft in five-part order ends with "Next update by 15:00" and is tagged "Drafted by assistant"._
- [ ] **M18-48** Run T3: pick Customer-facing. _Refs: T3, SK09, SE9._ _Done when: no "Payments Team", "Platform Team", "deploy", cause detail, names or blame appear and it is marked copy-only._

### After Step 3
- [ ] **M18-49** Run T2: edit one line of the T1 draft and select Post update. _Refs: T2, SK09, G5._ _Done when: Meera is author with "assistant-drafted" and the timeline reads "Meera posted an update drafted with Draft update (Leadership)"._
- [ ] **M18-50** Run T7: Meera and Karan draft at the same time and Meera posts. _Refs: T7, SK09, SE7._ _Done when: Karan's panel still works and can be discarded, and only Meera's is logged._

### After Step 4
- [ ] **M18-51** Run T4: no fix time recorded, draft each style. _Refs: T4, SK09, G2._ _Done when: no fix time appears in any style._
- [ ] **M18-52** Run T5: no change since the 14:32 update, use Draft update. _Refs: T5, SK09, SE12._ _Done when: "No change since last update" and a short message appear._

### After Step 5
- [ ] **M18-53** Run T14: a draft panel is open and Priya changes status. _Refs: T14, SE6._ _Done when: "Incident has changed since this was drafted: refresh?" appears._
- [ ] **M18-54** Run T15: Priya changes status. _Refs: T15, FR-29, A9._ _Done when: Draft update is offered and skipping works._

### After Step 7
- [ ] **M18-55** Run T8: an update with no next-update time, select Check update. _Refs: T8, SK10._ _Done when: a "No next-update time" flag appears and Post anyway works._
- [ ] **M18-56** Run T9: the text "Should be fixed by 3 pm" with no recorded time, then check. _Refs: T9, SK10, SE17._ _Done when: it is flagged as an unverified promise._

### After Step 8
- [ ] **M18-57** Run T10: Search results slow for some users is Resolved, Meera opens Updates. _Refs: T10, SK11, SE16._ _Done when: only Resolution announcement is offered, Draft update is not, and "What fixed it" says "Not stated: please complete"._

### After Step 9
- [ ] **M18-58** Run T11: next update was due 15:00 and it is 15:12; a Commander opens the card, then Neha (Viewer) does. _Refs: T11, SK12._ _Done when: the Commander sees minutes since the last update and Neha sees no reminder._

### After Step 10
- [ ] **M18-59** Run T12: Neha opens the Updates section, then tries a direct attempt. _Refs: T12, G6, SE10._ _Done when: no Draft update, Check update or Resolution announcement shows and the attempt is refused._
- [ ] **M18-60** Run T13: skills unavailable, Meera selects Draft update. _Refs: T13, SE3, G7._ _Done when: the friendly message shows and she can still type, post and copy an update._

## D. Wrap-up tasks

### Done-when items
- [ ] **M18-61** Tick: Draft update (Leadership) is short, has the five-part order and ends with a next-update time; it is tagged "Drafted by assistant". _Refs: SPEC 13._ _Done when: T1 passed._
- [ ] **M18-62** Tick: Editing a line then posting shows Meera as author with an "assistant-drafted" tag on the timeline. _Refs: SPEC 13._ _Done when: T2 passed._
- [ ] **M18-63** Tick: Customer-facing style has no internal jargon or blame. _Refs: SPEC 13._ _Done when: T3 and the Step 6 quality check passed._
- [ ] **M18-64** Tick: Update check flags a post that has no next-update time. _Refs: SPEC 13._ _Done when: T8 passed._
- [ ] **M18-65** Tick: Customer-facing drafts are copy-only and never leave the app. _Refs: SPEC 13._ _Done when: T3 passed and nothing is sent anywhere._
- [ ] **M18-66** Tick: "No change since last update" shows when nothing has changed. _Refs: SPEC 13._ _Done when: T5 passed._
- [ ] **M18-67** Tick: On a Resolved incident only the Resolution announcement is offered. _Refs: SPEC 13._ _Done when: T10 passed._
- [ ] **M18-68** Tick: Viewers see none of these skills; with skills unavailable, posting and copying updates still work. _Refs: SPEC 13._ _Done when: T12 and T13 passed._

### Hand-off checks
- [ ] **M18-69** Check the Draft update entry point and audience choices can be hosted by the update box, the status/severity offer and the resolve step. _Refs: PLAN 4, Modules 08, 10, 11._ _Done when: all three places open it._
- [ ] **M18-70** Check posted updates carry the "assistant-drafted" marker and timeline wording with skill and audience. _Refs: PLAN 4, Modules 03, 08._ _Done when: both show on a posted drafted update._
- [ ] **M18-71** Check the reminder line slot exists on dashboard cards. _Refs: PLAN 4, Module 04._ _Done when: the line shows on an overdue card for staff._
- [ ] **M18-72** Check drafted text can be handed to the update box without posting. _Refs: PLAN 4, G1._ _Done when: Use this fills the box and nothing is posted._

### Close-out
- [ ] **M18-73** Record any new questions under "Open points" in SPEC.md. _Refs: SPEC 15._ _Done when: every question raised during the build is listed with its answer or "not decided"._
- [ ] **M18-74** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: root CLAUDE.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 14 |
| B. Build tasks | 31 |
| C. Test tasks | 15 |
| D. Wrap-up tasks | 14 |
| **Total** | **74** |

**Drop order:** 1) Update reminder (SK12, Could), 2) Update check's unverified-promise flag (SE17, Could), 3) Update check (SK10, Should), 4) Resolution announcement (SK11, Should). Never drop Draft update (SK09, Must) with all three audiences, the five-part order and next-update line, copy-only customer text, posting by a person only, and the unavailable fallback.

**Blocked / waiting:**
- All of section B until M18-01 (Module 15 gate) is ticked.

**Notes:** Skills only suggest; a person confirms. Nothing is posted or sent by a skill. Draft update is the first of the three priority skills to build. Count exceeds the usual range because every PLAN step, test scenario and Done-when item needs its own task.
