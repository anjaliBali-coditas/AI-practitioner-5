# Plan: Module 13, Live Shared Record & Reliability

| | |
|---|---|
| **Phase** | 2-8 (cross-cutting: start early, apply to everything after) |
| **Effort** | L |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
The app behaves as one shared record: a change by one person appears for everyone without a refresh, buttons never offer something that is no longer valid, and nothing a person typed is silently lost. It has no screen of its own, so "done" means every screen that changes data follows the same behaviour, shown through a rollout checklist.

## 2. Before you start
**Modules that must be done first**
- [ ] Module 01: the stored sample data and the five people, kept as one shared copy (a refresh loses nothing).
- [ ] Module 02 (for Step 8 only): sign-in ending and returning to the same place.
- [ ] Module 03 (for Steps 3 and 7): timeline entries from each of two simultaneous edits.

**Technology**
- [ ] How changes reach other windows and how a send is made safe to repeat both **need technology decision**. Do not start Step 2 until the root CLAUDE.md records it. Steps 1 and 3 can be designed without it.

**Open decisions (use the default unless the user decides)**
- [ ] SPEC open points: live delay target as in the SPEC; typed text need not survive a deliberate refresh; a different person signing in on the same device never sees the previous person's unsent text.
- [ ] D11 Demo sign-in (lowercase first name, shared demo password) is used for all two-window tests.

**Sample data needed:** the live "Checkout payments failing" incident and the resolved sample; Arjun, Meera, Karan, Neha, Priya. Wording is in SPEC section 7.

## 3. Build steps

**Step 1: One shared record that survives refresh** (M)
Do: Confirm all incident data lives in one shared copy, with order of events set by when the app receives each change (never by a device clock). Refresh returns the same screen with everything present.
Uses: Sections 4, 8 rules 2, 8; E41.
Check: Scenario 3.

**Step 2: First live slice: status on two windows** (L)
Do: Build the live-update mechanism and prove it on only two places: the incident header status/timeline and the dashboard card. A status change in one window shows in the other within the live delay target; a resolve moves the card to Past. Keep typing and reading position untouched.
Uses: Flow 1; FR-11, E9; rules 1, 11.
Check: Scenarios 1 and 2. This is the demo step 9 slice.

**Step 3: Safe sending (double-click and retry)** (M)
Do: Make a reusable "send" behaviour: button shows "Sending..." and ignores repeats; each attempt carries a marker so a retry of something that already arrived creates nothing new. Apply first to Declare incident and Post update.
Uses: Flow 3; E4, N13-3; rules 5, 6.
Check: Scenarios 4 and 5.

**Step 4: Not sent and connection bar** (M)
Do: On failure show "Not sent. Your text is still here." with "Try again", text kept exactly as typed. Add the calm connection bar (lost, stale warning, back online) and catch-up on return without duplicates.
Uses: Flow 5; E21, N13-1; rule 9.
Check: Scenario 6 (cut the connection while posting a note); then restore and confirm one item.

**Step 5: No stale buttons** (M)
Do: After a live change, controls update to match role and current state. A stale submit is refused with the current state in plain words ("This incident was resolved by [name], just now.") and the text stays. Open confirmation panels re-check before accepting.
Uses: Flow 2; E9, N13-4; rules 3, 4.
Check: Scenarios 9 and 10.

**Step 6: Live changes never disturb the person** (S)
Do: Typed text, cursor and scroll never move when something new arrives. New timeline entries show "New entries below. Jump to latest." Show "Updated by [name], [time ago]." near the header.
Uses: Flow 1 step 4; N13-2; rule 11.
Check: Scenario 11.

**Step 7: Simultaneous edits** (S)
Do: Last save wins; both saves become separate timeline entries; the later one carries "(replaced a change by [name] made at [time])". The earlier editor sees "[name] saved a change after you. Both changes are kept in the history." No conflict dialog.
Uses: Flow 4; E8; rule 7.
Check: Scenario 7.

**Step 8: Sign-in ended** (M)
Do: When sign-in has ended, go to sign-in with the message; keep unsent text on the person's own device (needs technology decision); restore it only for the same person after sign-in, never for another.
Uses: Flow 6; E20; rule 10.
Check: Scenario 8; also sign in as a different person and confirm no text shows.

