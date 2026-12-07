# Plan: Module 18, Skills: Communicate Updates

| | |
|---|---|
| **Phase** | 7 (skills; build after Module 15, first of the three priority skills) |
| **Effort** | L overall (Draft update L; Update check M; Resolution announcement S; Update reminder S) |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
When this module is done, a Commander or Responder can press "Draft update", pick Team, Leadership or Customer-facing, review the draft, optionally check it, and post it as a normal update tagged "assistant-drafted". Resolution announcements, update checks and update reminders support the same flow. Nothing is ever posted or sent by a skill, and customer-facing text is copy-only.

## 2. Before you start
- [ ] **Module 15 finished:** review panel, tag, role gating, fallback, changed-incident notice, use record, sensitive-information check.
- [ ] **Module 08 finished:** update box, Post update, Copy update, next-update time, "Update overdue" marker, "Not sent" handling.
- [ ] **Module 10 finished:** the offer shown after a status or severity change (FR-29) with a Skip option.
- [ ] **Module 11 finished:** resolve step and the "No update has been posted. Add a final update?" offer; Resolved lock.
- [ ] **Modules 04, 07, 09, 03 available to read:** dashboard card (reminder line), notes, actions, timeline.
- [ ] **Sample data (Module 01):** live incident with the 14:15 update, 14:20 note, 14:30 status change, 14:32 update and a next-update time of 15:00; resolved Search incident with no recorded fix. SPEC Open point 6.
- [ ] **Decisions open, with defaults:**
  - D9 (customer-facing drafts): default copy-only, and may also be posted in the app as an update with the panel stressing copy. Decides Steps 2 and 3.
  - D1 (edits on Resolved): default updates allowed, so the final announcement can be posted (SC5). Decides Step 8.
  - D8: Update check is information-only; default Edit (back to the box), Post anyway, Discard; no Use this.
  - D12: reminder window per D12 (Step 9); slow and unavailable messages per D12.
  - D10 (demo switch) and D11 (demo sign-in): defaults as given; the demo uses Meera and Karan to show two drafts at once.

## 3. Build steps
Draft update first and fully; the other three follow one at a time.

**Step 1: Draft update, Team style, end to end without posting** (M)
Do: Add the "Draft update" button beside the update box. For now it produces the Team draft from the live incident, in the fixed five-part order, ending with the next-update line. Shown in the panel with tag and hint. Use this moves text into the update box only.
Uses: SK09 card, Flow A steps 1-4, rule 9, 13.
Check: T6 (nothing in the updates list until Post update).

**Step 2: Audience choices** (M)
Do: Show Team, Leadership, Customer-facing as the first click (that click starts the draft). Leadership: 3 to 4 sentences, impact-focused. Customer-facing: 3 to 5 sentences, plain headline, no team or system names, no cause detail, no names, plus "Copy-only. This app does not send it." and Copy text. Same options always give the same sections.
Uses: SK09 output format, rule 15, SE9; D9.
Check: T1, T3.

**Step 3: Post, tag and timeline** (S)
Do: Posting an assistant-drafted update shows the person as author with "assistant-drafted" even after editing; the timeline entry names the person, the skill and the audience. Two people can draft at once and only the posted one is logged.
Uses: Flow A steps 5-7, section 10, SC3, SC4, SE7.
Check: T2, T7.

**Step 4: Draft update, missing information** (S)
Do: Handle: nothing changed since last update ("No change since last update" plus the short alternative whose wording follows the status); just-declared incident; no next-update time set (highlighted blank); unknown facts say "Not known yet"; never a promised fix time; never a copy of the previous update.
Uses: SE1, SE12, SC1, rule 2, 14, 16.
Check: T4, T5.

**Step 5: Offer after status or severity change** (S)
Do: Add Draft update with the three audience choices to Module 10's offer. Skipping works and nothing is forced. Changed-incident notice if the draft is open while something changes.
Uses: Flow A "after a status change", rule 19, SE6, A9.
Check: T15, T14.

**Step 6: Quality check, Draft update (Must)** (M)
Do: Draft all three audiences on the live incident, the resolved incident, a brand-new incident and one with no next-update time. Compare to "Good output looks like" and "Bad output (must never happen)": no blame, no promised fix time, no invented order counts, no internal names in Customer-facing, always a next-update line, parts in order, not a copy of the last update. Repeat runs to confirm the same structure.
Check: T1, T3, T4, T5; every Bad item absent. Fix before continuing.

