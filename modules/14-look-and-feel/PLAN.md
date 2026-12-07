# Plan: Module 14, Look & Feel and Ease of Use

| | |
|---|---|
| **Phase** | 2-8 (cross-cutting: define early, apply to everything after) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Every screen looks and reads the same calm, plain way and works for a stressed person on a laptop or a phone. A small set of shared patterns (severity badge, status steps, time display, counter, empty states, button wording, confirmation rule) exists first, is proven on a few screens, then rolled across every module using a checklist.

## 2. Before you start
**Modules that must be done first**
- [ ] Module 01: the severity names, definitions, colours, status order and sample incidents.
- [ ] Module 02 (for Step 2): the signed-in header and sign-in screen to restyle.
- [ ] Module 13 patterns: "Sending...", "Not sent", the connection bar. They must use the same look.

**Open decisions (use the default unless the user decides)**
- [ ] D11 Demo sign-in: lowercase first name with shared demo password, shown in the "Demo only: sample sign-ins" box. Affects Step 2.
- [ ] D12 Customer-impact limit 500 (other length limits as in SPEC section 4). Affects Step 3.
- [ ] D10 Demo-only switch to turn skills off: it sits near the demo box, in the same quiet style. Affects Step 2 and Module 15.
- [ ] SPEC open points: header name "Incident Response"; 24-hour clock; words always accompany colour, symbols optional.

**Sample data / wording needed:** SPEC section 7 wording table, the four severity definitions, the sample incidents (live SEV1, resolved SEV3).

## 3. Build steps

**Step 1: Pattern kit (thin slice)** (M)
Do: Define and show, on one reference page with sample data, the shared patterns: severity badge (colour plus label, dark text on yellow), status step indicator (Current word, ticks for passed), relative-plus-exact time, counter ("n / limit", "n over the limit"), "Required" marker, empty states, and the "Drafted by assistant" tag. Set readable text size, strong contrast, clear focus mark, minimum tap size.
Uses: Sections 4, 6, 7, 8 rules 1 to 3, 6, 11, 12.
Check: Scenarios 1, 2, 3 (back-step shows only the new current step), 7 (exact time on hover or tap).

**Step 2: Apply to sign-in, header and dashboard** (S)
Do: Sign-in with demo box and one plain failure message; header with app name, "Signed in as [name], [role]" and "Sign out" on every screen; dashboard card layout, "Declare incident" as the largest button (hidden for Viewers), the empty state with its celebration mark, and most severe first.
Uses: Section 6 (Sign-in, Dashboard); Flow 1; E36, E37, E31; FR-10.
Check: Scenarios 1 and 8; the live SEV1 incident shows first without scrolling.

**Step 3: Declare form patterns** (S)
Do: Labelled fields in order, each severity with its one-line definition, "Required" markers, messages beside the field and at the top with focus moved to the first missing field, counters, keyboard-only completion.
Uses: Flow 2, rules 7, 10, 11; E1, E7.
Check: Scenarios 5 and 11 (declare with keyboard only, clear focus).

**Step 4: Incident page top block and sections** (M)
Do: Title, severity, status steps, commander, time running and latest update visible without scrolling on a laptop and at the top on a phone. Then the five plain-heading sections (Who's involved, What's broken, Updates, Actions, Timeline), updates visibly separate from notes, "Catch me up" prominent, the sensitive-data reminder near update and note boxes.
Uses: Flow 1; rules 4, 5; E39, E40.
Check: Scenario 4 (phone-size window: key facts visible, Actions and Timeline without sideways scrolling).

