# Spec: Module 10, Status & Severity Changes

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 5 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Let a Commander move the incident through its stages and raise or lower its severity, with every change recorded and visible to everyone at once. Severity and status are what the whole team and leadership read first, so changes must be quick, deliberate and traceable.

## 2. Requirements covered
- FR-38, FR-39, FR-40 (Section 5.5), and the FR-29 trigger (prompt for a short update)
- E9, E10, E11 (also E8, E26 where they touch this module)
- A1, A6, A9
- Section 4 (severity levels and colours, status order), Section 9 (step indicator, colour never alone)
- Skill entry points only (built elsewhere): Severity advisor (SK01), Draft update after a change (SK09)

## 3. Who can do what

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See severity, status and the step indicator | Yes | Yes | Yes | |
| Change status (forward) | Yes | No | No | Any Commander-account user, not only this incident's Commander (A1). |
| Move status backward | Yes | No | No | A6, E11. |
| Change severity (raise or lower) | Yes | No | No | |
| Move to Resolved | Yes | No | No | Handled by Module 11 (adds the open-action check). |
| Skip or use the "add an update?" prompt after a change | Yes | No | No | The prompt belongs to Module 08. |
| Use "Suggest severity" | Yes | Yes | No | Advice only; built in Module 16. |

Controls a person cannot use are hidden; if attempted (for example by a saved direct address), the change is refused and nothing changes. Responders and Viewers can never change severity or status.

## 4. Information used

| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Status | Yes | Investigating, Identified, Monitoring, Resolved; starts as Investigating | Commander | Order is fixed. |
| Severity | Yes | SEV1 Critical (red), SEV2 Major (orange), SEV3 Minor (yellow), SEV4 Low (blue) | Commander | Set at declaration; changeable any time while not Resolved. |
| Reason (status change) | No | Up to 200 characters (proposed) | Commander | Shown in the timeline entry. |
| Reason (severity change) | No | Up to 200 characters (proposed) | Commander | Same. |
| Highest severity reached | Yes (derived) | The most severe level the incident has ever had, starting with the declared one | System | SEV1 is most severe. Never goes down. Given to the Write-up (E10). |
| Previous value, new value, who, when | Yes | Automatic | System | Stored per change. |

Severity definitions shown beside each level (single source in Module 01, wording from Section 4):
- SEV1 · Critical: Whole service or most customers down, data loss or security breach. All hands.
- SEV2 · Major: An important feature is down or badly degraded for many customers.
- SEV3 · Minor: Limited impact or a workaround exists.
- SEV4 · Low: Little or no customer impact (cosmetic, internal-only).

## 5. User flows

**Flow A: Change status forward**
1. Priya (Commander) presses "Change status" in the header. A panel lists the other steps with the current one marked.
2. She picks "Monitoring" and optionally types a reason ("Fix applied"). She presses "Change status".
3. The step indicator highlights Monitoring for everyone; the timeline logs the change with her name; then the prompt "Status is now Monitoring. Add a short update?" appears (Module 08). She posts or presses "Skip".
4. Alternative: she skips a step (Investigating to Monitoring). Allowed (proposed; needed for quick false alarms, E29).
5. Alternative: she picks "Resolved". Module 11 takes over (open-action check, resolve confirmation); this module does not resolve by itself.

**Flow B: Move status backward (E11)**
1. The fix failed. Priya presses "Change status", picks "Investigating", types the reason "Fix did not hold", presses "Change status".
2. The indicator moves back; the timeline records "Status moved back: Monitoring → Investigating by Priya. Reason: Fix did not hold"; the update prompt appears and can be skipped.

**Flow C: Change severity**
1. Arjun presses "Change severity". Four levels show, each with its colour, label and one-line definition; the current one is marked "(current)". The assistant button "Suggest severity" sits here (Module 16).
2. He picks SEV2, optionally adds a reason, presses "Change severity". The badge changes for everyone; the timeline logs "Severity: SEV3 → SEV2 by Arjun". The update prompt appears; he may skip.
3. Repeated changes (SEV3 → SEV1 → SEV2) each get their own entry (E10). "Highest so far: SEV1 · Critical" appears whenever the current level is lower than the highest reached.

**Flow D: Not allowed**
1. Meera (Responder) sees no status or severity controls. If she attempts the change by any other route: "Only an Incident Commander can change status or severity." Nothing changes.
2. Neha (Viewer): same; she only sees the result.

**Flow E: Someone else changes it meanwhile (E9)**
1. Neha is viewing; Arjun changes status. Neha's step indicator updates without refresh.
2. Priya has the "Change status" panel open when Arjun changes status. Her panel refreshes at once: the new current step is marked and a line reads "Status was just changed by Arjun." She chooses again or cancels.
3. If both submit at the same moment, last save wins and both changes are logged (E8, Module 13).

**Flow F: Failure**
1. Save fails -> "Not saved. Your reason is still here. Please try again." The old status or severity stays shown.

