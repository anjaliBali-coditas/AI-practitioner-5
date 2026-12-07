# Spec: Module 11, Resolve & Reopen

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 5 |
| **Priority** | Must (reopen is Should) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Close an incident safely, and reopen it if it comes back, keeping one continuous story. Resolving warns about urgent work still open but never blocks. Reopening returns the same incident to Investigating instead of creating a new one.

## 2. Requirements covered
- FR-41 to FR-44 (Sections 5.6 and 5.7); FR-43 is the prompt to start the write-up.
- E22, E23, E24, E25, E26, E29 (Section 7.3).
- A7 (resolved incidents are read-only except the write-up and follow-ups), A1 (any Commander account may resolve or reopen), A6.
- Permissions rows in Section 3.3: "Change incident status" and "Reopen a resolved incident".

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See Resolved incidents, duration, reopen count, timeline | Yes | Yes | Yes | |
| Resolve an incident (move to Resolved) | Yes | No | No | Any Commander account, not only the one assigned to this incident (A1). Refused if attempted by others. |
| Confirm "Resolve anyway" when urgent actions are open | Yes | No | No | |
| Reopen a Resolved incident | Yes | No | No | |
| Change status or severity of a Resolved incident without reopening | No | No | No | Locked for everyone, including Commanders (E26). |
| Add or edit write-up content on a Resolved incident | Yes | Yes | No | Detail in Module 12. |
| Create or update Follow-up actions on a Resolved incident | Yes | Yes | No | Detail in Module 09. |
| Use "Draft resolution announcement" (SK11) | Yes | Yes | No | Offered by Module 18; never posts by itself. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Resolve reason / note | No | Up to 300 characters (proposed) | Commander | Same optional reason line as other status changes (FR-39). |
| Resolved time | Automatic | Set when resolved | Nobody | Cleared from the header while reopened; earlier resolved times stay on the timeline. |
| Duration | Automatic | Shown as "45 min", "2 h 10 min", "1 d 3 h" (proposed) | Nobody | From first declared time to the most recent resolved time (see Open points). |
| Open incident actions at resolve | Automatic | List of title, owner, priority | Nobody | Frozen at the moment of resolving; used by the write-up (E22). Withdrawn actions do not count (proposed). |
| Open follow-ups | Automatic | Not counted | Nobody | Never trigger a warning (E23). |
| Updates posted so far | Automatic | Count from Module 08 | Nobody | Zero triggers the final-update prompt (E24). Withdrawn updates do not count (proposed). |
| Reopen reason | Yes | Up to 300 characters (proposed) | Commander | FR-44 says "with a reason"; required (proposed). |
| Times reopened | Automatic | Starts at 0 | Nobody | Shown as "reopened N times". |
| Reopened by / time | Automatic | | Nobody | Written to the timeline. |

## 5. User flows
**Flow A: Resolve with nothing to warn about**
1. Commander opens the incident page and chooses "Resolved" in the status control.
2. The status change panel (Module 10) shows the optional reason line and a "Resolve incident" button.
3. Commander clicks "Resolve incident". The app checks open incident actions and updates posted; neither needs attention.
4. The incident moves to Resolved. Resolved time and duration are recorded, a timeline entry is added, and the incident moves from Active to Past incidents on every open dashboard.
5. The write-up prompt appears (Flow C). "Draft resolution announcement" is offered beside it (Module 18).

**Flow B: Resolve with open incident actions (E22)**
1. Steps 1 to 3 as above. At least one Incident action is To do or In progress.
2. The panel shows "N urgent actions are still open: Resolve anyway?" with the list (title, owner, priority) and two buttons: "Resolve anyway" and "Go back".
3. Commander clicks "Resolve anyway". Incident resolves as in Flow A. The open actions stay open and are recorded on the timeline and flagged in the write-up.
4. Alternative: Commander clicks "Go back". Nothing changes.
5. Alternative: the number of open actions changed while the panel was open. The panel updates the number and asks again; it never confirms on an old number.