**Step 5: Phone layout** (M)
Do: Single column below the narrow-window size in the SPEC; row of jump links (People, What's broken, Updates, Actions, Timeline; Write-up after Resolved); actions and timeline as stacked cards, never wide tables; declare form full screen; large tap targets.
Uses: Flow 4; rule 9; E39, N14-4.
Check: Scenario 4 on every section; Viewer on a phone has no empty gaps.

**Step 6: Long text, many items, enlarged text** (S)
Do: Long words and links wrap inside boxes; cards cut long text with "Show more"; "+N more" for many systems; over-limit text is kept, never cut; layout holds when the person enlarges text.
Uses: Flow 3; E5, N14-1, N14-2, N14-3.
Check: Scenario 6 (2200 characters in description: counter, layout intact, text not cut).

**Step 7: Confirmation rule and wording sweep** (S)
Do: Only three confirmations (resolve with open actions, withdraw, reopen); everyday actions are immediate. Read every message and button for jargon, blame and tone; messages say what happened and what to do next.
Uses: Flow 5; rules 7, 8.
Check: Scenario 12.

**Step 8: Role display and skill look** (S)
Do: Viewers see no edit, post, declare or drafting controls (except the three read-only skills); the skill button, hint, panel placement (beside the box, below it on a phone) and tag follow the kit, agreed with Module 15.
Uses: Section 3; rules 13, 14; E32.
Check: Scenarios 9 and 10.

**Step 9: Roll out to every module** (L)
Do: As each module is built, review it against the rollout checklist below before calling it Done.
Check: Scenarios 1 to 12 on the module's own screens.

**Step 10: Final sweep** (S)
Do: Walk the demo script on a laptop and a phone-sized window, keyboard only for one pass, a Viewer pass, and a contrast check.
Check: Every SPEC "Done when" item.

### Rollout checklist (each module uses the kit, nothing re-invented)
- [ ] 02 Sign-in: demo box, plain error, header
- [ ] 03 Timeline: time display, stacked cards on phone, order toggle readable
- [ ] 04 Dashboard: badges, cards, empty states, "+N more", "Update overdue" with words
- [ ] 05 Declare: Flow 2 patterns, counters, severity definitions, full screen on phone
- [ ] 06 Incident page: top block, jump links, "Catch me up" prominence, "No commander" with words
- [ ] 07 What's Broken: counters, reminder, empty states
- [ ] 08 Updates: counter, reminder, "Copy update", empty states
- [ ] 09 Actions: stacked cards, overdue marker with words, empty states
- [ ] 10 Status and severity: step indicator, badge
- [ ] 11 Resolve and reopen: confirmations only where listed, resolved header
- [ ] 12 Write-up: counters, status tags, facts in two columns then one
- [ ] 15 to 20 Skills: tag, hint, panel, "Assistant unavailable" greyed state

## 4. What this module must expose to others
- Severity badge, status step indicator, time display, counter, "Required" marker, empty-state and "Show more" patterns.
- The wording and tone rules plus the button style.
- The phone layout and tap-size rules.
- The look of the "Drafted by assistant" tag and the skill panel placement (with Module 15).

## 5. Test plan
| After step | SPEC test scenarios | Pass means |
|---|---|---|
| 1 | 1, 2, 3, 7 | Badge has colour and text; steps and times correct |
| 2 | 1, 8 | Dashboard readable at a glance; Declare hidden for Viewer |
| 3 | 5, 11 | Declare works unaided and by keyboard |
| 4, 5 | 4 | Key facts visible; no sideways scrolling |
| 6 | 6 | Long text safe and kept |
| 7 | 12 | Only three confirmations exist |
| 8 | 9, 10 | Viewer has no edit controls; tag visible |
| 9, 10 | 1 to 12 | All pass on every module's screens |

## 6. Risks and watch-outs
- **Retrofitting.** Restyling finished screens late is expensive. Build the kit in Step 1 and make each later module use it.
- **Colour alone.** Overdue, "No commander" and warnings must carry words. Check every badge in a greyscale view.
- **Phone testing left to the end.** Check a phone-sized window at every module's Done, not only in Step 10.
- **Jargon creeping in.** Messages from other modules may use technical words. Include a wording sweep in each rollout tick.
- **Gap:** the SPEC does not give exact narrow-window size beyond "about 700 wide (proposed)"; use that and note any change in Open points.

## 7. Cut line
Drop first, in order: (1) symbols beside colours (words always remain); (2) enlarged-text polish (N14-3); (3) Viewer-on-phone gap check (N14-4, Could); (4) "+N more" on cards; (5) keyboard polish beyond the Declare and Post update paths.
Never drop: severity colour plus label, step indicator, phone layout without sideways scrolling, counters, friendly empty states, hidden controls for Viewers, no jargon.

## 8. Progress tracker
- [ ] Step 1: Pattern kit
- [ ] Step 2: Sign-in, header and dashboard
- [ ] Step 3: Declare form patterns
- [ ] Step 4: Incident page top block and sections
- [ ] Step 5: Phone layout
- [ ] Step 6: Long text, many items, enlarged text
- [ ] Step 7: Confirmation rule and wording sweep
- [ ] Step 8: Role display and skill look
- [ ] Step 9: Rollout checklist fully ticked
- [ ] Step 10: Final sweep
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
