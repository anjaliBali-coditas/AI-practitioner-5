# Spec: Module 04, Incident Dashboard

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 2 |
| **Priority** | Must (search is Should) |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
The Dashboard is the home screen: a quick, scannable picture of what is going wrong right now, plus the history of past incidents. Anyone opening it should instantly see what is wrong, how bad it is, and who is in charge, then open the incident with one tap.

## 2. Requirements covered
- FR-6 to FR-11 (Section 5.2)
- E17 (overdue marker on the card; links to FR-28), E36, E37
- Screen 2 in Section 8; Section 9 (look and feel); FR-9 is Should, FR-28 marker is Should

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See Active and Past incidents | Yes | Yes | Yes | Same lists for everyone. |
| Open an incident from a card or row | Yes | Yes | Yes | |
| Search and filter past incidents | Yes | Yes | Yes | Viewing choices only. |
| Press "Declare incident" | Yes | Yes | No | Button hidden for Viewers; the declare screen is also refused (Module 02, E6). |
| Change anything on an incident from the Dashboard | No | No | No | Cards are read-only; changes happen on the incident page. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Incident title | Yes | Up to 120 characters; long titles shown cut with "…" on the card (proposed) | Per Module 06 | Full title on the incident page. |
| Severity | Yes | SEV1 to SEV4, label + colour | Commander | Wording from Module 01. |
| Status | Yes | Investigating, Identified, Monitoring, Resolved | Commander | |
| Affected systems | Yes (at least one) | Shown as small labels; if more than 3, "+N more" (proposed) | Commander | |
| Commander | Optional | Person name, or "⚠ No commander" | Commander | |
| Declared time | Yes | Shown as time since declared | Nobody | |
| Latest update (short) | Optional | First 140 characters, then "…" (proposed); with author and "x min ago" | Per Module 08 | If none: "No update posted yet". |
| Next update due | Optional | A time | Per Module 08 | Drives the overdue marker. |
| Resolved time and duration | Past incidents only | Duration from Module 11 | Nobody | |
| Times reopened | Past/active | Number | Nobody | Shown when 1 or more. |
| Search text | Optional | Up to 100 characters (proposed) | The viewer | Past incidents only. |
| Severity filter | Optional | All, SEV1, SEV2, SEV3, SEV4; default All | The viewer | Past incidents only. |

## 5. User flows
**Flow A: See what is happening (any role)**
1. The person signs in and lands on the Dashboard.
2. Active incidents appear at the top, most severe first, then most recently updated.
3. They read the cards; the three key facts (what is wrong, how bad, who is in charge) are visible without scrolling.
4. They tap a card to open the incident page.

**Flow B: Declare from the Dashboard (Commander or Responder)**
1. The person presses the "Declare incident" button at the top of the Dashboard.
2. The declare screen opens (Module 05).

**Flow C: Look through past incidents (any role)**
1. The person scrolls to Past incidents, or taps "Past incidents" if shown as a second tab (see Section 6).
2. They optionally type in the search box and pick a severity (Should).
3. They tap a row to open the incident and its write-up.

**Flow D: Live change (any role)**
1. Another person declares, updates, changes severity or status, or resolves an incident.
2. The Dashboard changes on its own, without a manual refresh (FR-11, Module 13): a new card appears, a card re-sorts, a status changes, a resolved incident moves to Past.

**Alternative and failure paths**
- No active incidents: friendly empty state with the Declare button (E36).
- No past incidents: short message.
- Search finds nothing: message with a "Clear search" button.
- Connection lost: the page keeps showing what was last known and shows the "Not sent / not up to date" style message from Module 13; no blank screen (proposed).

## 6. Screens and content
**Dashboard, top to bottom**
1. Header (Module 02): app name, signed-in name and role, Sign out.
2. Page title "Incidents" and the prominent "Declare incident" button (Commander and Responder only; the space is simply empty for Viewers).
3. **Active incidents** heading with count, then one card per incident, most severe first, then most recently updated. Each card shows:
   - Severity badge: colour plus text, e.g. "SEV1 · Critical".
   - Title.
   - Status as a small four-step indicator (Investigating, Identified, Monitoring, Resolved) with the current step highlighted, and the status name in text.
   - Affected systems.
   - Commander: "Commander: Priya Nair" or "⚠ No commander".
   - Time since declared: "Declared 1 h 40 min ago" with exact time on hover or tap.
   - Latest update: short text, author, "x min ago".
   - "Update overdue" marker when the next update due time has passed with no newer update (Should).
   - Reopened marker "Reopened N times" when applicable (proposed).
