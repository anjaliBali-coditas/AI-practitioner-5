# Spec: Module 18, Skills: Communicate Updates

| | |
|---|---|
| **Group** | Skills |
| **Build phase** (Section 13) | 7 |
| **Priority** | Draft update Must; others Should/Could |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
Helpers that make clear, safe, timely updates fast to write. Draft update writes a ready-to-review message in the audience style the person picks; Update check reviews a message before it is posted; Resolution announcement drafts the "all clear"; Update reminder nudges when an update is due. Nothing is posted or sent by a skill; the person reviews, posts, and copies.

## 2. Requirements covered
- Section 12.3 C (SK09, SK10, SK11, SK12); Section 12.4 (SK09 card); Section 12.2 (G1-G12, restated in section 8); Section 12.5 (SE9, SE12, SE16, SE17, plus SE1, SE2, SE3, SE5, SE6, SE7, SE8, SE10); Section 12.6.
- Section 3.3 (skill rows); Section 5.4 C (FR-25 to FR-29); Section 5.6 (FR-41 to FR-43); Section 2 (no real outside notifications); E16, E17, E21, E24, E40.
- Assumptions A9, A13 to A17 (Section 15).

## 3. Who can do what
| Skill | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| SK09 Draft update | Yes | Yes | No |
| SK10 Update check | Yes | Yes | No |
| SK11 Resolution announcement | Yes | Yes | No |
| SK12 Update reminder | Yes | Yes | No |

Viewers can still read updates and use the "Copy update" helper (Section 3.3); that helper belongs to Module 08.

## 4. Skill cards

**Sample record used in worked examples (assumed; see Open points).** *Checkout payments failing:* SEV1 · Critical, Identified, systems Payments and Database/Storage, Commander Priya Nair, Communications lead Meera Iyer. Customer impact: "Customers cannot complete payments; browsing is unaffected." Previous update at 14:15: "We are investigating failed payments at checkout." Since then: a note by Karan Shah (14:20, error rate rose after the 14:02 deploy), status changed to Identified at 14:30, and the 14:32 update (Meera) says the cause is a failed database change and the team is rolling it back. Next update due 15:00. Not known: how many orders were affected. Time "now" is 14:45 unless stated. *Search results slow for some users:* SEV3, Resolved at 10:50 after about 45 minutes, no cause recorded, one follow-up open.

### SK09 Draft update (Must)
| Field | Content |
|---|---|
| **Name** | Draft update |
| **Job** | Writes a ready-to-review update from everything new since the last one, in the audience style the person picks. |
| **When it's offered** | Beside the update box. Also offered inside the prompt that appears after a status or severity change (FR-29). The person picks **Team**, **Leadership** or **Customer-facing** with one click; that click starts the draft. |
| **What it uses** | Current status and severity, affected systems, customer impact, notes and actions added since the last update, the previous update, and the "next update due" time. |
| **What it gives back** | A short draft in this fixed order: What's happening, Who/what is affected, What we're doing, What we don't know yet, When the next update is. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Never guesses a cause. Never promises a fix time nobody gave. Never posts. Never repeats the previous update word for word. Ends with a next-update time (or a visible blank). Customer-facing uses no internal system names, team names, cause detail or blame, and is copy-only (SE9). |

**Output format.** First line: severity colour mark, then "SEVn" and title, then status in brackets (Customer-facing: plain headline, no SEV code). Then the five parts in order. Length: **Team** up to 8 sentences (may use short bullets under "What we're doing"); **Leadership** 3 to 4 sentences, impact-focused; **Customer-facing** 3 to 5 sentences. Last line is always the next update line: "Next update by [time]." or, if no time is set, "Next update by [add time]." (a blank to fill, highlighted).

> **Leadership**
> 🔴 **SEV1: Checkout payments failing (Identified).** Customers cannot complete purchases; browsing is unaffected. The cause has been identified as a failed database change and the team is rolling it back. We don't yet know how many orders were affected. Next update by 15:00.

> **Team**
> 🔴 **SEV1: Checkout payments failing (Identified).** Customers cannot complete payments; browsing is unaffected. Affected: Payments and Database/Storage. Since the 14:15 update: the error rate was noted to rise after the 14:02 deploy; the cause is identified as a failed database change; status moved to Identified at 14:30. We are rolling the change back (Karan Shah) and Meera Iyer will confirm payments are processing afterwards. Not known yet: how many orders were affected. Next update by 15:00.