**Flow G: Resolved incident**
1. Status and severity controls are replaced for everyone by the Resolved step and, for Commanders, a "Reopen incident" button owned by Module 11. A line reads "Status and severity are locked while resolved."

## 6. Screens and content
**In the incident header (Module 06 hosts it):**
1. Severity badge: coloured with text label, "SEV1 · Critical", always both. If lower than the highest reached, small text "Highest so far: SEV1 · Critical".
2. Status step indicator: four steps in order Investigating, Identified, Monitoring, Resolved; steps already passed are marked as done, the current step is highlighted and named in text; steps are labelled, never colour only.
3. For Commanders only: buttons "Change status" and "Change severity" beside them.

**"Change status" panel:** the three other steps as large choices (current one marked), "Reason (optional)" text box with counter, "Change status" and "Cancel". Choosing Resolved changes the button to "Continue to resolve".
**"Change severity" panel:** four choices each showing colour, label and definition; "Suggest severity" button; "Reason (optional)"; "Change severity" and "Cancel".
**After the change:** the update prompt from Module 08.
**Empty/error states:** save failure message; stale-panel notice "Status was just changed by [name]."
**Phone-size screen:** badge and indicator sit at the top in one column (the indicator may show the current step with "Step 2 of 4" and expand on tap); the panels are full-width sheets with large tappable choices; no sideways scrolling.

## 7. Wording

| Place | Text |
|---|---|
| Severity labels (verbatim) | SEV1 · Critical, SEV2 · Major, SEV3 · Minor, SEV4 · Low |
| Status steps (verbatim) | Investigating, Identified, Monitoring, Resolved |
| Buttons | Change status · Change severity · Suggest severity · Continue to resolve · Cancel · Skip |
| Reason field | Reason (optional) (proposed) |
| Reason placeholder | For example: Fix applied (proposed) |
| Highest marker | Highest so far: SEV1 · Critical (proposed) |
| Update prompt | Status is now Monitoring. Add a short update? (proposed; owned by Module 08) |
| Stale notice | Status was just changed by Arjun. (proposed) |
| Refusal | Only an Incident Commander can change status or severity. (proposed) |
| Locked | Status and severity are locked while resolved. Reopen to change them. (proposed) |
| Save failure | Not saved. Your reason is still here. Please try again. (proposed) |
| Same value | That is already the current status. (proposed) |

## 8. Business rules
1. Only users with the Commander account role may change status or severity (FR-38, A1); refused for everyone else even by direct attempts.
2. Status order is Investigating → Identified → Monitoring → Resolved. Forward changes may skip steps (proposed). A Commander may move backward to any earlier step (FR-39, A6, E11).
3. Moving to Resolved is performed through Module 11, including its open-action check; moving back out of Resolved is Reopen (Module 11).
4. Severity can be raised or lowered to any other level at any time while not Resolved (FR-40).
5. Choosing the current status or severity again changes nothing and writes nothing.
6. Every status change and every severity change writes one timeline entry naming the old value, the new value, who, and the optional reason.
7. Highest severity reached starts at the declared level, rises when a more severe level is set, never falls, and is passed to the Write-up (E10).
8. After either change the Commander is prompted for a short update but may skip; the prompt is never forced and nothing else waits on it (FR-29, A9).
9. Neither status nor severity ever changes by itself; the severity advisor only suggests (G1, SE11). The Commander's choice stands and is not nagged about.
10. Changes appear live to everyone viewing the incident, the Dashboard and its ordering; no control offers an action that is no longer valid (E9).
11. When status or severity is changed at nearly the same time by two Commanders, last save wins and both are logged in true order (E8).
12. Double-click on a change button records one change (E4 behaviour).
13. Severity and status are locked while Resolved (A7, E26).
14. Status and severity of a posted update remain as snapshot at posting and do not change when the incident changes later (Module 08).
15. Severity colour is never the only signal; the text label is always shown.

## 9. Edge cases

| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E9 | Someone is viewing while another changes status or severity | Screen updates live; no stale buttons | Must |
| E10 | Severity raised or lowered repeatedly | Each change logged; highest reached recorded | Must |
| E11 | Status moved backwards | Allowed for Commander; logged | Must |
| E8 | Two Commanders change the same thing at once | Last save wins; both logged | Must |
| E26 | Resolved incident changed by someone | Status and severity locked unless reopened | Must |
| M10-1 | Responder or Viewer attempts a change directly (new, please confirm) | Refused; nothing changes | Must |
| M10-2 | A Commander who is not this incident's Commander changes status (new, please confirm) | Allowed (A1) | Must |
| M10-3 | Incident has no Commander (new, please confirm) | Any Commander can still change status and severity | Must |
| M10-4 | Update prompt skipped (new, please confirm) | Change stands; no update required | Must |
| M10-5 | Panel open while the change is made by another (new, please confirm) | Panel refreshes with the new current value and a notice | Must |
| M10-6 | Status skips a step forward, e.g. Investigating to Monitoring (new, please confirm) | Allowed and logged | Should |
| M10-7 | Severity advisor suggests a different level than chosen (SE11) | Commander's choice stands | Must |
| M10-8 | Save fails (new, please confirm) | Old value stays; typed reason kept; clear message | Should |
| M10-9 | Phone-size screen (E39) | Controls usable in one column with large targets | Must |

