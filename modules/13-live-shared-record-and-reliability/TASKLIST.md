# Task list: Module 13, Live Shared Record & Reliability

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 71 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M13-01** Confirm Module 01 is done: the sample data and the five people are kept as one shared copy, including the live "Checkout payments failing" incident and the resolved sample. _Refs: Section 11._ _Done when: a refresh of a test screen loses nothing and all five people can be used in two-window tests._
- [ ] **M13-02** Confirm Module 02 is done (needed for Step 8): sign-in can end and return the person to the same place. _Refs: E20._ _Done when: an expired sign-in lands on the sign-in screen and can return to the previous incident._
- [ ] **M13-03** Confirm Module 03 is done (needed for Steps 3 and 7): each of two simultaneous edits can write its own timeline entry. _Refs: E8._ _Done when: two test edits produce two timeline entries._
- [ ] **M13-04** Decide how changes reach other windows (needs technology decision) and record it in the root CLAUDE.md "Technology decisions". Step 2 cannot start until it is recorded. _Refs: FR-11, PLAN section 2._ _Done when: the root CLAUDE.md has a dated entry for it._
- [ ] **M13-05** Decide how a send is made safe to repeat and where unsent text is kept on the person's own device (needs technology decision), and record it in the root CLAUDE.md. Steps 1 and 3 can be designed without it; building Step 3 retry and Step 8 needs it. _Refs: E4, E20, PLAN section 2._ _Done when: the root CLAUDE.md has a dated entry for it._
- [ ] **M13-06** Confirm the three SPEC open points. Default: live delay about 5 seconds; typed text need not survive a deliberate refresh; a different person signing in on the same device never sees the previous person's unsent text. _Refs: SPEC section 15, N13-6._ _Done when: each default is recorded or replaced by the user's choice._
- [ ] **M13-07** Confirm decision D11 (demo sign-in). Default: lowercase first name with the shared demo password "demo1234"; use it for every two-window test. _Refs: D11._ _Done when: two people can be signed in side by side in two windows with these details._
- [ ] **M13-08** Raise question: how does "Updated just now" on dashboard cards fit the phone layout? Default: keep it to one line and check with Module 14. _Refs: PLAN section 6._ _Done when: the question is under "Open points" in SPEC.md and raised with the Module 14 owner._

## B. Build tasks

### Step 1: One shared record that survives refresh

- [ ] **M13-09** Keep all incident data in one shared copy, with the order of events set by when the app receives each change and never by a device clock. _Refs: Section 4, rules 2 and 8._ _Done when: changes made from two devices with different clocks appear in the same order for both._
- [ ] **M13-10** Make a refresh return the same screen (same incident and section where possible) with all data present and sign-in still valid. _Refs: E41, Flow 7._ _Done when: refreshing an open incident shows all updates, notes, actions and the timeline._

### Step 2: First live slice: status on two windows

- [!] **M13-11** Show a status change on the incident header and timeline in another open window within the live delay target, without refresh. _Refs: FR-11, E9, Flow 1, rule 1._ _Done when: Arjun's change to Monitoring shows in Neha's window within about 5 seconds._ _Blocked by: M13-04._
- [!] **M13-12** Update the dashboard card in place when another person changes the incident, and move it from Active to Past when it is resolved. _Refs: FR-11, Flow 1 step 3._ _Done when: Neha's open dashboard moves the card to Past incidents without refresh._ _Blocked by: M13-04._

### Step 3: Safe sending (double-click and retry)

- [ ] **M13-13** Build the reusable send behaviour: the button shows "Sending..." and ignores repeated clicks. _Refs: E4, Flow 3, rule 5._ _Done when: a double-click on a test button creates one item._
- [!] **M13-14** Give each attempt a marker so a retry of something that already arrived creates nothing new, and apply the behaviour to Declare incident and Post update first. _Refs: E4, N13-3, rule 6._ _Done when: a retry after a "Not sent" that actually arrived leaves only one item._ _Blocked by: M13-05._

### Step 4: Not sent and connection bar

- [ ] **M13-15** On a failed send, show "Not sent. Your text is still here." with "Try again", keeping the text exactly as typed, including line breaks. _Refs: E21, Flow 5, rule 9._ _Done when: after a forced failure the text is intact and "Try again" sends once._
- [!] **M13-16** Add the calm connection bar ("Connection lost. Trying to reconnect.", "You may not be seeing the latest changes.", "Back online.") and catch up on return with nothing duplicated and the newest entry at the bottom. _Refs: E21, N13-1._ _Done when: after a cut and restore the screen shows the current record once._ _Blocked by: M13-11._