> **Customer-facing** (copy-only: this app does not send it)
> **Update: some customers cannot complete payments.** Some customers are currently unable to pay at checkout; browsing is not affected. We have found the cause and are working to put it right. We do not yet know how many orders were affected. Next update by 15:00.

**Good looks like:** Leadership 3 to 4 sentences; Customer-facing has no internal names or blame; always a next-update line; says what is new, not a copy of the last update; unknowns stated plainly.
**Bad (never):** "A faulty change by the database team caused this" (blame); "We expect a fix by 15:30" when no one recorded that; "Around 2,000 orders" with no source; internal terms like "Platform Team" or "deploy" in Customer-facing; posting by itself; a draft with the parts out of order.
**Behaviour when information is missing:** Parts with nothing recorded say "Not known yet". Nothing changed since the last update (SE12): the panel opens with "No change since last update" and a short alternative: "We are still working on the fix. No change since the 14:32 update. Next update by 15:00." (wording follows status: Investigating says "still investigating"). Just declared with no notes: "What we're doing: Investigating. We don't know yet what is causing this."

### SK10 Update check (Should)
| Field | Content |
|---|---|
| **Name** | Update check (button: "Check update") |
| **Job** | Reviews a drafted or typed update and flags things to fix before posting. |
| **When it's offered** | Button right beside "Post update". It never opens by itself and never blocks posting. |
| **What it uses** | The text in the update box, the person's chosen "check as" style (Team, Leadership or Customer-facing; defaults to the draft's style, otherwise Team), and the incident's next-update time. |
| **What it gives back** | A short list of flags, each with the quoted words and one suggestion; or "Nothing to flag". |
| **Who can use it** | Commander, Responder. |
| **Rules** | Flags only; never rewrites or posts. Flags: missing next-update time; missing impact; speculation or blame; jargon (Leadership and Customer-facing only); sensitive information; and unverified promises (SE17, Could). "Post anyway" is always available. |

**Output format:** heading "Check: N things to look at" (or "Nothing to flag"), then at most 6 flags, each: **Type**, the quoted words, one-line suggestion.
> **Check: 4 things to look at**
> **Blame:** "the database team broke something". Suggest describing what happened without naming a team.
> **Unverified promise:** "Should be fixed by 3 pm". No fix time is recorded. Remove it or confirm the time first.
> **No next-update time.** Add when the next update will be.
> **Impact missing.** Say what customers experience.

**Good looks like:** Specific, quotes the words, calm, small. **Bad (never):** Rewriting the update; refusing to let the person post; flagging a cause that is recorded in the incident as "speculation"; more than 6 flags.
**When information is missing:** Empty box: "Nothing to check yet." If no next-update time has been set and the text has none, it flags that.

### SK11 Resolution announcement (Should)
| Field | Content |
|---|---|
| **Name** | Resolution announcement |
| **Job** | Drafts the "all clear" message. |
| **When it's offered** | In the resolve step (alongside the "Add a final update?" prompt) and on a Resolved incident's Updates section until an announcement has been posted (SE16). |
| **What it uses** | Title, severity, systems, impact, resolved time and duration, what is recorded about the fix, open follow-ups and the write-up status. |
| **What it gives back** | A short plain message: what was wrong, what fixed it, current state, what happens next. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Plain, outward-safe wording by default: no internal names, no blame. Says what fixed it only if recorded; otherwise "Not stated: please complete". Never posts. Does not resolve the incident. |

**Output format:** headline "✅ Resolved: [title]", then four labelled short parts in order (What was wrong, What fixed it, Where things stand, What happens next), at most 5 sentences in total.
> ✅ **Resolved: Search results slow for some users**
> **What was wrong:** Search results were slow for some users.
> **What fixed it:** Not stated: please complete.
> **Where things stand:** The incident was resolved at 10:50, about 45 minutes after it was declared.
> **What happens next:** A short write-up will be completed, and 1 follow-up is open.

**Good looks like:** Calm, factual, complete, short. **Bad (never):** Inventing the fix; "this will never happen again"; naming people; claiming everything is perfect.
**When information is missing:** Unrecorded fix stays visibly blank and is flagged by Update check if still present. Resolved in a few minutes: "What was wrong" says it is resolved; it does not call it a false alarm (that is a human call, E29).

