# Plan: Module 12, Post-Incident Write-up

| | |
|---|---|
| **Phase** | 6 (write-up) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Anyone signed in can open a write-up for an incident and see facts built automatically from the record. A Commander or Responder can fill in the short form, save a Draft, mark it Final once the incident is resolved, and edit it later with every change logged. Open follow-ups and urgent actions left open at resolve are shown, and the finished sample write-up reads correctly.

## 2. Before you start
**Modules that must be done first**
- [ ] Module 03: timeline entries and the full timeline view with its order toggle.
- [ ] Module 09: follow-up actions and the "add action" form with Type fixed to Follow-up.
- [ ] Module 11: resolved time, duration, reopen count, frozen list of open actions at resolve, and the write-up prompt that links here.
- [ ] Module 10: highest severity reached.
- [ ] Module 13 and 14 building blocks: "Not sent", live refresh, counters, status tags, empty-state patterns.
- [ ] Module 15 review panel exists before the skill buttons are wired (Step 9). Until then, leave the spot empty.

**Open decisions (use the default unless the user decides)**
- [ ] D7 Sample write-up vs demo step 19. Default: the finished sample write-up has a team-written root cause; the "Draft write-up" helper reads only notes and updates, so it says "Not stated: please complete". Affects Step 1 (sample content check).
- [ ] D1 Editing on a Resolved incident. Default: allowed for notes, updates and actions. The write-up is always editable by Commander and Responder either way, so no change to this module.
- [ ] D8 Panel buttons for read-only helpers (Timeline narrative, Leadership summary): Copy text, Try again, Discard. Affects Step 9 only.
- [ ] SPEC open points on Final rules: use the SPEC defaults (Summary and Root cause needed for Final; Final needs a Resolved incident; Final never returns to Draft; earlier text viewable).

**Sample data / wording needed:** the resolved "Search results slow for some users" incident with its finished write-up, one follow-up, and a severity history for scenario 8 (SEV3 to SEV1 to SEV2, can be built as a test case). Wording is in SPEC section 7.

## 3. Build steps

**Step 1: Read-only write-up with facts (thin slice)** (M)
Do: Add the Write-up section to the incident page. Show the facts panel (declared, resolved, duration, reopen count, current and highest severity, systems with owning team, people involved, update count, urgent actions open at resolve) and the full timeline. Show the sample write-up as plain text. Facts are computed from the record each time, not typed.
Uses: Sections 4, 5 Flow 1, 6; FR-45, FR-47, E10; D7.
Check: Scenario 1 (Neha sees all facts and the finished write-up, no edit controls).

**Step 2: Active-incident view** (S)
Do: On an unresolved incident show "Incident still active" notice, "Not resolved yet", "Running: [time]", and keep facts live. Handle an incident with no updates or notes (updates: 0).
Uses: Flow 1; E27, N12-6.
Check: Scenario 5 (notice shows; Final unavailable once built).

**Step 3: Form and Save draft** (M)
Do: For Commander and Responder add the five fields with labels, placeholders, counters, over-limit blocking that keeps the text, and the sensitive-data reminder. Pre-fill Customer impact once, from the incident, on first open. "Save draft" sets status to Draft and writes the timeline entry; blank fields allowed.
Uses: Sections 4, 5 Flow 2, 7, 8 rules 4, 8; FR-46, FR-48, N12-3.
Check: Scenario 2; type over the limit and confirm nothing is lost.

**Step 4: Mark as final** (S)
Do: "Mark as final" only when Resolved, with the disabled hint otherwise. Refuse with the plain messages if Summary or Root cause is blank. Show "Finalised by [name] at [time]" and write the timeline entry. Root cause is never filled by the app.
Uses: Flow 3; rules 3, 5, 6.
Check: Scenarios 3 (first half), 4, 5.

**Step 5: Edit a Final write-up with history** (M)
Do: "Save changes" keeps status Final, adds an edit-history line (who, when) and a timeline entry, and keeps previous text viewable from the history. Never delete earlier text.
Uses: Flow 4; E28; FR-48.
Check: Scenario 3 (history shows Meera and time).

**Step 6: Flags and notices** (S)
Do: List urgent actions still open at resolve (from Module 11) with the "N urgent actions were still open" notice, kept even if later completed. Add the "reopened since finalised" notice, keeping Final status, and the false-alarm hint for quick resolves. Highest severity shown separately from current.
Uses: Section 6 notices; rules 2, 9, 12; E22, E25, E29, N12-2.
Check: Scenarios 6, 8, 11, 13.