### Step 5: No stale buttons

- [!] **M13-17** Update controls after a live change to match the person's role and the current state; controls no longer valid disappear or show a reason. _Refs: E9, N13-4, rule 3._ _Done when: Meera's Update box changes as Arjun resolves the incident._ _Blocked by: M13-11._
- [!] **M13-18** Refuse a stale submit using the current state in plain words ("This incident was changed by [name], [x min ago]. Please check and try again."), keep the typed text, and make open confirmation panels re-check before accepting. _Refs: E9, N13-4, rule 4._ _Done when: a stale post is refused with the message and the text is still in the box._ _Blocked by: M13-17._

### Step 6: Live changes never disturb the person

- [!] **M13-19** Keep typed text, cursor and scroll position untouched when live changes arrive, and show "New entries below. Jump to latest." instead of moving the page. _Refs: N13-2, rule 11, Flow 1 step 4._ _Done when: Meera types while Arjun posts and nothing she typed moves._ _Blocked by: M13-11._
- [!] **M13-20** Show "Updated by [name], [time ago]." near the header when someone else's change affects what the person is looking at. _Refs: Flow 1 step 2, Section 7._ _Done when: Neha's window shows the line after Arjun's change._ _Blocked by: M13-11._

### Step 7: Simultaneous edits

- [ ] **M13-21** Make the last save win and write a separate timeline entry for each save, the later one ending "(replaced a change by [name] made at [time])". _Refs: E8, rule 7, Section 10._ _Done when: Priya and Arjun's simultaneous saves both appear on the timeline and the later text is shown._
- [ ] **M13-22** Show the earlier editor "[name] saved a change after you. Both changes are kept in the history." with no conflict dialog. _Refs: E8, Flow 4._ _Done when: the earlier editor's screen updates with that message and no dialog appears._

### Step 8: Sign-in ended

- [!] **M13-23** When sign-in has ended, go to sign-in with "Your sign-in has ended. Please sign in again." and keep unsent text on the person's own device. _Refs: E20, rule 10._ _Done when: Meera's typed update is still kept after being sent to the sign-in screen._ _Blocked by: M13-05, M13-02._
- [!] **M13-24** After the same person signs in, return to the same incident with the text back in its box; never show it to a different person. _Refs: E20, Flow 6._ _Done when: the text returns for Meera and does not show for another person signing in._ _Blocked by: M13-23._

### Step 9: Roll out to every module

- [ ] **M13-25** Make the reusable send behaviour, live-update signal, change notice and current-state refusal rule available to every module, and tick each module in the Rollout list below as it is built. _Refs: Section 11._ _Done when: every module owner can find and use all four behaviours._

### Step 10: Extras and the skill change signal

- [ ] **M13-26** Show "Updated just now" on dashboard cards changed in the last 10 seconds (Should), kept to one line. _Refs: Section 6, M13-08._ _Done when: a card changed by another person shows the text and loses it after 10 seconds._
- [ ] **M13-27** Publish the "incident changed" signal that the skill review panel uses. _Refs: SE6, Section 11._ _Done when: the signal fires on a test incident when another person posts an update._
- [!] **M13-28** Check the signal in a skill panel: open a draft, post an update elsewhere, and see the "Incident has changed since this was drafted" notice. _Refs: SE6._ _Done when: the notice appears in the panel._ _Blocked by: Module 15._

### Rollout

Tick each module as it adopts the behaviour. Each task is blocked until that module is built.