### SK12 Update reminder (Could)
| Field | Content |
|---|---|
| **Name** | Update reminder |
| **Job** | Says how long since the last update and offers a pre-filled draft when the next update is near or past due. |
| **When it's offered** | A small line on the incident card (Dashboard) and under the incident header, shown when the next-update time is within 10 minutes or has passed. Needs a next-update time to be set. Shown to Commander and Responder only. |
| **What it uses** | The last update time, the next-update time, the current time, and the same record as Draft update. |
| **What it gives back** | One reminder line, and on selecting it a Team-style Draft update in the review panel. |
| **Who can use it** | Commander, Responder. |
| **Rules** | Reminds once per due time; dismissible; never posts; it does not replace the core "Update overdue" marker (Module 08). |

**Output format:** one line, at most 20 words, then the same panel as Draft update.
> It's been 40 minutes since the last update (14:32). The next update was due by 15:00. **Draft update**

**Good looks like:** Factual minutes, no pressure. **Bad (never):** Blaming whoever owns updates; posting; repeating every minute.
**When information is missing:** No next-update time set: no reminder (the person can still use Draft update).

## 5. User flows
**Flow A, Draft update (main path).**
1. In the Updates section, select **Draft update**; three choices appear: **Team**, **Leadership**, **Customer-facing**. 2. Select one. A working indicator shows. 3. The review panel opens under the update box with "Drafted by assistant", the draft and, if nothing has changed, "No change since last update". 4. **Use this** moves the text into the update box (nothing is posted yet). **Edit** lets the person change the text in the panel first. **Try again** makes another version (previous stays until discarded). **Discard** closes the panel. 5. The person optionally selects **Check update**, edits a line, then selects **Post update**. 6. The update is posted with the person as author, the status and severity at that moment, and the "assistant-drafted" tag; the timeline records it (section 10). 7. **Copy update** works as usual.
*After a status or severity change:* the prompt (FR-29) shows "Draft update" with the three audience choices; skipping the prompt is fine and nothing is forced (A9).
*Customer-facing:* the panel adds a **Copy text** button and the line "Copy-only. This app does not send it." Use this still puts it in the update box so the team record has it.
*Failure paths:* if the assistant is unavailable, the message in section 7 shows and the update box works normally. If the connection drops while posting, the core "Not sent" message appears and the text is kept (E21). If the incident changes while the panel is open (new update, status change), "Incident has changed since this was drafted: refresh?" appears. Two people drafting at once each get their own draft; the first posted is logged; the other draft can still be discarded or copied (SE7).

**Flow B, Update check.** 1. Select **Check update** beside **Post update**. 2. Panel lists flags. 3. **Edit** (go back to the box), **Post anyway**, or **Discard** the panel. Nothing changes without the person.