**Step 9: Roll out to every module** (L)
Do: Work through the rollout checklist below, one module at a time, as each module is built. Run the module's own live and send tests on it.
Uses: Section 11.
Check: Scenario 12 (skills off changes nothing) and each row below.

**Step 10: Extras and the skill change signal** (S)
Do: "Updated just now" on changed dashboard cards (Should); "Updated by" notice above the write-up form; publish the "incident changed" signal the skill panel uses (SE6).
Uses: Sections 6, 11.
Check: Open a draft in a skill panel (once Module 15 exists), post an update elsewhere, see the notice.

### Rollout checklist (tick as each module adopts the behaviour)
- [ ] 02 Sign-in: "sign-in ended" message, same-person text return (Step 8)
- [ ] 03 Timeline: new entries live, "Jump to latest", both edits logged
- [ ] 04 Dashboard: cards change, reorder, move to Past live; empty state returns by itself
- [ ] 05 Declare: Sending..., one incident only, Not sent keeps text
- [ ] 06 Incident page: header, people, counts live; connection bar; controls follow state
- [ ] 07 What's Broken: systems and impact live; simultaneous impact edits (scenario 7)
- [ ] 08 Updates: one update on double-click; Not sent; stale post after resolve refused
- [ ] 09 Actions: one action on double-click; status changes live; counts live
- [ ] 10 Status and severity: no stale controls on other windows (scenarios 1, 9)
- [ ] 11 Resolve and reopen: one change for two Commanders; panel re-checks
- [ ] 12 Write-up: facts live; typed text never replaced; "Updated by" notice
- [ ] 15 to 20 Skills: change signal shown in panel; nothing in the skill flow breaks live behaviour

## 4. What this module must expose to others
- A reusable "send safely" behaviour (Sending..., repeat-proof, retry without duplicates, Not sent with text kept).
- A live-update signal each screen subscribes to, and a "what changed, by whom" notice.
- The "incident changed" signal for Module 15 (SE6).
- A rule for refusals that always uses the current state of the incident.
- Unsent-text keeping for sign-in ended (Module 02).

## 5. Test plan
| After step | SPEC test scenarios | Pass means |
|---|---|---|
| 1 | 3 | Refresh keeps updates, notes, actions, timeline |
| 2 | 1, 2 | Other window changes with no refresh; card moves |
| 3 | 4, 5 | One incident, one update |
| 4 | 6 | Not sent, text intact, Try again posts once |
| 5 | 9, 10 | Viewer sees live change, no edit controls; stale submit refused, text kept |
| 6 | 11 | Typing unchanged during live change |
| 7 | 7 | Later save shown, both on timeline |
| 8 | 8 | Text back after same person signs in |
| 9, 10 | 12, then all | Skills off changes nothing; checklist fully ticked |

## 6. Risks and watch-outs
- **Built too late.** Modules 04 and 10 depend on it. Do Steps 1 to 3 before Module 04 and 05 are built, so they start with it in place.
- **Retrofit cost.** Adding safe sending after forms exist is costly. Give each new module the reusable behaviour from the start and tick the checklist at its "Done".
- **Live updates disturbing typing.** Test each form while another window posts.
- **Role leakage.** Live messages must never reveal what a role cannot see; test with Neha open.
- **Gap:** the SPEC does not say how "Updated just now" interacts with the phone layout; keep it to one line and check with Module 14.

## 7. Cut line
Drop first, in order: (1) "Updated just now" on cards; (2) two windows signed in as the same person (N13-5); (3) "Jump to latest" polish; (4) sign-in-ended text return (E20, Should); (5) catch-up detail after a long gap beyond "nothing duplicated".
Never drop: live status change in two windows, refresh keeps data, double-submit protection, Not sent keeps text, no stale buttons, both simultaneous saves logged.

## 8. Progress tracker
- [ ] Step 1: One shared record that survives refresh
- [ ] Step 2: First live slice
- [ ] Step 3: Safe sending
- [ ] Step 4: Not sent and connection bar
- [ ] Step 5: No stale buttons
- [ ] Step 6: Live changes never disturb the person
- [ ] Step 7: Simultaneous edits
- [ ] Step 8: Sign-in ended
- [ ] Step 9: Rollout checklist fully ticked
- [ ] Step 10: Extras and the skill change signal
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
