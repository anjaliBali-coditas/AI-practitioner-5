# Spec: Module 14, Look & Feel and Ease of Use

| | |
|---|---|
| **Group** | Cross-cutting |
| **Build phase** (Section 13) | 2-8 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Make the app calm, clear and usable under stress, on a laptop and on a phone at 3 a.m. This module sets the visual and wording rules that every screen follows; it has no screen of its own.

## 2. Requirements covered
- Section 9 (Look and Feel and Ease of Use), all bullets.
- E5 (very long text), E19 (time zones, display side), E36 (empty state wording), E39 (phone-size screen), E40 (gentle reminder wording).
- Section 8 (the five screens), Section 2 ("Used under stress"), Section 4 (severity names and colours, status order).
- A10 (times in each viewer's local time).
- Cross-module rule from Module 15: skill output carries a visible "Drafted by assistant" tag.

## 3. Who can do what
Not role-specific. Everyone sees the same look; only what is shown on screen differs by role.
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See severity badges, status step indicator, times, empty states | Yes | Yes | Yes | |
| See the "Declare incident" button | Yes | Yes | No | Hidden for Viewers (FR-10); also refused if reached by other means. |
| See any edit, post, withdraw or skill-drafting control | Yes | Yes | No | Viewers see none (E32); the three read-only skills (Catch me up, Timeline narrative, Leadership summary) remain. |
| See exact time on hover or tap | Yes | Yes | Yes | |
| Use Print view | Yes | Yes | Yes | Defined in Module 12. |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Severity label | Always shown with colour | "SEV1 · Critical", "SEV2 · Major", "SEV3 · Minor", "SEV4 · Low" | Commander (via Module 10) | Colours: SEV1 red, SEV2 orange, SEV3 yellow, SEV4 blue. |
| Status steps | Always | Investigating, Identified, Monitoring, Resolved (in this order) | Commander (via Module 10) | |
| Time display | Always | "x min ago" plus exact local time with zone on hover or tap | Nobody | Local to the viewer (A10, E19). |
| Text length limits | Per field | Title 120, description 2000, customer impact 500, update 2000, note 2000, action title 120, write-up field 3000 characters (all proposed) | n/a | Each field with a limit shows a counter (E5). |
| App name in header | Yes | "Incident Response" (Section 16 default; a team name can be added) | n/a | |
| Phone-size layout | Automatic | Applies to windows narrower than about 700 wide (proposed) | n/a | |
| Tap target size | Always | At least 44 by 44 (proposed) | n/a | |
| Body text size | Always | At least 16 (proposed) | n/a | |

## 5. User flows
**Flow 1: Understand the situation in one look (Dashboard and Incident page)**
1. Any role opens the Dashboard. Without scrolling they see the most severe active incident: severity badge with label, title, status, commander (or "⚠ No commander").
2. They open the incident. Without scrolling on a laptop and at the top on a phone: title, severity, status step indicator, commander, time running and latest update.
3. Anything else needing a scroll is below those facts.

**Flow 2: Declare an incident without instructions (Commander or Responder)**
1. Person clicks the large "Declare incident" button on the Dashboard.
2. The form shows labelled fields in order: Title, What we see, Severity (each level with its one-line definition next to it), Affected system(s), Customer impact (optional). Required fields say "Required".
3. A missing field shows a plain message beside that field and at the top, and focus moves to the first missing field (E1).
4. The form can be completed with the keyboard alone.

**Flow 3: Long text (E5)**
1. Person pastes a very long description. A counter shows "2140 / 2000".
2. Over the limit, the counter turns into "140 over the limit" with a plain message; submitting is blocked until it is shortened; nothing typed is removed.
3. Long text and long unbroken words (links, codes) wrap inside their box; cards cut long text after a few lines with "Show more".

**Flow 4: Phone-size screen (E39)**
1. On a phone-size window, layouts become one column. The incident page opens with the key facts, then a row of five jump links (People, What's broken, Updates, Actions, Timeline; the Write-up appears after Resolved), then the sections stacked.
2. Actions and timeline entries show as stacked cards, never as wide tables, so nothing needs sideways scrolling.

**Flow 5: Costly mistakes get a confirmation; everyday actions do not**
1. Confirmations appear only for: resolving with open incident actions, withdrawing an item, reopening an incident.
2. Posting, saving, changing status or severity, adding notes and marking actions done happen immediately (changes can be corrected, and everything is logged).

## 6. Screens and content (what people see)
**Sign-in:** app name; two fields with labels; one large "Sign in" button; the demo logins listed in a clearly marked box "Demo only: sample sign-ins" (A11). Wrong details show one plain message with no hint about which part (E31).

**Dashboard:** header bar with app name, "Signed in as [name], [role]" and "Sign out" on every screen. "Declare incident" is the largest button (hidden for Viewers). Active incidents first, most severe first then most recent; Past incidents below or on a second tab. Each card: severity badge, title, status, systems, commander, time since declared, latest update (short, cut with "Show more"), and "Update overdue" marker when relevant. Empty: "No active incidents 🎉" with the Declare button (Viewers see the message only). Phone: cards stack, button full width at the top.

**Declare incident:** as Flow 2. Can be a pop-up; on a phone it is a full screen.

**Incident page:** top block as Flow 1; below, the five sections with plain headings: Who's involved, What's broken, Updates, Actions, Timeline. Updates are clearly separated from internal notes. "Catch me up" is the most prominent button at the top. Skill buttons are small and labelled beside the thing they help; their results appear in a panel beside the box, never as interrupting pop-ups; everything a skill produces carries the "Drafted by assistant" tag. The reminder "Don't paste passwords or customer personal data" sits near the update and note boxes (E40).

**Write-up:** facts first, form below, timeline last; same rules.

**Status step indicator:** four steps in order. The current step is filled and bold with the word "Current" beside or under it; steps already passed show a tick; later steps are plain outline. If a Commander moves the status back, the indicator shows only the new current step and steps after it as not yet reached.

**Severity badge:** a coloured badge always containing text, e.g. "SEV2 · Major"; the same badge on the dashboard, incident page, write-up and past list. Yellow uses dark text so it stays readable.

**Times:** relative first ("5 min ago", "2 h ago", "just now" under a minute, "3 days ago" beyond), exact time on hover or tap in the viewer's local time with zone, e.g. "14:32 IST, 7 Dec 2026"; 24-hour clock (proposed). Relative times refresh themselves.

**Empty states (all plain and friendly):** no active incidents: "No active incidents 🎉"; no past incidents: "No past incidents yet."; no search match: "No incidents match your search."; no updates: "No updates yet."; no notes: "No notes yet."; no actions: "No actions yet." (all but the first proposed).

**Error messages:** always say what happened and what to do next, calmly, never in codes, never blaming the person.

## 7. Wording
| Place | Text |
|---|---|
| Severity labels | "SEV1 · Critical" · "SEV2 · Major" · "SEV3 · Minor" · "SEV4 · Low" |
| Severity definitions (Section 4, shown next to levels on Declare) | SEV1 Critical: whole service or most customers down, data loss or security breach. All hands. SEV2 Major: an important feature is down or badly degraded for many customers. SEV3 Minor: limited impact or a workaround exists. SEV4 Low: little or no customer impact (cosmetic, internal-only). |
| Status steps | "Investigating" · "Identified" · "Monitoring" · "Resolved" |
| Buttons say what they do | "Declare incident", "Post update", "Copy update", "Take command", "Mark done" (given); others follow the same style, e.g. "Add note", "Add action", "Save draft", "Sign out" (proposed) |
| No commander | "⚠ No commander" · "⚠ Commander needed" |
| Empty state (given) | "No active incidents 🎉" |
| Sensitive reminder (given, E40) | "Don't paste passwords or customer personal data" |
| Assistant tag | "Drafted by assistant" (before accepting) · "assistant-drafted" (after posting) |
| Counter | "[n] / [limit]" and "[n] over the limit" (proposed) |
| Required marker | "Required" (proposed) |
| Time | "[x] min ago" with exact time on hover or tap (given) |
| Demo box | "Demo only: sample sign-ins" (proposed) |
Tone: calm, plain, blame-free; no jargon; sentence case; no exclamation marks.

## 8. Business rules
1. Every severity badge, everywhere, shows both its colour and its text label; colour alone never carries meaning (also for status, overdue and warning markers, which always carry words).
2. Severity colours are fixed: SEV1 red, SEV2 orange, SEV3 yellow, SEV4 blue.
3. Text and background have strong contrast everywhere (at least 4.5 to 1, proposed); calm white-space-rich layout with no decorative clutter and no decorative animation.
4. The status step indicator is on the incident page header and highlights exactly the current step.
5. Title, severity, status and commander are visible on the incident page without scrolling on a laptop and at the top of the page on a phone.
6. Every time shows a relative "x min ago" and the exact local time with zone on hover or tap.
7. Buttons and labels use plain verbs naming the result; no jargon in labels or messages.
8. Confirmation panels are used only for resolving with open actions, withdrawing and reopening.
9. In a phone-size window every section is usable without sideways scrolling; tap targets are at least 44 by 44.
10. Every field with a length limit shows a counter; over-limit text is never cut silently and never breaks the layout.
11. All forms work by keyboard; every control has a clear focus mark; every field has a visible label; error messages sit beside the field.
12. Body text is at least 16 in size and can be enlarged by the person without breaking the layout.
13. Controls a role cannot use are not shown (and are also refused if reached another way, Module 02).
14. Anything produced by a skill shows "Drafted by assistant" until accepted.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E5 | Very long text pasted | Layout never breaks; counter shown; over limit blocks saving but keeps text | Should |
| E19 | Time zones | Local time with zone shown; true order kept | Should |
| E39 | Phone-size screen | Single column; large tap targets; key info first | Must |
| E36 | No incidents at all | "No active incidents 🎉" with Declare button | Must |
| E37 | Many active incidents | Scannable: severity, then recency | Should |
| N14-1 | Many systems on one card | Shows first few with "+N more" (new, please confirm) | Should |
| N14-2 | Very long single word or link | Wraps inside its box (new, please confirm) | Should |
| N14-3 | Text enlarged by the person | Layout still holds; no overlap (new, please confirm) | Should |
| N14-4 | Viewer on a phone | No empty gaps where controls would be (new, please confirm) | Could |
| N14-5 | Two badges in a row (for example overdue and no commander) | Each shows its own words and symbol, none rely on colour (new, please confirm) | Should |

## 10. Timeline entries this module writes
None.

## 11. Connections to other modules
- **Needs:** Module 01 (names, sample data, severity and status lists).
- **Gives:** the visual and wording rules to Modules 02 to 12 and 15 to 20; the severity badge, status step indicator, time display, counter and empty-state patterns every module reuses.
- Works with Module 13 (live changes must not shift what is being read) and Module 15 (tag and review panel look).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-14-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. Given the Dashboard with sample data, then every severity badge shows both its colour and its label, for example "SEV1 · Critical" on "Checkout payments failing". (Section 9, E39)
2. Given the live incident (status Identified), then the step indicator highlights "Identified" with the word "Current", and "Investigating" shows as passed. (Section 9)
3. Given Arjun moves status back to Investigating, then only "Investigating" is highlighted. (E11, Section 9)
4. Given a phone-size window, when Meera opens the incident, then she sees title, severity, status and commander without scrolling, and Actions and Timeline without sideways scrolling. (E39)
5. Given a first-time person opens Declare incident, then each severity level has a one-line definition and a missing title shows a plain message beside the field. (E1, E7)
6. Given 2200 characters are pasted into the description, then the counter says it is over the limit, the layout holds, and the text is not cut. (E5)
7. Given the time on any card, then hovering or tapping shows the exact local time with zone. (E19)
8. Given there are no active incidents, then "No active incidents 🎉" shows with a Declare button for Meera and no button for Neha. (E36, FR-10, permission)
9. Given Neha (Viewer) opens an incident, then no edit, post, declare or drafting controls show. (E32, permission)
10. Given a skill result, then "Drafted by assistant" is visible. (Module 15)
11. Given keyboard only, then a person can declare an incident and post an update with clear focus shown. (Section 9)
12. Given the Resolve with open actions, Withdraw and Reopen actions, then each asks for confirmation; "Post update" does not. (Section 9)

## 13. Done when
- [ ] Every severity badge shows both colour and text.
- [ ] Phone-size window: all five sections are usable without sideways scrolling.
- [ ] A new user can declare an incident without instructions.
- [ ] Status step indicator highlights the current stage.
- [ ] Times show "x min ago" with exact time on hover or tap.
- [ ] Empty states are friendly, including "No active incidents 🎉".
- [ ] Long text shows a counter and never breaks the layout.
- [ ] Forms work by keyboard with clear focus.

## 14. Not part of this module
- Branding beyond the calm severity-coded look (Coditas branding was not chosen).
- Decorative animation.
- Dark mode, themes, language choices (not requested).

## 15. Assumptions and Open points
**Assumptions:** A10 (local time per viewer) and A11 (demo logins visible).

**Open points**
None yet.
- Which team name, if any, goes in the header? (Section 16, question 3; default is "Incident Response".)
- Are the proposed length limits right?
- 24-hour or 12-hour clock? (Proposed: 24-hour, matching the examples in Section 5.4.)
- Should symbols (for example a triangle for "No commander") accompany colours in addition to words? (Proposed: words always; symbols optional.)
