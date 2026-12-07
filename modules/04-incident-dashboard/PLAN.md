# Plan: Module 04, Incident Dashboard

| | |
|---|---|
| **Phase** | 2 (sign-in + dashboard) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
The home screen shows Active incidents (most severe first, then most recently active) and Past incidents (most recently resolved first). Each card gives the three key facts (what is wrong, how bad, who is in charge) at a glance and opens the incident. It changes on its own when others act, and a Viewer sees the same lists without the Declare button.

## 2. Before you start
- [ ] Module 01 done: both sample incidents, severity labels and colours, status order, systems.
- [ ] Module 02 done: who is signed in and their role (Declare button, header).
- [ ] Module 03 done: the latest-activity time of an incident and the exact-time display rule.
- [ ] Module 13 available for Step 7 (live updating). Steps 1 to 6 can be built without it.
- [ ] Later inputs (Modules 08 and 11): next update due, duration, reopen count. Sample values come from Module 01 until then.
- [ ] Open decisions: none of D1 to D11 change this module. D12 (update reminder window) is owned by Module 08; the overdue marker here only reads the "next update due" time.
- [ ] Proposed items to default: Active and Past stacked on one page; "most recently updated" means the latest timeline entry; past rows show date resolved plus duration.
- [ ] Wording needed: all Dashboard wording in SPEC section 7.

## 3. Build steps

**Step 1: Page with the live incident card** (M)
Do: Build the Dashboard with the title "Incidents" and "Active incidents ([count])", showing the live sample as a card: severity badge (colour plus text label), title, status name, systems, Commander, time since declared, and latest update in short.
Uses: Flow A; FR-6, FR-7; rules 1, 4, 5.
Check: Scenario 3 (every card field for "Checkout payments failing"); Scenario 14 (refresh keeps it).

**Step 2: Past incidents list** (S)
Do: Add "Past incidents ([count])" below Active, one row per resolved incident: severity badge, title, date resolved, duration. Rows open the incident.
Uses: Flow C; FR-8; rules 1, 3, 6; SPEC 7 duration format.
Check: Scenario 5 (resolved sample shows SEV3 · Minor, its date and "45 min").

**Step 3: Card detail** (M)
Do: Add the four-step status indicator with the current step highlighted, "+N more" systems after three, "⚠ No commander" that stands out, "Reopened N times" when applicable, "No update posted yet", latest update cut with an ellipsis, and the exact time on hover or tap. A withdrawn latest update is skipped.
Uses: SPEC 6 card list; rules 4, 12; E5 link; N2, N3, N4, N5.
Check: Scenario 4 (no commander); N3 with six systems; N2 with a very long title; layout stays intact.

**Step 4: Sort order** (S)
Do: Active sorted by severity (SEV1 first), then latest timeline activity, newest first; Past by most recently resolved. Keep each card the same compact size.
Uses: Rules 2, 3; FR-6; E37.
Check: Scenarios 1 and 2 (two SEV2 incidents re-order by activity); Scenario 12 (ten active incidents).

**Step 5: Role-aware actions and empty states** (S)
Do: Show the prominent "Declare incident" button to Commander and Responder only; Viewers see no button and no change controls. Cards and rows are read-only and only open the incident. Add "No active incidents 🎉" (Declare button for Commanders and Responders; text only for Viewers) and "No past incidents yet."
Uses: Flows B; FR-10; E36; rules 7, 11; N7.
Check: Scenarios 7 and 8.

**Step 6: Search and severity filter on Past** (S)
Do: Add the search box (title or system, ignoring capitals), the severity filter, both together, "No past incidents match. Clear the search to see all.", and a "Clear search" button. Past only.
Uses: FR-9 (Should); rule 8.
Check: Scenario 6 (search matches the sample; SEV1 filter hides it).

**Step 7: Live changes without refresh** (M)
Do: Make the lists change on their own when someone declares, updates, changes status or severity, resolves or reopens; resolved incidents move to Past, reopened return to Active. "x min ago" keeps counting. Keep the tapped card stable while the list re-sorts, and keep the last known view on lost connection.
Uses: Flow D; FR-11; rule 10; N1, N8; Module 13.
Check: Scenarios 9 and 11 (two windows, Arjun changes, Neha's card changes); N8 once Module 11 exists.

**Step 8: Update overdue marker** (S)
Do: Show "Update overdue" when the next update due time has passed with no newer update; clear it when an update is posted. The marker never hides severity, title or Commander.
Uses: E17 (Should); rules 9, 12; FR-28 link.
Check: Scenario 10 (live sample overdue after its due time; clears after a new update, once Module 08 exists).

**Step 9: Phone layout** (S)
Do: Single column: full-width Declare button, stacked cards, past rows with badge and title on one line and date and duration beneath, search and filter stacked, no sideways scrolling.
Uses: SPEC 6 phone; E39 (Module 14).
Check: Scenario 13.

## 4. What this module must expose to others
- The "Declare incident" entry point on the Dashboard (Module 05).
- The way into each incident page from a card or row (Module 06).
- Nothing is written; no timeline entries and no data changes come from here.
- A shared look for the severity badge and four-step status indicator that Module 06 and 10 can reuse (with Module 14).

## 5. Test plan
| After step | SPEC scenarios | Pass means |
|---|---|---|
| 1 | 3, 14 | Live card shows every field; refresh keeps it |
| 2 | 5 | Resolved sample under Past with date and duration |
| 3 | 4 | No-commander card stands out; long titles and many systems fit |
| 4 | 1, 2, 12 | Severity then recency order; many incidents stay tidy |
| 5 | 7, 8 | Declare button by role; empty state works |
| 6 | 6 | Search and filter work on Past only |
| 7 | 9, 11 | Other people's changes show without refresh; resolved moves to Past |
| 8 | 10 | Overdue marker appears and clears |
| 9 | 13 | Single readable column |

## 6. Risks and watch-outs
- A cards list that jumps while someone taps. Reduce: re-order smoothly and open by the incident's identity, not its position (N1).
- Sorting on the wrong "recent" definition. Reduce: use the latest timeline entry as defined in Module 03 and confirm open point 2.
- Dashboard built before Module 13, then bolted on with a manual refresh. Reduce: build Steps 1 to 6 first, keep Step 7 as its own milestone, and note its dependence on 13.
- Overdue marker reading a time that Module 08 has not yet provided. Reduce: use the sample's due time and recheck after Module 08.
- Colour as the only signal. Reduce: every badge carries its text label; review all cards in greyscale.
- Gap: empty state was only checkable by resolving the live sample. Reduce: test E36 after Module 11 exists, or with a temporary empty set.

## 7. Cut line
Drop first, in order: past-list search and severity filter (Should, Step 6), "Update overdue" marker (Should, Step 8), "Reopened N times" marker and "+N more" systems tidy-up, then phone polish. Never drop: Active list in severity-then-recency order, the FR-7 card fields, Past list with duration, no Declare button for Viewers, empty state (E36), live updating (Step 7, Must).

## 8. Progress tracker
- [ ] Step 1: Page with the live incident card
- [ ] Step 2: Past incidents list
- [ ] Step 3: Card detail
- [ ] Step 4: Sort order
- [ ] Step 5: Role-aware actions and empty states
- [ ] Step 6: Search and severity filter on Past
- [ ] Step 7: Live changes without refresh
- [ ] Step 8: Update overdue marker
- [ ] Step 9: Phone layout
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
