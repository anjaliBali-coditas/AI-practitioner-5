# Task list: Module 14, Look & Feel and Ease of Use

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 73 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M14-01** Confirm Module 01 is done: severity names and definitions, colours, status order, the wording table and the sample incidents (live SEV1, resolved SEV3) are available. _Refs: Section 11._ _Done when: the four severity definitions and both sample incidents can be shown on a test page._
- [ ] **M14-02** Confirm Module 02 is done (needed for Step 2): the sign-in screen and the signed-in header exist to be restyled. _Refs: A11._ _Done when: both screens open for a demo user._
- [ ] **M14-03** Confirm the Module 13 patterns ("Sending...", "Not sent", the connection bar) exist and will use this module's look. _Refs: Section 11._ _Done when: each pattern is visible on a test screen._
- [ ] **M14-04** Confirm decision D11 (demo sign-in). Default: lowercase first name with the shared demo password "demo1234", listed in the "Demo only: sample sign-ins" box. _Refs: D11, A11._ _Done when: the decision is recorded and Step 2 follows it._
- [ ] **M14-05** Confirm decision D12 (numbers) for this module. Default: customer-impact limit 500; other length limits as in SPEC section 4. _Refs: D12, E5._ _Done when: the limits are recorded and Step 6 follows them._
- [ ] **M14-06** Confirm decision D10 (demo-only switch to turn skills off). Default: yes, placed near the demo box in the same quiet style. _Refs: D10._ _Done when: the decision is recorded and Step 2 follows it._
- [ ] **M14-07** Confirm the SPEC open points. Default: header name "Incident Response"; 24-hour clock; words always accompany colour, symbols optional. _Refs: SPEC section 15._ _Done when: each default is recorded or replaced by the user's choice._
- [ ] **M14-08** Raise question: the SPEC gives the narrow-window size only as "about 700 wide (proposed)". Use that and note any change under "Open points". _Refs: E39, PLAN section 6._ _Done when: the figure is recorded under "Open points" in SPEC.md._

## B. Build tasks

### Step 1: Pattern kit (thin slice)

- [ ] **M14-09** On one reference page with sample data, show the severity badge (colour plus label, dark text on yellow) and the status step indicator (word "Current", ticks for passed, only the new current step highlighted after a move back). _Refs: Section 6, rules 1, 2, 4; E11._ _Done when: all four badges and every step state show correctly._
- [ ] **M14-10** Show the time display (relative first, exact local time with zone on hover or tap, 24-hour clock), the counter ("[n] / [limit]", "[n] over the limit") and the "Required" marker. _Refs: A10, E19, E5, rule 6._ _Done when: hovering a time shows e.g. "14:32 IST, 7 Dec 2026" and the counter switches to "over the limit"._
- [ ] **M14-11** Show the empty states ("No active incidents 🎉", "No past incidents yet.", "No incidents match your search.", "No updates yet.", "No notes yet.", "No actions yet.") and the "Drafted by assistant" tag. _Refs: E36, Section 7, rule 14._ _Done when: each wording shows on the reference page._
- [ ] **M14-12** Set readable text size (at least 16), strong contrast (at least 4.5 to 1), a clear focus mark and minimum tap size (44 by 44). _Refs: rules 3, 11, 12._ _Done when: a contrast check passes and tabbing shows focus on every control._

### Step 2: Apply to sign-in, header and dashboard

- [ ] **M14-13** Restyle sign-in: app name, two labelled fields, one large "Sign in" button, the "Demo only: sample sign-ins" box with the skills-off switch near it (D10), and one plain failure message with no hint about which part was wrong. _Refs: E31, A11, D10, D11._ _Done when: a wrong password shows one plain message and the demo box is clearly marked._
- [ ] **M14-14** Show the header on every screen with the app name, "Signed in as [name], [role]" and "Sign out". _Refs: Section 6._ _Done when: all screens show the same header._
- [ ] **M14-15** Lay out the dashboard: cards with the key facts, most severe first then most recent, "Declare incident" as the largest button (hidden for Viewers), and the empty state with its celebration mark. _Refs: Flow 1, FR-10, E36, E37._ _Done when: the live SEV1 incident shows first without scrolling and Neha sees no Declare button._

### Step 3: Declare form patterns

- [ ] **M14-16** Show Declare fields in order (Title, What we see, Severity with a one-line definition for each level, Affected systems, Customer impact) with "Required" markers, plain messages beside the field and at the top, and focus moved to the first missing field. _Refs: Flow 2, E1, E7, rule 7._ _Done when: submitting empty shows the messages and focus lands on Title._
- [ ] **M14-17** Add counters to Declare fields and make the whole form completable with the keyboard alone. _Refs: rules 10, 11._ _Done when: a person can declare an incident using only the keyboard with focus always visible._

