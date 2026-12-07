# Spec: Module 13, Live Shared Record & Reliability

| | |
|---|---|
| **Group** | Cross-cutting |
| **Build phase** (Section 13) | 2-8 |
| **Priority** | Must (some Should) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Make the app behave as one shared, trustworthy record: everyone sees the same thing, changes appear live without a refresh, and nothing a person typed is silently lost. This module has no screen of its own; it shapes how every other screen behaves.

## 2. Requirements covered
- FR-11 (dashboard reflects other people's changes live).
- E4, E8, E9 (Section 7.1 and 7.2), E20, E21, E41 (Sections 7.2 and 7.5).
- Section 2, "Trustworthy record" and "Used under stress" constraints.
- Section 14 demo step 9 (two windows side by side) and step 14 (refresh keeps everything).
- Module-level rule: every other module's spec must call out where it depends on this one.

## 3. Who can do what
This module is not role-specific. It never gives anyone a permission they do not already have.
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See changes appear live on Dashboard and Incident page | Yes | Yes | Yes | Viewers see exactly what others see. |
| See the connection notice | Yes | Yes | Yes | |
| Retry something marked "Not sent" | Yes | Yes | No | Only people who can post or save in the first place; Viewers have no such forms. |
| Get back typed text after sign-in again | Yes | Yes | No | Same reason. |
| Have a forbidden action refused after someone else changed the incident | Yes | Yes | Yes | The refusal always uses the current state of the incident. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Shared record of each incident | Always | One copy for everyone | By role, per Section 3.3 | Everything stored; nothing lost on refresh (E41). |
| Order of events | Automatic | Set by the moment the app receives each change; ties settled the same way for everyone | Nobody | Timeline order never differs between people (Module 03). |
| Unsent text | Automatic | Kept for each box until it is sent, or for the person's own device only | The person who typed it | Used by E20 and E21. |
| Connection state | Automatic | Connected / Reconnecting / Not connected | Nobody | Drives the notice described below. |
| Change notice | Automatic | Short line naming who changed what | Nobody | Shown when a change by someone else affects what a person is looking at. |
| Live delay target | Automatic | Changes appear within about 5 seconds (proposed) | Nobody | |

## 5. User flows
**Flow 1: Live changes (FR-11, E9)**
1. Arjun (Commander) changes the status of "Checkout payments failing" from Identified to Monitoring.
2. Neha (Viewer) has the same incident open in another window. Within about 5 seconds her status step indicator, timeline and any affected buttons change without a refresh, and a line "Updated by Arjun Mehta, just now" appears near the header.
3. If Neha was on the Dashboard instead, the card updates in place; if the change moves its order (severity or recency), it moves; if it resolves, it moves from Active to Past incidents.
4. Reading position is not jumped by live changes. New timeline entries show a "New entries below. Jump to latest" link rather than moving the page.

**Flow 2: No stale buttons (E9)**
1. Meera (Responder) has a form open to act on something Arjun has just changed (for example, posting an update on an incident that has just been resolved).
2. Her controls refresh. Controls no longer valid disappear or become unavailable with a reason.
3. If she submits before the screen caught up, the action is refused using the current state, with a plain message ("This incident was resolved by Arjun Mehta, just now."), and the text she typed stays.
4. A confirmation panel open during a change (e.g. Resolve) re-checks before accepting (see Module 11).

**Flow 3: Double submit (E4)**
1. Person clicks "Declare incident", "Post update" or any create button twice quickly.
2. After the first click the button shows "Sending..." and is inactive; further clicks are ignored.
3. Exactly one item exists afterwards. A retry after "Not sent" also never creates a duplicate if the first attempt actually arrived.

**Flow 4: Simultaneous edits (E8)**
1. Priya and Arjun edit the same field (for example the incident's customer impact) at nearly the same time.
2. Both saves are accepted in the order received; the later save is what everyone sees (last save wins).
3. Each save writes its own timeline entry; the later entry also notes what it replaced. The earlier editor's screen updates and shows "Updated by [name]. Your change is kept in the history."
4. No conflict dialog is shown.

**Flow 5: Poor connection while posting (E21)**
1. Karan clicks "Post update". The connection fails.
2. Under the box: "Not sent. Your text is still here." with a button "Try again". The typed text stays.
3. "Try again" sends once. Success clears the box and shows the update as normal.
4. While not connected, a calm bar shows "Connection lost. Trying to reconnect." and the screen shows what was last seen with "You may not be seeing the latest changes". On return: "Back online" and the screen catches up.

**Flow 6: Sign-in expired (E20)**
1. Person clicks a button after sign-in has expired.
2. App goes to the sign-in screen with "Your sign-in has ended. Please sign in again." Anything typed in the incident boxes was kept on this device.
3. After the same person signs in, they return to the same incident and the text is back in its box. If a different person signs in, the text is not shown to them (proposed).

**Flow 7: Page refresh (E41)**
1. Person refreshes at any time. They return to the same screen (and the same incident and section where possible) with all data present; their sign-in is still valid.

## 6. Screens and content
There is no screen of its own. What people experience:
- **Sign-in:** the "sign-in ended" message above (E20). Nothing else changes.
- **Dashboard:** cards appear, change, reorder, move between Active and Past, and show Commander, latest update and "Update overdue" markers without refresh. A small "Updated just now" text appears on a card that changed in the last 10 seconds (proposed). The empty state returns by itself if the last active incident resolves.
- **Declare form:** the submit button shows "Sending..." and ignores repeated clicks. A failed send shows "Not sent. Your text is still here." with "Try again".
- **Incident page:** header, people, systems, updates, notes, actions counts, timeline and write-up facts update live; the "Updated by [name]" line shows; the live connection bar sits at the top of the page. Controls follow the current state. Phone: the connection bar and notices are full width, one line, above the header.
- **Write-up:** facts update live while the form text a person is typing is never replaced; if someone else saves meanwhile, a notice "Updated by [name]" appears above the form and the person's own typed text is kept.
- **Skill review panel:** shows the Module 15 "Incident has changed since this was drafted" notice from this module's change signal (SE6).
- **Error and empty states:** "Not sent" and "Connection lost" are the only new states; both are calm and offer one clear next step.

## 7. Wording
| Place | Text |
|---|---|
| Failed send | "Not sent. Your text is still here." (E21: "Not sent" given) · button "Try again" (proposed) |
| In progress | "Sending..." (proposed) |
| Connection lost | "Connection lost. Trying to reconnect." (proposed) |
| Stale warning | "You may not be seeing the latest changes." (proposed) |
| Reconnected | "Back online." (proposed) |
| Sign-in ended | "Your sign-in has ended. Please sign in again." (proposed) |
| Changed by someone else | "Updated by [name], [x min ago]." (proposed) |
| Late refusal | "This incident was changed by [name], [x min ago]. Please check and try again." (proposed) |
| Own edit replaced | "[name] saved a change after you. Both changes are kept in the history." (proposed) |
| Jump link | "New entries below. Jump to latest." (proposed) |

## 8. Business rules
1. A change saved by one person is visible to every other signed-in person within about 5 seconds, without a manual refresh, on the Dashboard and the Incident page (FR-11).
2. A refresh or reopening the app never loses saved data (E41).
3. A control is shown only if the action is valid for the current state and role; after a live change, controls are updated within the same delay.
4. If a stale action is submitted anyway, it is refused against the current state, with a plain message, and typed text is kept.
5. One click or key press on a create or save control creates at most one item or change, however many times it is repeated (E4).
6. Retrying a "Not sent" item never produces a duplicate.
7. Two near-simultaneous edits to the same item: the later save wins, and both saves appear as separate timeline entries (E8).
8. The timeline order of events is the same for everyone and is never rearranged by time zones or clock differences on a person's device.
9. A failed send always shows "Not sent" and keeps the typed text exactly as typed, including line breaks.
10. When sign-in has ended, no typed text is discarded; it returns after the same person signs in again, where possible.
11. Live changes never move what a person is typing or reading.
12. Live updates never reveal anything a person's role cannot already see.
13. None of this depends on any skill (G7).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E4 | Double-click on submit | One item created | Must |
| E8 | Simultaneous edits | Last save wins; both logged | Must |
| E9 | Viewing while someone else changes status or severity | Screen updates; no stale buttons | Must |
| E20 | Sign-in ended | Return to sign-in; text kept where possible | Should |
| E21 | Poor connection | "Not sent"; text kept | Should |
| E41 | Page refreshed | Everything still there | Must |
| N13-1 | Connection returns after a long gap | Screen catches up to the current record, newest at the bottom of the timeline, nothing duplicated (new, please confirm) | Should |
| N13-2 | Person is typing when a live change arrives | Typed text, cursor and scroll position are untouched (new, please confirm) | Must |
| N13-3 | Retry after a "Not sent" that actually arrived | Only one item exists (new, please confirm) | Must |
| N13-4 | Incident resolved or reopened while someone has a form open | Form shows the new state; submit is refused with message if no longer valid; text kept (new, please confirm) | Must |
| N13-5 | Two windows signed in as the same person | Both stay current (new, please confirm) | Could |
| N13-6 | Text typed, then person refreshes on purpose | Not promised to be kept; only "Not sent" and "sign-in ended" cases are guaranteed (new, please confirm) | Could |

## 10. Timeline entries this module writes
None of its own. It requires that each of two simultaneous edits writes its own entry in the owning module's wording, and adds a short suffix to the later one: "(replaced a change by [name] made at [time])" (proposed).

## 11. Connections to other modules
- **Needs:** Module 01 (the stored sample data and people).
- **Gives:** live updating to Module 04 (Dashboard) and the Incident page (Modules 06 to 12); reliability behaviour for every form in Modules 05, 07, 08, 09, 10, 11, 12; the "incident changed" signal for Module 15 (SE6). Module 10 and Module 11 rely on it for no stale buttons.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-13-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. Given Arjun and Neha have "Checkout payments failing" open in two windows, when Arjun changes status to Monitoring, then Neha's window shows the new step and a timeline entry without refresh. (FR-11, E9)
2. Given the Dashboard is open for Neha, when Arjun resolves the incident, then its card moves to Past incidents without refresh. (FR-11)
3. Given an incident is open, when the page is refreshed, then all updates, notes, actions and the timeline are still present. (E41)
4. Given Meera double-clicks "Declare incident", then exactly one incident exists. (E4)
5. Given Meera double-clicks "Post update", then exactly one update exists. (E4)
6. Given the connection is cut while Karan posts a note, then "Not sent. Your text is still here." shows, the text is intact, and "Try again" posts it once. (E21)
7. Given Priya and Arjun save different customer-impact text together, then the later save shows, both appear on the timeline. (E8)
8. Given sign-in has ended while Meera has an update typed, when she clicks "Post update", then she reaches sign-in with the message, and after signing in again the text is back. (E20)
9. Given Neha (Viewer) is on an incident while Arjun changes severity, then she sees the change live and still sees no edit controls. (E9, permission, E32)
10. Given Meera has the Update box open as the incident resolves, then submit is refused with a clear message and her text is kept. (E9, N13-4)
11. Given Meera is typing while Arjun posts an update, then her typed text and cursor are unchanged. (N13-2)
12. Given skills are unavailable, then none of the above changes. (G7)

## 13. Done when
- [ ] Two windows side by side: a status change in one shows in the other without refresh.
- [ ] Refresh keeps all data.
- [ ] Double-clicking Declare or Post update creates one item.
- [ ] A forced failure while posting shows "Not sent" and keeps the text.
- [ ] A sign-in that has ended returns to sign-in and keeps typed text where possible.
- [ ] Simultaneous edits to the same item log both changes.
- [ ] No stale buttons after a status or severity change by another person.

## 14. Not part of this module
- Offline mode (working with no connection at all).
- Conflict-resolution dialogs.
- Notifications outside the app.

## 15. Assumptions and Open points
**Assumptions:** None specific. A10 (local time per viewer) is handled in Modules 03 and 14; this module only guarantees the true order.

**Open points**
None yet.
- Is "about 5 seconds" the right live delay target?
- Should typed text also survive a deliberate refresh? (Proposed: not required; only for "Not sent" and sign-in ended.)
- Should a different person signing in on the same device ever see the previous person's unsent text? (Proposed: never.)