- [!] **M13-29** Rollout to Module 02 Sign-in: "sign-in ended" message and same-person text return. _Refs: E20, Step 8._ _Done when: Scenario 8 passes in Module 02's sign-in._ _Blocked by: M13-24._
- [!] **M13-30** Rollout to Module 03 Timeline: new entries live, "Jump to latest", both simultaneous edits logged. _Refs: E8, E9._ _Done when: two open windows show new entries live and both edits are on the timeline._ _Blocked by: M13-19, M13-21._
- [!] **M13-31** Rollout to Module 04 Dashboard: cards change, reorder and move to Past live; the empty state returns by itself. _Refs: FR-11._ _Done when: Scenario 2 passes and resolving the last active incident brings back the empty state._ _Blocked by: Module 04._
- [!] **M13-32** Rollout to Module 05 Declare: "Sending...", one incident only, "Not sent" keeps text. _Refs: E4, E21._ _Done when: Scenario 4 passes on the Declare form._ _Blocked by: Module 05._
- [!] **M13-33** Rollout to Module 06 Incident page: header, people and counts live; connection bar; controls follow state. _Refs: E9._ _Done when: another window's change to people shows live and the connection bar appears when cut._ _Blocked by: Module 06._
- [!] **M13-34** Rollout to Module 07 What's Broken: systems and impact live; simultaneous impact edits both logged. _Refs: E8._ _Done when: Scenario 7 passes on customer impact._ _Blocked by: Module 07._
- [!] **M13-35** Rollout to Module 08 Updates: one update on double-click; "Not sent"; a stale post after resolve is refused. _Refs: E4, E21, E9._ _Done when: Scenarios 5 and 10 pass on the Update box._ _Blocked by: Module 08._
- [!] **M13-36** Rollout to Module 09 Actions: one action on double-click; status changes and counts live. _Refs: E4._ _Done when: a double-clicked Add action creates one action and another window sees its status change live._ _Blocked by: Module 09._
- [!] **M13-37** Rollout to Module 10 Status and severity: no stale controls in other windows. _Refs: E9._ _Done when: Scenarios 1 and 9 pass._ _Blocked by: Module 10._
- [!] **M13-38** Rollout to Module 11 Resolve and reopen: one change for two Commanders; the panel re-checks before confirming. _Refs: E4, N13-4._ _Done when: two Commanders resolving together produce one change._ _Blocked by: Module 11._
- [!] **M13-39** Rollout to Module 12 Write-up: facts live; typed text never replaced; "Updated by" notice above the form. _Refs: Section 6, N13-2._ _Done when: facts update while Meera's typed text stays unchanged and the notice appears._ _Blocked by: Module 12._
- [!] **M13-40** Rollout to Module 15 Skills framework: the change signal shows in the review panel and nothing in the skill flow breaks live behaviour. _Refs: SE6, G7._ _Done when: the notice shows in the panel and live updates still work._ _Blocked by: Module 15._
- [!] **M13-41** Rollout to Module 16 Skills: Coordinate People. _Refs: SE6._ _Done when: its panel shows the change notice and live behaviour is unaffected._ _Blocked by: Module 16._
- [!] **M13-42** Rollout to Module 17 Skills: Understand What's Broken. _Refs: SE6._ _Done when: its panel shows the change notice and live behaviour is unaffected._ _Blocked by: Module 17._
- [!] **M13-43** Rollout to Module 18 Skills: Communicate Updates. _Refs: SE6._ _Done when: its panel shows the change notice and live behaviour is unaffected._ _Blocked by: Module 18._
- [!] **M13-44** Rollout to Module 19 Skills: Track Actions. _Refs: SE6._ _Done when: its panel shows the change notice and live behaviour is unaffected._ _Blocked by: Module 19._
- [!] **M13-45** Rollout to Module 20 Skills: Document What Happened. _Refs: SE6._ _Done when: its panel shows the change notice and live behaviour is unaffected._ _Blocked by: Module 20._

## C. Test tasks

### After Step 1

- [ ] **M13-46** Scenario 3: refresh an open incident. _Refs: E41._ _Done when: all updates, notes, actions and the timeline are still present._

### After Step 2

- [!] **M13-47** Scenario 1: with Arjun and Neha in two windows on "Checkout payments failing", change status to Monitoring. _Refs: FR-11, E9._ _Done when: Neha's window shows the new step and timeline entry without refresh._ _Blocked by: M13-11._
- [!] **M13-48** Scenario 2: with Neha's Dashboard open, have Arjun resolve the incident. _Refs: FR-11._ _Done when: the card moves to Past incidents without refresh._ _Blocked by: M13-12._

### After Step 3

- [ ] **M13-49** Scenario 4: Meera double-clicks "Declare incident". _Refs: E4._ _Done when: exactly one incident exists._
- [ ] **M13-50** Scenario 5: Meera double-clicks "Post update". _Refs: E4._ _Done when: exactly one update exists._

### After Step 4

- [ ] **M13-51** Scenario 6: cut the connection while Karan posts a note, then restore it. _Refs: E21._ _Done when: "Not sent. Your text is still here." shows, the text is intact, and "Try again" posts it once._

### After Step 5

- [!] **M13-52** Scenario 9: Neha (Viewer) stays on an incident while Arjun changes severity. _Refs: E9, permission, E32._ _Done when: she sees the change live and still sees no edit controls._ _Blocked by: M13-17._
- [!] **M13-53** Scenario 10: Meera has the Update box open as the incident resolves, then submits. _Refs: E9, N13-4._ _Done when: submit is refused with a clear message and her text is kept._ _Blocked by: M13-18._