## 10. Timeline entries this module writes
- Status forward: "Status: Investigating → Identified by Priya" followed by " · Reason: [text]" when given
- Status backward: "Status moved back: Monitoring → Investigating by Priya" followed by " · Reason: [text]" when given
- Severity: "Severity: SEV3 → SEV1 by Priya" followed by " · Reason: [text]" when given (the "SEV3 → SEV1 by Priya" wording is from FR-40; the "Severity:" label and reason are proposed)
- Resolve and reopen entries are written by Module 11.

## 11. Connections to other modules
- Needs: Module 01 (severity definitions, sample incidents), 02 (who is a Commander), 03 (timeline), 06 (header that hosts the controls), 13 (live updating).
- Gives: current status and severity and highest severity reached to every module (Dashboard ordering and cards 04, header 06, updates 08, write-up facts 12, skills 16-20); the trigger for the "add a short update?" prompt (08); the hand-off to Resolve (11).
- Receives: resolve and reopen results from Module 11, which change status.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-10-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 [FR-40, E10] Given an active incident declared as SEV3 (for example the new Payments incident in the demo script), when he changes SEV3 to SEV2, then the badge shows "SEV2 · Major" and the timeline shows "Severity: SEV3 → SEV2 by Arjun".
- T2 [FR-39] Given Priya, when she moves Identified to Monitoring with reason "Fix applied", then the indicator highlights Monitoring and the timeline logs the change with the reason.
- T3 [FR-39, E11, A6] Given Monitoring, when Priya moves back to Investigating with a reason, then it is allowed and logged as moved back.
- T4 [E10] Given severity changed SEV3 → SEV1 → SEV2, then three entries exist and "Highest so far: SEV1 · Critical" shows.
- T5 [FR-38, FR-4] Given Meera (Responder), then no Change status or Change severity controls show; when she forces one, then it is refused and nothing changes.
- T6 [FR-38, E32] Given Neha (Viewer), then she sees severity and status with no controls.
- T7 [E9, FR-11] Given two windows (Arjun and Neha), when Arjun changes status, then Neha's indicator updates without refresh.
- T8 [FR-29, A9] Given Arjun changes status, then an update prompt appears; when he presses "Skip", then nothing else is required.
- T9 [A1] Given Priya is Commander and Arjun is not, when Arjun changes status, then it is allowed.
- T10 [E26, A7] Given a Resolved incident, then controls are locked for everyone and a Commander sees "Reopen incident".
- T11 [FR-39] Given Priya picks Resolved, then the change goes through the Module 11 open-action check.
- T12 [E8] Given Priya and Arjun change severity at once, then last save wins and both appear in the timeline.
- T13 [SE11] Given the advisor suggests SEV1 and Arjun keeps SEV2, then SEV2 stays and no repeated prompt appears.
- T14 [Section 9] Given any screen showing severity, then the label text appears with the colour.
- T15 [E39] Given a phone-size window, then both panels can be completed in one column.

## 13. Done when
- [ ] Arjun changes SEV3 → SEV2 and the timeline shows it with his name.
- [ ] Status can go forward and backward; each is logged, with optional reason.
- [ ] Meera (Responder) cannot change either.
- [ ] Neha's screen updates without refresh when Arjun changes status.
- [ ] Highest severity reached is recorded and handed to the Write-up.
- [ ] Both changes prompt for a short update that can be skipped.
- [ ] Status is shown as a step indicator with the current step highlighted; severity always shows colour and label.

## 14. Not part of this module
- Auto-changing severity or status (skills never act by themselves).
- Resolve warning, resolved time, duration and reopen (Module 11).
- Writing or posting the update (Module 08).
- The Severity advisor skill (Module 16); this module only reserves its button.

## 15. Assumptions and Open points
**Assumptions used:** A1 (any Commander-account user), A6 (status can move backwards), A7 (Resolved is locked), A9 (updates suggested, not forced).

**Open points**
None yet. Real questions found:
1. May status move forward by skipping steps (proposed yes, since E29 allows a quick resolve)? FR-39 says "moves forward in order".
2. A reason line is proposed for severity changes as well as status changes (FR-39 mentions it only for status).
3. Timeline wording "Status: A → B by name" and "Severity: SEV3 → SEV1 by name" is proposed around the FR-40 example.
4. The "Highest so far" display is proposed; the requirements only ask that it be recorded for the write-up.