**Flow B2: Resolve with no updates ever posted (E24)**
1. Panel also shows "No update has been posted. Add a final update?" with a button "Add final update".
2. "Add final update" closes the panel without resolving and moves focus to the update box. The Commander (or a Responder) posts, then resolves again.
3. "Resolve anyway" proceeds without an update. Both notices can show together.

**Flow C: Prompt to write the write-up (FR-43)**
1. Right after resolving, a banner appears: "Incident resolved. Next step: complete the write-up." with "Start write-up" and "Later".
2. "Start write-up" opens the Write-up screen (Module 12). "Later" dismisses the pop-up banner only; a quiet line "Write-up not yet completed" stays on the incident page for everyone until the write-up is Final.
3. Other people viewing the incident see the resolved state and the quiet line live (Module 13).

**Flow D: Reopen (FR-44, E25)**
1. Commander opens a Resolved incident and clicks "Reopen incident".
2. A confirmation panel asks "Reopen this incident?" with a required "Reason" box and buttons "Reopen incident" and "Cancel".
3. Commander enters a reason and confirms. Status returns to Investigating; reopen count goes up by one; the timeline records resolved, then reopened, with the reason; the incident returns to Active incidents. Severity and declared time are unchanged.
4. Failure: reason empty. Message "Please add a reason for reopening." Nothing happens.
5. Failure: someone else already reopened it. Panel says "This incident was already reopened by [name]." and closes.

**Flow E: Someone else tries to change a Resolved incident (E26)**
1. Responder opens the Resolved incident. No status, severity, people-change or "Post update" controls appear; the write-up and follow-up controls do.
2. If a Responder reaches a locked action by another route (old window, direct link), it is refused with "This incident is resolved. Ask a Commander to reopen it."
3. A Responder tries to resolve or reopen by any route: refused with "Only a Commander can do this."

## 6. Screens and content
**Resolve panel (opens from the status control on the incident page)**, top to bottom: title "Resolve this incident?"; incident title with severity badge and "Running for [time]"; notice blocks (only those that apply): open urgent actions list, no-update notice, quick-resolution hint; optional reason box with counter; buttons. On a phone it is full width, buttons stacked with the main button first, and the actions list is a single column of cards.

**Resolved incident page**, header: severity badge, status step indicator with all four steps shown as passed, "Resolved at [exact time] (x min ago)", "Duration: [d]", "Reopened N times" (only when N is 1 or more), commander. Below the header a line: "This incident is resolved. Status and severity are locked unless it is reopened." Commander sees the "Reopen incident" button; Responder and Viewer do not. The write-up banner or quiet line sits above the sections. Open incident actions that were open at resolve show a "Open when resolved" marker in the Actions section.

**Reopened incident**: back in Active incidents with the Investigating step highlighted and a line "Reopened by [name], [time ago]. Reopened N times."

**Past incidents list (Module 04)** shows duration and, when it applies, "reopened N times".

**Empty or error states**: connection trouble during resolve or reopen shows "Not sent" and keeps the reason text (Module 13).

## 7. Wording
| Place | Text |
|---|---|
| Button, resolve | "Resolve incident" |
| Warning (verbatim, Section 5.6) | "N urgent actions are still open: Resolve anyway?" For one action: "1 urgent action is still open: Resolve anyway?" (singular proposed) |
| Warning buttons | "Resolve anyway" · "Go back" |
| No-update prompt (verbatim, Section 7.3) | "No update has been posted. Add a final update?" |
| No-update buttons | "Add final update" (proposed) |
| Quick-resolution hint (proposed) | "This was resolved quickly. If it was a false alarm, you can say so in the write-up summary." |
| Write-up prompt (proposed) | "Incident resolved. Next step: complete the write-up." · "Start write-up" · "Later" |
| Quiet line (proposed) | "Write-up not yet completed" |
| Reopen button and panel (proposed) | "Reopen incident" · "Reopen this incident?" · "Reason" · "Cancel" |
| Reopen reason missing (proposed) | "Please add a reason for reopening." |
| Locked notice (proposed) | "This incident is resolved. Status and severity are locked unless it is reopened." |
| Refusals (proposed) | "Only a Commander can do this." · "This incident is resolved. Ask a Commander to reopen it." |
| Open marker (proposed) | "Open when resolved" |

