# Plan: Module 15, Skills Framework & Safety

| | |
|---|---|
| **Phase** | 7 (skills) |
| **Effort** | L |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Every skill, now and later, gets the same button, hint, review panel, tag, role limits, fallback and safety check without building them again. The sensitive-information check warns before risky text is posted or copied. This module is finished and signed off before any of Modules 16 to 20 starts, so those modules only describe what each skill does.

## 2. Before you start
**Modules that must be done first**
- [ ] Module 02: who is signed in, their role, and the refusal of forbidden actions (for skill gating).
- [ ] Module 03: timeline entries, and a way to add the " assistant-drafted using [skill]" suffix and small tag beside the author's name.
- [ ] Module 13: the "incident changed" signal (SE6), "Not sent", live refresh.
- [ ] Module 14: look of buttons, tags and panels.
- [ ] Core modules 05, 07, 08, 09, 11, 12 exist (the free-text boxes the check guards), or are added to Step 10 as they arrive.

**Technology**
- [ ] How the assistant produces content, and how the sensitive check finds text, both **need technology decision**. Steps 1 to 6 and 10 to 12 do not depend on it; the build uses a stand-in skill with fixed sample output so the framework can be proven first.

**Open decisions (use the default unless the user decides)**
- [ ] D2 Withdrawn items containing sensitive text. Default: the original stays viewable to Commanders only after withdrawal; others see "withdrawn". Affects Step 10 (and a small change in Module 03's display).
- [ ] D8 Panel buttons for information-only skills. Default: Copy text, Try again, Discard (no Use this or Edit). Affects Steps 3 and 5.
- [ ] D9 Customer-facing drafts: copy-only, and may also be posted as an update with the panel stressing copy. Affects Step 5 (copy-only handling is owned by Module 18).
- [ ] D10 Demo-only switch to turn skills off. Default: a small switch near the demo sign-in box. Affects Step 6.
- [ ] D12 Slow message and unavailable message delays as in the SPEC. Affects Step 6.

**Sample wording needed:** SPEC section 7 table; skill list and roles from SPEC section 4 and requirements Section 12.3.

## 3. Build steps

**Step 1: Skill card format and register** (S)
Do: Write the one-page card template (seven fields) and the single register listing every skill SK01 to SK20 (ID, name, job, where offered, roles, priority, owner module, rules). Mark SK19 "Later, not built". No screen in the app edits it.
Uses: Section 4; rules 20, 21; requirements 12.1, 12.7.
Check: Done-when item "card format and register cover every skill"; adding a skill means adding one card only.

**Step 2: Role gating** (S)
Do: Decide, from the register, which skills each role sees: Viewer gets only Catch me up, Timeline narrative, Leadership summary. Hide the others and refuse them if reached another way with "This helper is for Commanders and Responders." A skill never adds a permission (a Responder cannot apply a severity suggestion).
Uses: Section 3; G6; SE10; rule 16.
Check: Scenarios 4, 5, 17.

**Step 3: Button, hint and review panel with a stand-in skill (thin slice)** (M)
Do: Small labelled skill button beside a box with the "i" hint; the shared review panel showing skill name, "Drafted by assistant" tag, markers, warnings, result and the four choices (or the D8 set for information-only skills). Use a stand-in skill with fixed text on the update box. The panel never interrupts the page; phone: below the box, buttons stacked.
Uses: Sections 5 Flow 1, 6; G3, G4, G9; rule 19.
Check: Scenario 1 (panel with four choices, tag, nothing posted); Scenario 6 for a read-only skill (nothing written).

**Step 4: Use this, Edit, Try again, Discard** (M)
Do: "Use this" only fills the real box (once, even if pressed twice); "Edit" makes the panel text editable; "Try again" keeps earlier versions ("Version 2 of 2"); "Discard" leaves nothing on the timeline; closing leaves a private "Draft waiting" marker. One result per person per skill per incident; others never see it.
Uses: Flow 1 steps 4 to 8; rules 13, 14; G1; SE2, SE7, SE8; N15-2, N15-3, N15-7.
Check: Scenarios 1, 3, 14.

**Step 5: Accepting and the timeline** (M)
Do: When the person presses the normal Post or Save button, the normal timeline entry gets " · assistant-drafted using [skill]" and the author shows a small "assistant-drafted" tag, which stays after edits. Information-only skills copy text and write no timeline entry. Record every use outcome in the skill use record (Step 9).
Uses: Flow 2; G5; section 10; rule 17.
Check: Scenarios 2, 3, 6; no new item exists before the second click.

**Step 6: Never in the way** (M)
Do: "Working on it..." appears at once; after the slow delay a notice with Cancel; after the unavailable delay (or immediately if unreachable) "The assistant isn't available right now. You can carry on without it." naming the manual route. Buttons grey with "Assistant unavailable" without moving the layout. Add the demo-only switch (D10). Prove declare, update, resolve and write-up all work with skills off.
Uses: Flow 4; G7, G11; SE3.
Check: Scenarios 7 and 18.

**Step 7: Honest-output rules for every skill** (M)
Do: Provide the shared markers ("Not known yet", "Not stated: please complete", "Needs your confirmation"), the "what is missing first" layout for thin incidents, the fixed section order per skill, blame-free wording and the list-possibilities rule for conflicting theories. Write these as a pass-fail checklist (G1 to G12 testable meanings) that every later skill must pass. Real content checks (scenarios 8, 9, 15) are run on the first real skill, then re-run for each new one.
Uses: G2, G8, G9; SE1, SE4; N15-1.
Check: Scenarios 8, 9, 15 pass for the first real skill; stand-in shows markers correctly.

**Step 8: Changed incident and two people at once** (S)
Do: Show "Incident has changed since this was drafted: refresh?" with "Refresh draft" when Module 13's signal fires, keeping the person's text untouched. Each person has an independent draft.
Uses: Flow 5; SE6, SE7.
Check: Scenarios 13 and 14.

**Step 9: Sensitive-information check on the update box** (L)
Do: On pressing Post, look for passwords, keys and secrets, and customer personal details; if found, show the calm warning with "Go back and edit" (flagged text highlighted), "Hide flagged text" (replaced with "[removed]", still needs Post), and "Post anyway". Show flagged text partly hidden only; do not warn twice about the same text in the same box; unavailable check means normal posting. Record the use outcome.
Uses: Flow 3; rules 22 to 28; G10; SE5; N15-5.
Check: Scenarios 10, 11, 12.

**Step 10: Roll the check across every free-text box and copy** (M)
Do: Work through the rollout list: declare form text and customer impact, notes, updates, action titles, reasons (status, resolve, reopen), write-up fields, and "Copy update". Outward drafts leave flagged content out with the standard line. Apply D2 for withdrawal of flagged items.
Uses: Flow 3 steps 5, 6; rule 28; N15-6; D2.
Check: Scenario 10 repeated in each box.

**Step 11: Skill use record** (S)
Do: Store every use (skill, person, time, incident, outcome including Not available and Warning shown and person continued, accepted or not). Only accepted results appear on the timeline.
Uses: Section 4; rule 21.
Check: Scenario 12 shows the warning in the record; discarded results appear only there.

**Step 12: Readiness gate for Modules 16 to 20** (S)
Do: Run all 18 scenarios and the G1 to G12 checklist; fix; set Status to Done. Hand the card template, register and checklist to the skill modules. No skill module starts before this step is ticked.
Check: Every SPEC "Done when" item.

### Rollout checklist for the sensitive check (Step 10)
- [ ] 05 Declare (title, what we see, customer impact)
- [ ] 07 What's Broken (impact, notes)
- [ ] 08 Updates (post and "Copy update")
- [ ] 09 Actions (titles)
- [ ] 10, 11 Reasons (status change, resolve, reopen)
- [ ] 12 Write-up (before save)
- [ ] 15 skill drafts and what skills read

## 4. What this module must expose to others
- Skill card template and the one-list register (adding a skill needs one card).
- The shared button, hint, review panel, tag and "Draft waiting" marker.
- Role gating and the refusal message for restricted skills.
- The never-in-the-way fallback and the demo-only skills-off switch.
- The pass-fail honesty checklist (G1 to G12) and shared markers.
- The sensitive-information check hook before post, save and copy, and the skill use record.

## 5. Test plan
| After step | SPEC test scenarios | Pass means |
|---|---|---|
| 2 | 4, 5, 17 | Viewer sees only three skills; others refused |
| 3 | 1, 6 | Panel with tag and four choices; nothing saved |
| 4 | 1, 3, 14 | Discard leaves no trace; drafts private |
| 5 | 2, 3 | Timeline names person and skill only after posting |
| 6 | 7, 18 | App fully works with skills off; unavailable message shows |
| 7 | 8, 9, 15 | Nothing invented; theories listed; blame-free (first real skill) |
| 8 | 13, 14 | Changed notice shows; drafts independent |
| 9, 10 | 10, 11, 12 | Warning before post; three choices work; every box covered |
| 12 | 1 to 18 | All pass; G1 to G12 ticked |

## 6. Risks and watch-outs
- **Building skills first.** The framework gets skipped when the schedule is tight. Keep Step 12 as a hard gate.
- **A skill that acts by itself.** Test G1 by confirming that opening a result changes nothing in the incident; repeat for each skill.
- **False alarms or misses in the check.** It says "looks like" and always allows "Post anyway"; keep wording cautious and test harmless text.
- **Sensitive text in the history.** Withdrawal keeps the original (rule 5.9). D2 default hides it from non-Commanders; confirm with the user and Module 03.
- **Gap:** the SPEC does not say how the check treats text already saved; treat it as covered by withdrawal only.
- **Demo switch scope.** Keep D10 a plain switch, not a management screen.

## 7. Cut line
Drop first, in order: (1) "Draft waiting" marker (N15-3); (2) multiple-version browsing; (3) "Hide flagged text" convenience (keep warn plus go back plus post anyway); (4) the check on "Copy update" and reasons (keep update, note, write-up); (5) skill use record detail beyond accepted or discarded.
Never drop: tag and four choices, suggest-never-act, role gating, never-in-the-way fallback, timeline entry on acceptance, password warning, register and card template.

## 8. Progress tracker
- [ ] Step 1: Skill card format and register
- [ ] Step 2: Role gating
- [ ] Step 3: Button, hint and review panel
- [ ] Step 4: Use this, Edit, Try again, Discard
- [ ] Step 5: Accepting and the timeline
- [ ] Step 6: Never in the way
- [ ] Step 7: Honest-output rules
- [ ] Step 8: Changed incident and two people at once
- [ ] Step 9: Sensitive-information check on the update box
- [ ] Step 10: Check rolled across every free-text box
- [ ] Step 11: Skill use record
- [ ] Step 12: Readiness gate for Modules 16 to 20 passed
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