### After Step 6

- [!] **M13-54** Scenario 11: Meera types while Arjun posts an update. _Refs: N13-2._ _Done when: her typed text and cursor are unchanged._ _Blocked by: M13-19._

### After Step 7

- [ ] **M13-55** Scenario 7: Priya and Arjun save different customer-impact text together. _Refs: E8._ _Done when: the later save shows and both appear on the timeline._

### After Step 8

- [!] **M13-56** Scenario 8: end Meera's sign-in with an update typed, then click "Post update" and sign in again. _Refs: E20._ _Done when: she reaches sign-in with the message and the text is back afterwards (and does not show for another person)._ _Blocked by: M13-24._

### After Steps 9 and 10

- [ ] **M13-57** Scenario 12: turn skills off and rerun the scenarios above. _Refs: G7._ _Done when: none of the results change._

## D. Wrap-up tasks

- [ ] **M13-58** Tick: Two windows side by side: a status change in one shows in the other without refresh. _Refs: Section 13._ _Done when: Scenario 1 has passed._
- [ ] **M13-59** Tick: Refresh keeps all data. _Refs: Section 13._ _Done when: Scenario 3 has passed._
- [ ] **M13-60** Tick: Double-clicking Declare or Post update creates one item. _Refs: Section 13._ _Done when: Scenarios 4 and 5 have passed._
- [ ] **M13-61** Tick: A forced failure while posting shows "Not sent" and keeps the text. _Refs: Section 13._ _Done when: Scenario 6 has passed._
- [ ] **M13-62** Tick: A sign-in that has ended returns to sign-in and keeps typed text where possible. _Refs: Section 13._ _Done when: Scenario 8 has passed._
- [ ] **M13-63** Tick: Simultaneous edits to the same item log both changes. _Refs: Section 13._ _Done when: Scenario 7 has passed._
- [ ] **M13-64** Tick: No stale buttons after a status or severity change by another person. _Refs: Section 13._ _Done when: Scenarios 9 and 10 have passed._
- [ ] **M13-65** Hand-off check: a reusable "send safely" behaviour is available (Sending..., repeat-proof, retry without duplicates, Not sent with text kept). _Refs: PLAN section 4._ _Done when: at least two different modules' forms use it._
- [ ] **M13-66** Hand-off check: a live-update signal each screen subscribes to, and a "what changed, by whom" notice, are available. _Refs: PLAN section 4._ _Done when: the dashboard and incident page both use them._
- [ ] **M13-67** Hand-off check: the "incident changed" signal for Module 15 (SE6) is available. _Refs: PLAN section 4._ _Done when: Module 15 can subscribe to it._
- [ ] **M13-68** Hand-off check: refusals always use the current state of the incident. _Refs: PLAN section 4._ _Done when: a stale action by each role is refused using the current state._
- [ ] **M13-69** Hand-off check: unsent-text keeping for sign-in ended is available to Module 02. _Refs: PLAN section 4._ _Done when: Module 02 returns the same person's text after sign-in._
- [ ] **M13-70** Record new questions under SPEC "Open points" and confirm the Rollout list is fully ticked. _Refs: SPEC section 15, Step 9._ _Done when: every question is listed with its answer or default and every Rollout task is ticked._
- [ ] **M13-71** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: modules/README.md._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 8 |
| B. Build tasks (including 17 Rollout tasks) | 37 |
| C. Test tasks | 12 |
| D. Wrap-up tasks | 14 |
| **Total** | **71** |

**Blocked / waiting:**
- M13-11, M13-12 (and the tasks after them) wait for the technology decision M13-04.
- M13-14 and M13-23 wait for the technology decision M13-05.
- M13-28 waits for Module 15.
- Rollout tasks M13-29 to M13-45 each wait for their module (or the named step task). Because of this, M13-70 and M13-71 can only finish when every module in the build order has been built.

**Notes:** The list runs above the usual size because the Rollout has one task per module (17) and the SPEC fixes 12 scenarios and 7 "Done when" items. Defaults used unless the user decides: SPEC open-point defaults, D11. Build Steps 1 to 3 before Modules 04 and 05 so they start with it in place. Cut line (PLAN section 7): drop "Updated just now", then same-person two windows, "Jump to latest" polish, sign-in text return, long-gap catch-up detail.