**Step 7: Follow-up section** (S)
Do: List all follow-ups (title, owner, priority, due, status) with "Add follow-up" opening the normal form fixed to Follow-up. New ones appear here and in Actions at once; open ones are always shown.
Uses: Flow 5; rule 10; A7.
Check: Scenario 7.

**Step 8: Role protection and concurrency** (S)
Do: Viewers get plain text and no controls; any save attempt is refused ("You can read this write-up but not change it."). Two saves at once: last save wins, both logged, and a person's own typing is never overwritten by live updates. Failed send shows "Not sent" with text kept.
Uses: Flow 6; rules 1, 7, 11; N12-1, N12-4; Module 13.
Check: Scenarios 9 and 10.

**Step 9: Hosting places for skills** (S)
Do: Add the button row (Draft write-up, Timeline narrative, Leadership summary, Suggest follow-ups), role-limited, greyed with "Assistant unavailable" when skills are off. Wire to Module 15's review panel when it exists; accepting content only fills the form, with a "Needs your confirmation" marker. Hook the pre-save sensitive-information check. Add the " (assistant-drafted using ...)" suffix support to write-up timeline entries.
Uses: Sections 5 Flow 2, 6, 10; N12-5; D8.
Check: Scenario 12 (form works end to end with skills off).

**Step 10: Print view (Could)** (S)
Do: A clean page with facts, written sections, follow-ups and timeline, labelled Draft or Final, no buttons.
Uses: Flow 7; FR-49.
Check: Open Print view as Viewer and confirm nothing interactive shows.

**Step 11: Full pass** (S)
Do: Run all 13 scenarios on the sample incidents, on a phone-sized window too. Check against demo steps 12 and 14.
Check: Every SPEC "Done when" item.

## 4. What this module must expose to others
- Write-up form and status (Not started / Draft / Final) for Module 20 to fill and for Module 04 or the past list to link to.
- Module 11: the "write-up not yet completed" state, cleared on Final.
- Module 19/20: the host spot for Suggest follow-ups and Draft write-up, and the follow-up list.
- Module 15: free-text fields covered by the sensitive-information check.

## 5. Test plan
| After step | SPEC test scenarios | Pass means |
|---|---|---|
| 1 | 1 | Facts correct, read-only for Viewer |
| 2 | 5 | Active notice shows |
| 3 | 2 | Draft saved, logged |
| 4 | 4, 5 | Final blocked when blank or active |
| 5 | 3 | Edits logged with name and time |
| 6 | 6, 8, 11, 13 | Flags, highest severity, hint, reopened notice correct |
| 7 | 7 | Follow-ups listed; another can be added |
| 8 | 9, 10 | Viewer refused; both saves logged |
| 9 | 12 | Works with skills off |
| 11 | 1 to 13 | All pass |

## 6. Risks and watch-outs
- **Demo conflict (D7).** Step 19 expects "Not stated" on the resolved sample. Keep the sample write-up with a team-written root cause and make the helper read only notes and updates.
- **Typing overwritten by live updates.** Facts refresh live but form text must not. Test while someone else saves.
- **"People involved" is vague.** Use the SPEC default (anyone who held a role or posted an update, note or action) and show it the same on every screen.
- **Withdrawn items in counts.** Update count excludes withdrawn items; keep that consistent with Module 11.
- **Gap:** the SPEC does not say whether finalising writes the frozen open-action list again; read it from Module 11 and never recompute.

## 7. Cut line
Drop first, in order: (1) Print view (Could); (2) previous-text viewing in edit history, keep who and when; (3) skill button row wiring (the form still works); (4) phone polish beyond single-column.
Never drop: auto facts, Draft and Final flow, edit logging, open-action flag, follow-up section, Viewer read-only, active-incident notice.

## 8. Progress tracker
- [ ] Step 1: Read-only write-up with facts
- [ ] Step 2: Active-incident view
- [ ] Step 3: Form and Save draft
- [ ] Step 4: Mark as final
- [ ] Step 5: Edit a Final write-up with history
- [ ] Step 6: Flags and notices
- [ ] Step 7: Follow-up section
- [ ] Step 8: Role protection and concurrency
- [ ] Step 9: Hosting places for skills
- [ ] Step 10: Print view (Could)
- [ ] Step 11: Full pass
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