**Step 7: Update check** (M)
Do: Add "Check update" beside Post update. List at most 6 flags, each quoting the words with one suggestion: missing next-update time, missing impact, blame or speculation, jargon (Leadership and Customer-facing only), sensitive information, unverified promise. "Nothing to flag" and "Nothing to check yet" cases. Never rewrites, never blocks; Post anyway always works.
Uses: SK10 card, Flow B, rules 18, 20, SE17.
Check: T8, T9.

**Step 8: Resolution announcement and Resolved gating** (S)
Do: Add "Draft resolution announcement" in the resolve step and on a Resolved incident's Updates section until one is posted. Output: headline plus four short parts, at most 5 sentences; fix not recorded stays "Not stated: please complete". On Resolved incidents only this skill is offered, not Draft update.
Uses: SK11 card, Flow C, SE16, SC5; D1.
Check: T10.

**Step 9: Update reminder** (S)
Do: Show the one-line reminder on the incident card and under the header when the next-update time is within the D12 window or past, for Commander and Responder only. Selecting it opens a Team draft. Once per due time; Dismiss; no reminder when no next-update time.
Uses: SK12 card, Flow D, SC6.
Check: T11.

**Step 10: Gating, fallback, sign-off** (S)
Do: Viewers see none of these and are refused; with skills off (D10) typing, posting and copying still work; sensitive text warned about and left out of outward drafts. Tick Done-when.
Check: T12, T13, SC2.

## 4. What this module must expose to others
- The Draft update entry point and audience choices that the update box (Module 08), the status/severity offer (Module 10) and the resolve step (Module 11) can host.
- An "assistant-drafted" marker on posted updates, plus the timeline wording with skill and audience (Module 03, 08).
- The reminder line slot on dashboard cards (Module 04).
- A way to hand drafted text to the update box without posting it.

## 5. Test plan
| After step | Scenarios | Pass means |
|---|---|---|
| 1 | T6 | Draft appears; no update exists yet |
| 2 | T1, T3 | Correct length and order; customer text clean and copy-only |
| 3 | T2, T7 | Author plus tag; timeline names skill; two drafts independent |
| 4 | T4, T5 | No invented fix time; "No change since last update" |
| 5 | T14, T15 | Offered after change; skipping fine; change notice |
| 6 | T1, T3, T4, T5 plus Good/Bad lists | No Bad item on any sample |
| 7 | T8, T9 | Flags quoted; posting never blocked |
| 8 | T10 | Only announcement on Resolved |
| 9 | T11 | Reminder shown to staff, not Viewers |
| 10 | T12, T13 | Viewer refused; core posting works with skills off |

## 6. Risks and watch-outs
- **Customer-facing text leaks internal terms or a cause.** Reduce: Step 6 scans the output for team names, system names and cause words on every sample.
- **Draft copies the last update or invents a fix time.** Reduce: explicit tests T4, T5 and the "not word for word" check.
- **Copy-only versus posting in the app** (SPEC Open point 1). Reduce: use the D9 default; the panel wording stresses copying.
- **Status is locked after Resolved but the announcement must post** (SPEC Open point 2). Reduce: D1 default; confirm with Module 11.
- **Severity colour marks for SEV2 to SEV4 are proposed** (Open point 3). Reduce: always include the text label too.
- **Reminder repeats and becomes noise.** Reduce: one per due time, test dismissal.

## 7. Cut line
Drop in this order: 1) Update reminder (SK12, Could), 2) Update check's unverified-promise flag (SE17, Could), 3) Update check (SK10, Should), 4) Resolution announcement (SK11, Should). **Never drop:** Draft update (Must) with all three audiences, the five-part order and next-update line, copy-only customer text, posting by a person only, and the unavailable fallback.

## 8. Progress tracker
- [ ] Step 1: Draft update, Team style, end to end without posting
- [ ] Step 2: Audience choices
- [ ] Step 3: Post, tag and timeline
- [ ] Step 4: Draft update, missing information
- [ ] Step 5: Offer after status or severity change
- [ ] Step 6: Quality check, Draft update
- [ ] Step 7: Update check
- [ ] Step 8: Resolution announcement and Resolved gating
- [ ] Step 9: Update reminder
- [ ] Step 10: Gating, fallback, sign-off
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