4. **Past incidents** heading with count; search box and severity filter (Should); then one row per resolved incident, most recently resolved first (proposed): severity badge, title, date resolved, duration.

**Placement choice (proposed):** Active and Past are stacked on one page (Active above Past), because the requirement allows either and one scroll keeps it simple.

**Empty states:** see Section 7.

**Phone-size screen:** single column; Declare button full width at the top; cards stack, severity badge and title first, then commander and status; systems wrap onto lines; past rows show badge and title on one line, date and duration beneath; no sideways scrolling; search box and filter stack above the list.

## 7. Wording
| Where | Wording |
|---|---|
| Page title | Incidents |
| Primary button | Declare incident |
| Active heading | Active incidents ([count]) |
| Past heading | Past incidents ([count]) |
| No commander | ⚠ No commander |
| Commander label | Commander: [name] |
| Time since declared | Declared [x min / h min] ago |
| No update yet | No update posted yet (proposed) |
| Overdue marker | Update overdue |
| Reopened | Reopened [N] time(s) (proposed) |
| Empty (no active) | No active incidents 🎉 (with the Declare button; Viewers see the text only) |
| Empty (no past) | No past incidents yet. (proposed) |
| Search box placeholder | Search past incidents by title or system (proposed) |
| Severity filter | Severity: All / SEV1 · Critical / SEV2 · Major / SEV3 · Minor / SEV4 · Low (proposed) |
| No search result | No past incidents match. Clear the search to see all. (proposed) |
| Clear button | Clear search |
| Past row | [Date resolved] · took [duration] (proposed), e.g. "took 45 min" |
| Duration format | "45 min", "2 h 10 min", "1 day 3 h" (proposed) |

## 8. Business rules
1. Active means any incident whose status is not Resolved; Past means Resolved. A reopened incident returns to Active (FR-44).
2. Active incidents sort by severity (SEV1 first), then by most recent activity (proposed definition: the latest timeline entry), newest first.
3. Past incidents sort by most recently resolved first (proposed).
4. Every card shows all FR-7 fields: title, severity (colour and label), status, affected systems, Commander or "⚠ No commander", time since declared, latest update (short).
5. Colour is never the only signal; the badge always includes the text label.
6. Past rows show title, severity, date and duration (FR-8).
7. The Declare button is shown to Commander and Responder only; Viewers never see it (FR-10).
8. Search matches part of the title or any affected system name, ignoring capitals; the severity filter limits the list to one level; both can be used together; they apply to Past incidents only (FR-9, Should).
9. The "Update overdue" marker appears when "next update due" has passed with no update since, and disappears once a new update is posted (E17, Should).
10. The Dashboard updates on its own when others change anything shown (FR-11). Times such as "x min ago" also keep counting without a refresh.
11. Cards and rows never change an incident; tapping opens the incident page.
12. "Update overdue" and the other markers never hide the severity, title or commander.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E36 | No incidents at all | "No active incidents 🎉" with the Declare button (button not shown to Viewers) | Must |
| E37 | Many active incidents | Stays scannable: severity first, then recency; each card the same compact size | Should |
| E17 | Next update overdue | "Update overdue" marker on the card | Should |
| N1 | A card re-sorts while someone is about to tap it | The list changes smoothly and the tapped card still opens the right incident (new, please confirm) | Should |
| N2 | Very long title | Cut with "…" on the card; layout does not break (E5 link) | Should |
| N3 | Incident with six systems | Shows the first three and "+3 more" (new, please confirm) | Should |
| N4 | Incident has no commander | "⚠ No commander" shown in a way that stands out (new, please confirm) | Must |
| N5 | Latest update was withdrawn | The card shows the latest update that is not withdrawn; if none, "No update posted yet" (new, please confirm) | Should |
| N6 | Many past incidents | List stays easy to scroll; the search and filter help (new, please confirm) | Could |
| N7 | Viewer opens Dashboard | Sees the same lists, no Declare button, no change controls | Must |
| N8 | Resolved incident reopened by a Commander | It leaves Past and returns to Active in its sorted place (new, please confirm) | Should |

