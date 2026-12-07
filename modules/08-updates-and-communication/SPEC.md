# Spec: Module 08, Updates & Communication

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 4 |
| **Priority** | Must (overdue marker is Should) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Keep everyone informed with clear, timestamped updates written for people following along, and make each one trivially easy to copy into chat or email. The app sends nothing itself; copying is the only way a message leaves it.

## 2. Requirements covered
- FR-25, FR-26, FR-27, FR-28 (Should), FR-29
- E16, E17 (Should), E21 (Should), E40 (Could)
- No-real-notifications constraint (Section 2), A9, A17
- Skill entry points only (built elsewhere): Draft update (SK09), Update check (SK10), Update reminder (SK12)

## 3. Who can do what

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See updates and the "next update due" time | Yes | Yes | Yes | |
| Post an update | Yes | Yes | No | |
| Edit an update | Yes | Yes | No | Any Commander or Responder (proposed). Logged. |
| Withdraw an update | Yes | Yes | No | Needs confirmation. |
| Set or change "next update due by" | Yes | Yes | No | Proposed. |
| Use "Copy update" | Yes | Yes | Yes | Section 3.3. |
| See the "Update overdue" marker | Yes | Yes | Yes | |
| Receive the "add a short update?" prompt after a status or severity change | Yes | No | No | Only Commanders change status or severity, so only they see it. |
| Use assistant buttons (Draft update, Update check, reminder) | Yes | Yes | No | Built in Module 18. |

Hidden controls are also refused if attempted. After the incident is Resolved, posting and editing are locked (A7).

## 4. Information used

| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Update text | Yes | 1-2000 characters (proposed), counter shown | Commander, Responder | Free text. Whitespace-only is not accepted. |
| Author, posted time | Yes | Set automatically | Nobody | Time shown as "x min ago" with exact time and zone on hover or tap. |
| Status at posting | Yes | Snapshot taken at posting | Nobody | Never changes later, even after edits. |
| Severity at posting | Yes | Snapshot taken at posting | Nobody | Same. |
| Next update due by | No | A time, shown in the viewer's local time; none by default | Commander, Responder | Belongs to the incident (Section 6). See rule 9. |
| Assistant-drafted tag | No | Set when the text came from an assistant draft and was accepted | System | Author is still the person (G3). |
| Edit history, withdrawn by, time, optional reason | - | Reason up to 200 characters (proposed) | Commander, Responder | Original text always viewable. |

## 5. User flows

**Flow A: Post an update**
1. Meera (Responder) opens Updates and types in the box (placeholder "What should people following along know?").
2. Optionally she sets "Next update due by" using quick choices "In 15 min", "In 30 min", "In 1 hour" or a chosen time.
3. She presses "Post update". It appears at the top with her name, time, and the status and severity at that moment (for example "SEV1 · Critical · Identified"). The timeline logs it.
4. Alternative: empty text -> "Please write something first." Nothing is posted.
5. Failure (E21): the connection fails -> "Not sent. Your text is still here." The text stays in the box; she presses "Post update" again.
6. Double-click on "Post update" creates one update.

**Flow B: Copy an update (E16, all roles)**
1. Anyone (including Neha, Viewer) presses "Copy update" on an update.
2. The app places a ready-to-paste message on their clipboard and says "Copied. Ready to paste." The layout is (FR-27):
   > 🔴 **[SEV1] Checkout payments failing: Identified**
   > Update (14:32 IST): [update text]. Next update by 15:00.
   > Affected: Payments, Database/Storage. Commander: Priya.
3. If the update has no due time: "Next update time not set." replaces the "Next update by" sentence (proposed).
4. Alternative: copying is not possible -> the message is shown in a box to select and copy manually, with "Press Ctrl+C to copy" (proposed).

**Flow C: Prompt after a status or severity change (FR-29)**
1. Arjun changes status or severity (Module 10). A prompt appears: "Status is now Monitoring. Add a short update?" with a text box.
2. He presses "Post update" to post, or "Skip" to carry on. Skipping never blocks anything and the prompt does not return (A9).

**Flow D: Set or clear "next update due" (FR-28)**
1. Meera presses "Set next update time", picks a time, presses "Save". The time shows beside the update box.
2. Setting a time already in the past is allowed and immediately shows "Update overdue".
3. "Clear" removes the time.

**Flow E: Edit an update**
1. Karan presses "Edit" on an update, fixes the text, presses "Save". It shows "edited by Karan at [time]" and "Show original". Status and severity shown stay as at posting.

**Flow F: Withdraw an update (E15)**
1. Meera presses "Withdraw". A confirmation asks "Withdraw this update? It will stay visible, struck through." She confirms. It is struck through with who and when; the original remains viewable; "Copy update" is disabled on it.