## 8. Business rules
1. Only Commander accounts can resolve or reopen; the action is refused for others even if the control is reached some other way.
2. Resolving counts Incident actions whose status is To do or In progress. If the count is 1 or more, the warning shows with that count.
3. Follow-ups, Done actions and withdrawn actions never count and never trigger a warning (E23).
4. The warning can always be confirmed; resolving is never blocked by open actions.
5. After a confirmed resolve, open incident actions stay open, keep their owners, and are listed in the timeline entry and flagged in the write-up.
6. If zero updates were ever posted, the final-update prompt shows; the Commander can still resolve without one (E24).
7. On resolving, resolved time and duration are recorded automatically; nobody types them.
8. A very quick resolve (under 10 minutes, proposed) is allowed and shows the false-alarm hint only. There is no special status (E29).
9. While Resolved, status, severity, role assignments, affected systems, customer impact, updates, notes and incident actions cannot be added or changed by anyone. Only the write-up and Follow-up actions can (A7, E26).
10. Reopening sets status to Investigating, keeps severity, increases the reopen count by one, and requires a reason.
11. A reopened incident is the same incident: same timeline, same write-up, same declared time (E25).
12. The count of open actions is checked again at the moment of confirming, not only when the panel opened.
13. Resolving or reopening twice in a row (double-click, two Commanders) produces one change and one timeline entry (Module 13, E4).
14. The write-up prompt appears only to people who can edit the write-up; everyone sees the quiet "not yet completed" line.
15. No skill resolves, reopens or confirms anything for the Commander (G1).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E22 | Resolve with incident actions open | Warning plus confirm; actions stay open; flagged in write-up | Must |
| E23 | Resolve with only follow-ups open | No warning; follow-ups stay visible and open | Must |
| E24 | Resolve with no updates ever | Allowed, with "Add a final update?" prompt | Should |
| E25 | Incident recurs | Commander reopens; timeline shows resolved then reopened; one story | Should |
| E26 | Resolved incident changed by someone | Only write-up and follow-ups editable; status and severity locked | Must |
| E29 | Resolved within minutes (false alarm) | Allowed; hint points to the write-up summary | Should |
| N11-1 | Two Commanders click Resolve together | First one wins; second sees "This incident was already resolved by [name]."; one timeline entry (new, please confirm) | Must |
| N11-2 | An action is added or completed while the resolve panel is open | Panel refreshes its count before accepting confirmation (new, please confirm) | Should |
| N11-3 | Incident reopened after write-up is Final | Write-up stays; a note "Incident reopened since this write-up was finalised" shows on it (new, please confirm) | Should |
| N11-4 | Incident has no assigned Commander when resolved | Allowed; any Commander account can resolve (A1) (new, please confirm) | Should |
| N11-5 | Open incident action of a Resolved incident needs completing | Cannot be changed until reopened; see Open points (new, please confirm) | Should |
| N11-6 | Reopened several times | Count reads "reopened 3 times"; every resolve and reopen is on the timeline (new, please confirm) | Should |
| N11-7 | Connection lost while resolving | "Not sent"; incident stays unresolved; reason text kept (Module 13) | Should |

## 10. Timeline entries this module writes
These replace the general status-change entry for these two moves.
- Resolved cleanly: "Resolved by [name]. Duration: [duration]." plus "Reason: [text]" when given.
- Resolved with open actions: "Resolved by [name] with [N] urgent action(s) still open: [title], [title]. Duration: [duration]."
- Resolved without any update: "Resolved by [name]. No update had been posted. Duration: [duration]."
- Reopened: "Reopened by [name]: [reason]. Reopened [N] time(s)."
All wording proposed.