**Flow C, Resolution announcement.** 1. The Commander resolves (with Module 11's confirmation). 2. In the "No update has been posted. Add a final update?" or write-up prompt, select **Draft resolution announcement**. 3. The panel opens with the draft; **Use this** moves it into the update box; the person posts or copies. 4. On an already-Resolved incident, the button is in the Updates section and Draft update is not offered (SE16).

**Flow D, Update reminder.** 1. The line appears. 2. Select **Draft update** in it: Team-style draft opens in the panel (Flow A from step 3). 3. **Dismiss** hides it for that due time.

## 6. Screens and content
- **Updates section:** "Draft update" button on the same row as the update box; "Check update" beside "Post update"; "Copy update" stays where Module 08 puts it. The panel opens between the box and the list of updates.
- **Status or severity change prompt:** "Draft update" with the three audience choices beside "Skip".
- **Resolve step:** "Draft resolution announcement" under the final-update prompt.
- **Incident card and page:** the reminder line sits beside the "Update overdue" marker.
- **Mobile:** audience choices are three large stacked buttons; panel full width; the update box and Post button stay reachable without sideways scrolling.

## 7. Wording
- Buttons: "Draft update", "Team", "Leadership", "Customer-facing", "Use this", "Edit", "Try again", "Discard", "Check update" (proposed), "Post anyway" (proposed), "Copy text" (proposed), "Draft resolution announcement" (proposed), "Dismiss" (proposed).
- Tag: "Drafted by assistant"; after posting: "assistant-drafted".
- Hints (proposed): Draft update: "Writes a draft from what's new since your last update. It won't guess causes, promise times, or post anything." Update check: "Looks for missing times or impact, blame, jargon and sensitive details. You decide what to change." Resolution announcement: "Drafts an all-clear from what's recorded. It does not resolve the incident or send anything."
- Verbatim from requirements: "No change since last update"; "Drafted by assistant"; "Incident has changed since this was drafted: refresh?"; "Not known yet"; "Not stated: please complete"; "No update has been posted. Add a final update?"; "Don't paste passwords or customer personal data".
- Customer-facing line (proposed): "Copy-only. This app does not send it."
- Unavailable (proposed): "The assistant isn't available right now. You can carry on without it."

## 8. Business rules
1. No skill here posts, saves or sends anything; the person posts and copies (G1).
2. Drafts use only the incident record; unknowns say "Not known yet"; no cause is stated unless a note or update recorded it; no fix time is promised unless recorded (G2).
3. Output shows "Drafted by assistant" until posted; the posted update shows the person as author with an "assistant-drafted" tag (G3).
4. Drafts are always editable, discardable, and can be redone (G4, SE2).
5. Posting an assistant-drafted update adds a timeline entry naming the person and the skill (G5).
6. Viewers cannot use any skill here; attempts are refused (G6, SE10).
7. Posting, resolving and copying work whether or not these skills are available (G7, SE3).
8. Wording is calm, plain and blame-free; no named person or team is said to have caused the problem (G8).
9. Draft update always follows the five-part order; Leadership is 3 to 4 sentences; Customer-facing 3 to 5; Team up to 8 (G9).
10. Outward-facing drafts leave out passwords, keys and personal details; the person is warned if the input held any (G10, SE5).
11. A working indicator shows while drafting (G11).
12. Each skill works for every incident and every system, from each entry point (G12).
13. A draft always ends with a next-update line; a missing time is a visible blank.
14. A draft is never word-for-word the previous update.
15. Customer-facing text contains no internal system or team names, no cause detail, no person names, and never leaves the app (SE9, A17).
16. When nothing has changed, the panel says "No change since last update" and offers the short alternative (SE12).
17. On a Resolved incident only Resolution announcement is offered among update skills (SE16).
18. Update check never blocks posting.
19. Draft update is offered after a status or severity change but the prompt can always be skipped (A9, FR-29).
20. Unrecorded promises in text are flagged as unverified (SE17).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Almost empty incident | Draft says what is missing and still gives a minimal, honest message | Must |
| SE2 | Draft wrong or misleading | Edit, Try again, Discard; nothing posted | Must |
| SE3 | Skill slow or unavailable | Friendly message; update box works as before | Must |
| SE5 | Sensitive information in notes or draft | Warn before posting; outward-facing drafts leave it out | Should |
| SE6 | Incident changes while panel open | "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people draft at once | Each has their own; whichever is posted is logged | Should |
| SE8 | Draft requested repeatedly | Allowed; previous result stays until discarded | Should |
| SE9 | Customer-facing draft | Copy-only; nothing sent | Must |
| SE10 | Viewer tries a skill here | Not shown; refused | Must |
| SE12 | Nothing changed since last update | "No change since last update" plus short message | Should |
| SE16 | Incident already Resolved | Only Resolution announcement offered | Should |
| SE17 | Unrecorded promise ("fixed by 3 pm") | Flagged as unverified | Could |
| SC1 | No next-update time set | Draft ends with a highlighted blank; Update check flags it | Should |
| SC2 | Draft text contains a password-like string | Warning shown before posting; Customer-facing output omits it | Should |
| SC3 | Person posts without using Use this (types a fresh update) | No skill tag; normal update (new, please confirm) | Should |
| SC4 | Person edits the draft heavily then posts | Still tagged "assistant-drafted" (new, please confirm) | Should |
| SC5 | Posting an announcement on a Resolved incident (status is locked, A7) | Allowed for the final announcement only (new, please confirm) | Should |
| SC6 | Update reminder with no next-update time | No reminder | Could |

## 10. Timeline entries this module writes
- Draft update, accepted and posted: "Meera posted an update drafted with Draft update (Leadership)". Audience in brackets is Team, Leadership or Customer-facing.
- Resolution announcement, posted: "Meera posted an update drafted with Resolution announcement".
- Update check and Update reminder: no timeline entry (they create nothing). The skill-use record keeps who used them and when.
- Customer-facing text that was only copied: no timeline entry; the skill-use record notes "copied, not posted".
- Discarded drafts or "Try again" results: no timeline entry; skill-use record notes "not accepted".

## 11. Connections to other modules
- **Module 08 (Updates & Communication):** hosts the update box, Post update, Copy update (FR-27), next-update time (FR-28) and the "Update overdue" marker; posted updates are saved there with status and severity snapshot.
- **Module 10 (Status & Severity):** the change prompt (FR-29) hosts the Draft update choices.
- **Module 11 (Resolve & Reopen):** the final-update prompt hosts the resolution announcement; locks after Resolved (A7).
- **Module 04 (Dashboard):** shows the reminder line on incident cards. **Module 07 and 09:** notes and actions read. **Module 03:** receives entries. **Module 15:** panel, tag, gating, sensitive-information check.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-18-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

- T1 (SK09) Given Checkout payments failing, When Meera selects Draft update then Leadership, Then a 3 to 4 sentence draft in the five-part order appears, ends with "Next update by 15:00", and is tagged "Drafted by assistant".
- T2 (SK09, G5) Given T1, When she edits one line and selects Post update, Then the update shows Meera as author with "assistant-drafted", and the timeline reads "Meera posted an update drafted with Draft update (Leadership)".
- T3 (SK09, SE9) Given Customer-facing is picked, When the draft appears, Then it has no "Payments Team", "Platform Team", "deploy", cause detail, names or blame, and is marked copy-only.
- T4 (SK09, G2) Given no fix time is recorded, When any style is drafted, Then no fix time appears.
- T5 (SK09, SE12) Given no change since the 14:32 update, When Draft update is used, Then "No change since last update" and a short message appear.
- T6 (SK09, G1) Given a draft is open, When nobody selects Use this and Post, Then nothing appears in the updates list.
- T7 (SK09, SE7) Given Meera and Karan draft at the same time, When Meera posts hers, Then Karan's panel still works and can be discarded; only Meera's is logged.
- T8 (SK10) Given an update with no next-update time, When Check update is selected, Then a "No next-update time" flag appears and Post anyway works.
- T9 (SK10, SE17) Given the text "Should be fixed by 3 pm" with no recorded time, When checked, Then it is flagged as an unverified promise.
- T10 (SK11, SE16) Given Search results slow for some users is Resolved, When Meera opens Updates, Then only Resolution announcement is offered; Draft update is not; "What fixed it" says "Not stated: please complete".
- T11 (SK12) Given the next update was due 15:00 and it is 15:12, When a Commander opens the card, Then the reminder shows minutes since the last update; Neha (Viewer) sees no reminder.
- T12 (G6, SE10) Given Neha is signed in, When she opens the Updates section, Then she sees no Draft update, Check update or Resolution announcement and a direct attempt is refused.
- T13 (SE3, G7) Given skills are unavailable, When Meera selects Draft update, Then the friendly message shows and she can still type, post and copy an update.
- T14 (SE6) Given a draft panel is open, When Priya changes status, Then "Incident has changed since this was drafted: refresh?" appears.
- T15 (FR-29, A9) Given Priya changes status, When the prompt appears, Then Draft update is offered and skipping works.

## 13. Done when
- [ ] Draft update (Leadership) is short, has the five-part order and ends with a next-update time; it is tagged "Drafted by assistant".
- [ ] Editing a line then posting shows Meera as author with an "assistant-drafted" tag on the timeline.
- [ ] Customer-facing style has no internal jargon or blame.
- [ ] Update check flags a post that has no next-update time.
- [ ] Customer-facing drafts are copy-only and never leave the app.
- [ ] "No change since last update" shows when nothing has changed.
- [ ] On a Resolved incident only the Resolution announcement is offered.
- [ ] Viewers see none of these skills; with skills unavailable, posting and copying updates still work.

## 14. Not part of this module
- Sending messages anywhere outside the app (email, chat, text, phone); no public status page.
- Posting updates automatically; scheduling updates.
- The "Copy update" helper and "Update overdue" marker themselves (Module 08).

## 15. Assumptions and Open points
**Assumptions:** A9 status and severity changes suggest an update but never force one; A13 skills are reusable assistant helpers; A14 skills only suggest; A15 Viewers get only Catch me up, Timeline narrative, Leadership summary; A16 first three skills are Draft update, Catch me up, Write-up drafter; A17 skill output stays in the app (copy-only).

**Open points**
None yet. Questions found while writing:
1. Does "copy-only" for Customer-facing also mean it may not be posted in the app? Proposed: it can be used and posted inside the app (the record stays inside), but the panel stresses copying.
2. After Resolved, status is locked (A7). Can the final announcement still be posted as an update? Proposed yes.
3. Severity colour marks for SEV2 to SEV4 in the headline (🟠 🟡 🔵) are proposed; the requirements show only red.
4. Which audience should Resolution announcement use? Proposed one plain, outward-safe style.
5. "Within 10 minutes of due" for the reminder, and one reminder per due time, are proposed.
6. Sample record facts used in the examples (14:15 update, 14:20 note, 14:30 status change) need confirming in Module 01.