### Step 4: Incident page top block and sections

- [ ] **M14-18** Show title, severity, status steps, commander, time running and latest update without scrolling on a laptop and at the top on a phone. _Refs: Flow 1, rule 5, E39._ _Done when: all six facts are visible on first load at both sizes._
- [ ] **M14-19** Add the five plain-heading sections (Who's involved, What's broken, Updates, Actions, Timeline), keep updates visibly separate from notes, make "Catch me up" the most prominent button, and place "Don't paste passwords or customer personal data" near the update and note boxes. _Refs: Section 6, E40._ _Done when: the sections, separation and reminder appear on the live incident._

### Step 5: Phone layout

- [ ] **M14-20** Make layouts one column below about 700 wide, add the row of jump links (People, What's broken, Updates, Actions, Timeline; Write-up after Resolved) and show actions and timeline as stacked cards, never wide tables. _Refs: Flow 4, E39, rule 9._ _Done when: the incident page needs no sideways scrolling in a phone-sized window._
- [ ] **M14-21** Make the Declare form full screen on a phone, make tap targets at least 44 by 44, and remove empty gaps where hidden controls would be for a Viewer. _Refs: E39, N14-4, rule 9._ _Done when: Neha on a phone sees no gaps and every button is easy to tap._

### Step 6: Long text, many items, enlarged text

- [ ] **M14-22** Wrap long words and links inside their boxes, cut long text on cards with "Show more", and show "+N more" for many systems. _Refs: Flow 3, E5, N14-1, N14-2._ _Done when: a long link and a card with eight systems stay inside their cards._
- [ ] **M14-23** Never cut over-limit text silently, block submitting with a plain message, and keep the layout intact when the person enlarges the text. _Refs: E5, N14-3, rule 10, rule 12._ _Done when: 2200 characters stay in the box and enlarged text causes no overlap._

### Step 7: Confirmation rule and wording sweep

- [ ] **M14-24** Keep exactly three confirmations (resolve with open actions, withdraw, reopen) and make everyday actions immediate. _Refs: Flow 5, rule 8._ _Done when: only those three ask "are you sure"._
- [ ] **M14-25** Read every message and button for jargon, blame and tone, so each says what happened and what to do next. _Refs: rule 7, Section 6._ _Done when: no message uses codes, jargon or blame._

### Step 8: Role display and skill look

- [ ] **M14-26** Hide edit, post, declare and drafting controls from Viewers, leaving only the three read-only skills. _Refs: Section 3, rule 13, E32._ _Done when: Neha sees none of those controls on any screen._
- [!] **M14-27** Agree with Module 15 the skill button, hint, panel placement (beside the box, below it on a phone) and the "Drafted by assistant" tag. _Refs: rule 14, Section 11._ _Done when: Module 15 uses the same look from this kit._ _Blocked by: Module 15._

### Step 9: Roll out to every module

- [ ] **M14-28** As each module is built, review it against the Rollout list below (including a phone-size window and a wording sweep) before calling it Done. _Refs: PLAN section 3 Step 9._ _Done when: each module's own screens pass Scenarios 1 to 12._

### Step 10: Final sweep

- [ ] **M14-29** Walk the demo script on a laptop and on a phone-sized window, once with keyboard only and once as a Viewer. _Refs: Section 13._ _Done when: no step needs sideways scrolling, a mouse or an edit control for Neha._
- [ ] **M14-30** Run a contrast check and a greyscale check of every badge and marker. _Refs: rules 1, 3, N14-5._ _Done when: every badge, overdue marker and warning still carries words and passes contrast._

### Rollout

Tick each module as it uses the kit. Each task is blocked until that module is built.

- [!] **M14-31** Rollout to Module 02 Sign-in: demo box, plain error, header. _Refs: E31, A11._ _Done when: sign-in matches Step 2._ _Blocked by: M14-13._
- [!] **M14-32** Rollout to Module 03 Timeline: time display, stacked cards on phone, order toggle readable. _Refs: E19, rule 6._ _Done when: times show relative and exact, and the phone timeline has no sideways scrolling._ _Blocked by: M14-10._
- [!] **M14-33** Rollout to Module 04 Dashboard: badges, cards, empty states, "+N more", "Update overdue" with words. _Refs: E36, N14-1, N14-5._ _Done when: the dashboard passes Scenarios 1 and 8._ _Blocked by: Module 04._
- [!] **M14-34** Rollout to Module 05 Declare: Flow 2 patterns, counters, severity definitions, full screen on phone. _Refs: E1, E7._ _Done when: Scenarios 5 and 11 pass on the real form._ _Blocked by: Module 05._
- [!] **M14-35** Rollout to Module 06 Incident page: top block, jump links, "Catch me up" prominence, "No commander" with words. _Refs: E39, N14-5._ _Done when: Scenario 4 passes on the real page._ _Blocked by: Module 06._
- [!] **M14-36** Rollout to Module 07 What's Broken: counters, reminder, empty states. _Refs: E5, E40._ _Done when: the section shows counters, the reminder and friendly empty states._ _Blocked by: Module 07._
- [!] **M14-37** Rollout to Module 08 Updates: counter, reminder, "Copy update", empty states. _Refs: E5, E40._ _Done when: the Update box shows a counter, the reminder and "No updates yet."_ _Blocked by: Module 08._
- [!] **M14-38** Rollout to Module 09 Actions: stacked cards, overdue marker with words, empty states. _Refs: E39, rule 1._ _Done when: actions show as stacked cards on a phone and "overdue" carries words._ _Blocked by: Module 09._
- [!] **M14-39** Rollout to Module 10 Status and severity: step indicator and badge. _Refs: rules 1, 4._ _Done when: Scenarios 2 and 3 pass on the real control._ _Blocked by: Module 10._
- [!] **M14-40** Rollout to Module 11 Resolve and reopen: confirmations only where listed, resolved header. _Refs: rule 8._ _Done when: Scenario 12 passes for resolve and reopen._ _Blocked by: Module 11._
- [!] **M14-41** Rollout to Module 12 Write-up: counters, status tags, facts in two columns then one. _Refs: E5, E39._ _Done when: facts show in two columns on a laptop and one on a phone._ _Blocked by: Module 12._
- [!] **M14-42** Rollout to Module 15 Skills framework: tag, hint, panel, "Assistant unavailable" greyed state. _Refs: rule 14._ _Done when: Scenario 10 passes and the greyed state shows when skills are off._ _Blocked by: Module 15._
- [!] **M14-43** Rollout to Module 16 Skills: Coordinate People, using the same tag, hint and panel. _Refs: rule 14._ _Done when: its output shows "Drafted by assistant" in the kit's panel._ _Blocked by: Module 16._
- [!] **M14-44** Rollout to Module 17 Skills: Understand What's Broken, using the same tag, hint and panel. _Refs: rule 14._ _Done when: its output shows "Drafted by assistant" in the kit's panel._ _Blocked by: Module 17._
- [!] **M14-45** Rollout to Module 18 Skills: Communicate Updates, using the same tag, hint and panel. _Refs: rule 14._ _Done when: its output shows "Drafted by assistant" in the kit's panel._ _Blocked by: Module 18._
- [!] **M14-46** Rollout to Module 19 Skills: Track Actions, using the same tag, hint and panel. _Refs: rule 14._ _Done when: its output shows "Drafted by assistant" in the kit's panel._ _Blocked by: Module 19._
- [!] **M14-47** Rollout to Module 20 Skills: Document What Happened, using the same tag, hint and panel. _Refs: rule 14._ _Done when: its output shows "Drafted by assistant" in the kit's panel._ _Blocked by: Module 20._

## C. Test tasks

### After Step 1

- [ ] **M14-48** Scenario 1: view the Dashboard with sample data. _Refs: Section 9, E39._ _Done when: every badge shows colour and label, e.g. "SEV1 · Critical" on "Checkout payments failing"._
- [ ] **M14-49** Scenario 2: open the live incident (status Identified). _Refs: Section 9._ _Done when: "Identified" is highlighted with "Current" and "Investigating" shows as passed._
- [ ] **M14-50** Scenario 3: have Arjun move status back to Investigating. _Refs: E11, Section 9._ _Done when: only "Investigating" is highlighted._
- [ ] **M14-51** Scenario 7: hover or tap the time on any card. _Refs: E19._ _Done when: the exact local time with zone shows._

### After Step 2

- [ ] **M14-52** Scenario 8: clear all active incidents and view the Dashboard as Meera and Neha. _Refs: E36, FR-10, permission._ _Done when: "No active incidents 🎉" shows with a Declare button for Meera and none for Neha._

### After Step 3

- [ ] **M14-53** Scenario 5: as a first-time person, open Declare incident and submit with the title blank. _Refs: E1, E7._ _Done when: each severity level shows a one-line definition and a plain message sits beside Title._
- [ ] **M14-54** Scenario 11: declare an incident and post an update using the keyboard only. _Refs: Section 9._ _Done when: both are completed with clear focus shown throughout._

### After Steps 4 and 5

- [ ] **M14-55** Scenario 4: in a phone-sized window, have Meera open the incident. _Refs: E39._ _Done when: title, severity, status and commander show without scrolling, and Actions and Timeline show without sideways scrolling._

### After Step 6

- [ ] **M14-56** Scenario 6: paste 2200 characters into the description. _Refs: E5._ _Done when: the counter says it is over the limit, the layout holds and the text is not cut._

### After Step 7

- [ ] **M14-57** Scenario 12: try Resolve with open actions, Withdraw, Reopen and Post update. _Refs: Section 9._ _Done when: the first three ask for confirmation and Post update does not._

### After Step 8

- [ ] **M14-58** Scenario 9: have Neha (Viewer) open an incident. _Refs: E32, permission._ _Done when: no edit, post, declare or drafting controls show._
- [!] **M14-59** Scenario 10: view a skill result. _Refs: Module 15._ _Done when: "Drafted by assistant" is visible._ _Blocked by: Module 15._

## D. Wrap-up tasks

- [ ] **M14-60** Tick: Every severity badge shows both colour and text. _Refs: Section 13._ _Done when: Scenario 1 has passed._
- [ ] **M14-61** Tick: Phone-size window: all five sections are usable without sideways scrolling. _Refs: Section 13._ _Done when: Scenario 4 has passed for every section._
- [ ] **M14-62** Tick: A new user can declare an incident without instructions. _Refs: Section 13._ _Done when: Scenario 5 has passed._
- [ ] **M14-63** Tick: Status step indicator highlights the current stage. _Refs: Section 13._ _Done when: Scenarios 2 and 3 have passed._
- [ ] **M14-64** Tick: Times show "x min ago" with exact time on hover or tap. _Refs: Section 13._ _Done when: Scenario 7 has passed._
- [ ] **M14-65** Tick: Empty states are friendly, including "No active incidents 🎉". _Refs: Section 13._ _Done when: Scenario 8 has passed and each empty state reads as in SPEC section 6._
- [ ] **M14-66** Tick: Long text shows a counter and never breaks the layout. _Refs: Section 13._ _Done when: Scenario 6 has passed._
- [ ] **M14-67** Tick: Forms work by keyboard with clear focus. _Refs: Section 13._ _Done when: Scenario 11 has passed._
- [ ] **M14-68** Hand-off check: severity badge, status step indicator, time display, counter, "Required" marker, empty-state and "Show more" patterns are available to every module. _Refs: PLAN section 4._ _Done when: at least two other modules reuse each pattern._
- [ ] **M14-69** Hand-off check: the wording and tone rules and the button style are written down for other modules. _Refs: PLAN section 4._ _Done when: another module owner can find them and the wording sweep has passed._
- [ ] **M14-70** Hand-off check: the phone layout and tap-size rules are available to every module. _Refs: PLAN section 4._ _Done when: every module's screens pass Scenario 4._
- [ ] **M14-71** Hand-off check: the look of the "Drafted by assistant" tag and the skill panel placement are agreed with Module 15. _Refs: PLAN section 4._ _Done when: Module 15 confirms it uses them._
- [ ] **M14-72** Record new questions under SPEC "Open points" and confirm the Rollout list is fully ticked. _Refs: SPEC section 15, Step 9._ _Done when: every question is listed with its answer or default and every Rollout task is ticked._
- [ ] **M14-73** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: modules/README.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 8 |
| B. Build tasks (including 17 Rollout tasks) | 39 |
| C. Test tasks | 12 |
| D. Wrap-up tasks | 14 |
| **Total** | **73** |

**Blocked / waiting:**
- M14-27 and M14-59 wait for Module 15.
- Rollout tasks M14-31 to M14-47 each wait for their module (or the named step task). M14-72 and M14-73 can only finish when every module has been built.

**Notes:** The list runs above the usual size because the Rollout has one task per module (17) and the SPEC fixes 12 scenarios and 8 "Done when" items. Defaults used unless the user decides: D10, D11, D12, SPEC open-point defaults. Steps 2 to 8 are applied to each screen as its module is built; define the pattern kit (Step 1) before Modules 04 and 05. Cut line (PLAN section 7): drop symbols beside colours, then enlarged-text polish, Viewer-on-phone gap check, "+N more", and keyboard polish beyond Declare and Post update.