## 10. Timeline entries this module writes
None. The Dashboard only reads.

## 11. Connections to other modules
- **Needs from Module 01:** the two sample incidents; severity and status wording and colours.
- **Needs from Module 02:** who is signed in and role (for the Declare button and header).
- **Needs from Module 03:** the latest-activity time and the exact-time display rules.
- **Needs from Module 13:** live updating without refresh (FR-11).
- **Needs from Module 08 / 11:** next update due (overdue marker), duration and reopen count.
- **Gives to Module 05:** the "Declare incident" entry point.
- **Gives to Module 06:** the way into each incident page.
- **Works with Module 14:** badge colours, step indicator, phone layout.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-04-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. **Order of cards.** Given the live SEV1 incident and a newly declared SEV2, when the Dashboard is opened, then SEV1 is first, SEV2 second. *Proves: FR-6.*
2. **Same severity, recency.** Given two SEV2 incidents, when one gets a new update, then it moves above the other. *Proves: FR-6, E37.*
3. **Card fields.** Given the live incident's card, then it shows title "Checkout payments failing", "SEV1 · Critical", status Identified, Payments and Database/Storage, "Commander: Priya Nair", time since declared, and the latest update in short. *Proves: FR-7.*
4. **No commander.** Given an incident with no Commander, then its card shows "⚠ No commander". *Proves: FR-7, E3.*
5. **Past incident.** Given the resolved sample, then Past incidents shows "Search results slow for some users", SEV3 · Minor, its date and "45 min". *Proves: FR-8.*
6. **Search and filter (Should).** Given the past list, when "search" is typed, then the sample matches; when filter SEV1 is chosen, then it does not appear. *Proves: FR-9.*
7. **Declare button by role.** Given Meera, then "Declare incident" is shown; given Neha, then it is not. *Proves: FR-10, E32.*
8. **Empty state.** Given every incident is resolved, when the Dashboard opens, then "No active incidents 🎉" appears with the Declare button (Commander). *Proves: E36.*
9. **Live change.** Given Neha has the Dashboard open, when Arjun changes the live incident's status, then her card changes without a refresh. *Proves: FR-11, demo step 9.*
10. **Overdue marker.** Given the next update due time on the live incident has passed with no update, then its card shows "Update overdue"; after Priya posts an update, it disappears. *Proves: E17, FR-28.*
11. **Resolved moves.** Given Arjun resolves the live incident, then it leaves Active and appears under Past with a duration. *Proves: FR-6, FR-8.*
12. **Many incidents.** Given ten active incidents, then they stay in severity-then-recency order and each card fits the same layout. *Proves: E37.*
13. **Phone view.** Given a phone-size window, then a single column shows the Declare button, cards with all key facts and no sideways scrolling. *Proves: E39.*
14. **Refresh.** Given the Dashboard, when refreshed, then the same incidents appear. *Proves: E41.*

## 13. Done when
- [ ] Live SEV1 incident is first; resolved SEV3 shows under Past with duration.
- [ ] Cards show every field listed in FR-7.
- [ ] Viewer has no Declare button.
- [ ] Empty state appears when there are no active incidents.
- [ ] Another person's change appears without a manual refresh.
- [ ] Search and severity filter work on past incidents (Should).
- [ ] "Update overdue" marker appears and clears correctly (Should).
- [ ] Phone-size layout is a single readable column.

## 14. Not part of this module
- Charts or analytics across incidents (Section 11).
- A dashboard-wide summary skill (possible later add).
- Changing incidents from the Dashboard.
- The declare form itself (Module 05) and live updating mechanics (Module 13).
- Searching or filtering active incidents (not required; only past).

## 15. Assumptions and Open points
**Assumptions**
- A10 Times shown in each viewer's local time (affects "declared" exact time).
- Section 16 default: everyone signed in sees every incident.

**Open points**
None yet, apart from:
1. **Active and Past on one page (proposed)** versus a second tab; the requirements allow either.
2. **"Most recently updated" (proposed)** means the latest timeline entry of any kind.
3. **Date shown on past rows (proposed):** date resolved, with duration. Confirm that "date" in FR-8 should not be the declared date.
4. **Search on active incidents** is not required; confirm it is not wanted.
5. **Reopened incidents:** duration shown for a reopened incident is defined by Module 11.