## 6. Screens and content
Updates section, top to bottom:
1. Heading "Updates" with the sub-line "Messages for people following along. Use notes in What's broken for internal findings."
2. Update box (Commander and Responder only): text area with counter, the reminder "Don't paste passwords or customer personal data", "Next update due by" choices, "Post update", plus assistant buttons "Draft update", "Check update" (Module 18; absent if unavailable).
3. "Next update due" line: "Next update due by 15:00" or "No next update time set", with "Set next update time". When passed: "Update overdue" in a warning style with an icon and text (not colour alone), for example "Update overdue by 12 min".
4. Updates list, newest first. Each: author, "x min ago" (exact time on hover or tap), status and severity chip as at posting, text, "next update by" time if any, "assistant-drafted" tag where relevant, "edited by..." if changed, "Copy update" (everyone), "Edit" and "Withdraw" (Commander and Responder).
5. The "Update overdue" marker also appears on the Dashboard card (Module 04) and the incident header (Module 06).

**Empty state:** "No updates yet." Viewer sees it without the box.
**Resolved:** box and edit controls replaced by "This incident is resolved. Updates are closed. You can still copy any update." (proposed)
**Phone-size screen:** single column; the update box is full width with a large "Post update" button; "Copy update" is a full-width tap target on each update; chips wrap; nothing scrolls sideways.

## 7. Wording

| Place | Text |
|---|---|
| Buttons | Post update · Copy update · Edit · Save · Withdraw · Show original · Set next update time · Save · Clear · Skip |
| Copy header (verbatim layout) | 🔴 **[SEV1] Title: Status** / Update (HH:MM): text. Next update by HH:MM. / Affected: systems. Commander: name. |
| Severity markers in copy (proposed) | 🔴 SEV1, 🟠 SEV2, 🟡 SEV3, 🔵 SEV4; the [SEVn] text is always included |
| No due time in copy | Next update time not set. (proposed) |
| Copied confirmation | Copied. Ready to paste. (proposed) |
| Update box placeholder | What should people following along know? (proposed) |
| Reminder | Don't paste passwords or customer personal data |
| Empty text | Please write something first. (proposed) |
| Not sent | Not sent. Your text is still here. (proposed) |
| Overdue marker | Update overdue (with "by 12 min" detail, proposed) |
| Prompt after change | Status is now [status]. Add a short update? / Severity is now [SEVn]. Add a short update? (proposed) |
| Withdraw confirmation | Withdraw this update? It will stay visible, struck through. (proposed) |
| Refusal | Only a Commander or Responder can post updates. (proposed) |
| Empty list | No updates yet. (proposed) |
| Past time on post form | Please pick a time in the future. (proposed) |

## 8. Business rules
1. Only Commander and Responder post updates; refused for Viewers even by a direct attempt.
2. Each update stores author, time, status and severity at posting; these never change afterwards.
3. Updates are listed newest first and are visibly separate from internal notes (which never appear in copied text).
4. Nothing leaves the app by itself; "Copy update" is the only route out (A17).
5. "Copy update" is available to every role on every update that is not withdrawn; it uses the update's current (edited) text and its snapshot of status and severity.
6. In copied text, "Affected" lists the incident's current affected systems and "Commander" the current Commander, or "Commander: none yet" if vacant (proposed). Times use the viewer's local time with the zone shown (E19).
7. Updates are never deleted. Edit keeps the original; withdraw strikes through with who and when (FR-50, FR-51). Withdrawn updates cannot be copied or edited.
8. After a status or severity change the Commander is prompted for an update but may skip; the prompt is never forced and does not repeat (FR-29, A9).
9. "Next update due by" is attached to the incident. Posting a new update clears it unless a new time is set in the same post (proposed). A time set on the post form must be in the future; the stand-alone setter allows a past time.
10. "Update overdue" shows when a due time exists, has passed and no update has been posted since it was set (FR-28, E17). It disappears when an update is posted, the time is changed to the future or cleared, or the incident is Resolved.
11. A failed post keeps the typed text and says "Not sent" (E21); double-clicks create one update (E4).
12. The sensitive-information reminder is always shown by the update box.
13. Resolved incidents lock posting and editing (A7); copying stays available.
14. Posting from the prompt creates a normal update whose snapshot reflects the new status or severity.

## 9. Edge cases

| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E16 | Update posted with nobody reading the app | "Copy update" lets the poster paste it elsewhere | Must |
| E17 | Next update due passes | "Update overdue" on card and page | Should |
| E21 | Poor or lost connection while posting | "Not sent"; typed text kept | Should |
| E40 | Sensitive information typed | Gentle reminder near the box | Could |
| M08-1 | Viewer tries to post (new, please confirm) | Box hidden; if forced, refused | Must |
| M08-2 | Update has a mistake (E15) | Edit or withdraw; original stays | Must |
| M08-3 | Two people post at the same moment (new, please confirm) | Both are kept in correct time order | Must |
| M08-4 | Update copied after status changed later (new, please confirm) | Header uses the status and severity at posting, so the message matches what was true then | Should |
| M08-5 | Incident has no Commander when copying (new, please confirm) | "Commander: none yet" | Should |
| M08-6 | Resolved without any update | Module 11 prompts "No update has been posted. Add a final update?" using this module's box | Should |
| M08-7 | Prompt after change skipped (new, please confirm) | Nothing happens; incident carries on | Must |

## 10. Timeline entries this module writes
- Posted: "Update posted by Meera (SEV1 · Critical, Identified)" with the text viewable (proposed). Assistant-drafted adds " (assistant-drafted)".
- Edited: "Update edited by Karan" (proposed)
- Withdrawn: "Update withdrawn by Meera" (proposed)
- Next update time set or cleared: "Next update due by 15:00 set by Meera"; "Next update time cleared by Meera" (proposed)

## 11. Connections to other modules
- Needs: Module 01 (sample updates), 02 (roles), 03 (timeline, edit and withdraw), 06 (hosting page), 13 (live refresh, not-sent handling).
- Gives: latest update to the Dashboard card (04) and incident header (06); the "Update overdue" marker to 04 and 06; updates to the Write-up (12), the final update opportunity to Resolve (11), and content for skills (18, 16, 20).
- Receives: the trigger to show the update prompt after status or severity changes (Module 10); affected systems (07), Commander (06).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-08-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 [FR-25] Given Meera, when she posts an update, then it shows her name, time, and the status and severity at that moment, and the timeline logs it.
- T2 [FR-26] Given three updates and several notes, then updates list newest first and notes are in a separate area.
- T3 [FR-27, E16] Given an update on the Checkout incident, when anyone presses "Copy update", then the clipboard holds the headline with severity, the update line with time and next-update time, and the Affected and Commander line.
- T4 [FR-27, G6] Given Neha (Viewer), then "Copy update" works but no box or Post button shows; a forced post is refused.
- T5 [FR-28, E17] Given Meera sets next update due in the past, then "Update overdue" shows on the incident header and Dashboard card.
- T6 [E17] Given the incident is overdue, when an update is posted, then the marker disappears.
- T7 [FR-29, A9] Given Arjun changes status, then a prompt offers a short update; when he presses "Skip", then the change stands and nothing is forced.
- T8 [E21] Given the connection drops, when Meera presses "Post update", then "Not sent. Your text is still here." shows and the text remains.
- T9 [E4] Given a double-click on "Post update", then exactly one update exists.
- T10 [E15, FR-50] Given a wrong update, when Meera withdraws it, then it stays visible, struck through with who and when, and its original text can be read.
- T11 [FR-51] Given an edited update, then "edited by [name] at [time]" shows and the original snapshot of status and severity is unchanged.
- T12 [E40] Given the update box, then the reminder about passwords is visible.
- T13 [A7] Given a Resolved incident, then posting and editing are locked and copying still works.
- T14 [E39] Given a phone-size window, then posting and copying work in one column without sideways scrolling.
- T15 [FR-27, E19] Given a viewer in another time zone, then copied time is in their local time with the zone shown.

## 13. Done when
- [ ] Meera posts an update; it shows her name, time, status and severity at that moment.
- [ ] Copy update produces the layout in FR-27 for every role including Viewer.
- [ ] Setting "next update due" in the past shows the overdue marker.
- [ ] Changing status prompts for an update but can be skipped.
- [ ] Updates and notes are visibly separate.
- [ ] A failed post shows "Not sent" and keeps the text.
- [ ] Withdrawn and edited updates keep their original text viewable.

## 14. Not part of this module
- Real email, Slack or SMS (Section 11); public status page.
- The assistant skills (Module 18); this module only reserves their buttons.
- Internal notes (Module 07).
- Status and severity controls (Module 10) and the resolve flow (Module 11).

## 15. Assumptions and Open points
**Assumptions used:** A8 (withdraw instead of delete), A9 (prompt but never force), A10 (local time), A17 (copy-only output).

**Open points**
None yet. Real questions found:
1. Section 12.5 (SE16) mentions a "resolution announcement" on a Resolved incident, while A7 locks Resolved incidents. Proposed: the announcement is posted as the final update while resolving, and afterwards it can only be copied. Please confirm.
2. Who may edit or withdraw an update: any Commander or Responder (proposed) or only the author plus Commanders?
3. Colour-dot symbols for SEV2 to SEV4 in copied text (orange, yellow, blue) are proposed; only SEV1 red is shown in the requirements.
4. Whether "Affected" and "Commander" in copied text show current values (proposed) or values at posting time.
5. Whether Responders may set the next-update time (proposed yes).