## 11. Connections to other modules
- **Needs:** Module 10 (status control and the order of steps; it hands "Resolved" to this module); Module 09 (action types and statuses, to count open Incident actions); Module 08 (update count, update box); Module 03 (timeline entries, duration times); Module 13 (live updating and double-submit protection).
- **Gives:** Module 04 (Active and Past placement, duration, reopen count); Module 12 (resolved time, duration, reopen count, frozen list of open actions, write-up prompt); Module 18 (SK11 entry point at the resolve step); Module 16/20 (resolved state for SE16).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-11-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. Given the live "Checkout payments failing" incident has one incident action In progress, when Arjun (Commander) resolves it, then the warning "1 urgent action is still open: Resolve anyway?" shows; after "Resolve anyway" the status is Resolved, duration is recorded, and the action is still In progress. (FR-41, FR-42, E22)
2. Given only the follow-up is open, when Arjun resolves, then no warning shows. (FR-41, E23)
3. Given an incident with no posted updates, when a Commander resolves, then "No update has been posted. Add a final update?" shows and "Resolve anyway" still works. (E24)
4. Given a Resolved incident, when Meera (Responder) looks for status or severity controls, then none appear; when she attempts the change another way, it is refused. (E26, FR-4, permission)
5. Given Meera tries to resolve or reopen through a direct link, then she is refused with "Only a Commander can do this." (permission, FR-38)
6. Given Neha (Viewer) opens a Resolved incident, then she sees duration and reopen count but no Reopen, Resolve or write-up edit controls. (permission, E32)
7. Given the sample resolved incident "Search results slow for some users", when Priya clicks "Reopen incident" and gives a reason, then status is Investigating, the timeline shows resolved then reopened with the reason, and the header reads "Reopened 1 time". (FR-44, E25)
8. Given the reopen reason is empty, when Priya confirms, then "Please add a reason for reopening." shows and nothing changes. (FR-44)
9. Given Priya and Arjun both click Resolve at once, then one resolve happens and the other sees it was already resolved. (E4, E9)
10. Given an incident resolved after 6 minutes, then it resolves normally and the false-alarm hint shows. (E29)
11. Given Meera resolves nothing but adds a follow-up on a Resolved incident, then it is accepted. (A7, E26)
12. Given a Commander resolves, then the write-up prompt appears and Neha's open dashboard moves the card to Past incidents without refresh. (FR-43, FR-11)
13. Given the skills are unavailable, then resolve and reopen behave identically. (G7)

## 13. Done when
- [ ] Resolving with an open Incident action warns; confirming resolves and records duration.
- [ ] Only follow-ups open: no warning.
- [ ] After resolving, status/severity cannot be changed by a Responder.
- [ ] Commander reopens; incident is Investigating again, timeline shows reason and reopen count.
- [ ] No-update prompt shows and can be bypassed.
- [ ] Open incident actions at resolve are flagged for the write-up.
- [ ] The write-up prompt appears after resolving.
- [ ] Viewer and Responder cannot resolve or reopen, by any route.

## 14. Not part of this module
- Blocking resolve until all actions are done (rejected in planning).
- Merging duplicate incidents (E30, deferred).
- The status step control and severity changes (Module 10); the write-up itself (Module 12); writing the announcement text (Module 18).

## 15. Assumptions and Open points
**Assumptions:** A1, A6, A7 as in Section 15 of the requirements. A9 (updates are prompted, not forced) applies to the final-update prompt.

**Open points**
None yet.
- Should duration include time spent Resolved between a resolve and a reopen, or only active time? (Proposed: first declared to latest resolved, counting everything between.)
- Must the reopen reason be required? (Proposed: yes.)
- May an open incident action of a Resolved incident be marked Done without reopening? (Proposed: no, to keep A7; it stays flagged.)
- May a wrong note or update on a Resolved incident be withdrawn without reopening (E15)? (Proposed: no, reopen first.)
- Is 10 minutes the right threshold for the false-alarm hint?
