# Incident Response App — Requirements Document

**Version:** 1.0 (draft for build)
**Audience:** The developer building the app (and anyone who needs to understand what is being built)
**Style:** Plain language, no technical choices. *What* the app does, not *how* it is built.

---

## 1. Purpose

When a production system goes down, engineering teams need to:

1. **Coordinate people**: know who is in charge, who is helping, who to call.
2. **Understand what's broken**: which systems, how bad, what customers feel.
3. **Communicate updates**: keep the team and leadership informed with clear, timestamped messages.
4. **Track actions**: know what is being done, by whom, and what is still open.
5. **Document what happened**: end up with a trustworthy timeline and a short write-up for learning.

This app is the **single shared place** where all five happen, so nobody has to hunt through chat threads or ask "what's the latest?".

### Success looks like
- Someone can declare an incident in **under 30 seconds**.
- Anyone opening the app instantly sees: *what's wrong, how severe, who's in charge, what's the latest update, what's still to be done.*
- After resolution, the team has a **complete timeline** without anyone having to reconstruct it from memory.

---

## 2. Constraints

| Constraint | What it means for us |
|---|---|
| **Phased delivery** | Scope must be small and strictly prioritised. Anything not marked "Must" can be cut or follow later. |
| **No real outside notifications** | No actual email/Slack/SMS. Instead, the app produces a **ready-to-paste update message**. |
| **Used under stress** | Few clicks, big clear labels, nothing ambiguous. Readable on a phone at 3 a.m. |
| **Trustworthy record** | Nothing is ever really deleted; every change is traceable to a person and a time. |
| **Demo-ready** | App must open with sample data so it looks alive immediately. |

---

## 3. People and Roles

### 3.1 Account roles (what a person is allowed to do in the app)

| Role | Who they are | Summary |
|---|---|---|
| **Incident Commander** | Runs the response; makes the calls | Full control over incidents |
| **Responder** | Engineers doing the investigation and fixing | Contribute information and work, but don't make the "big calls" |
| **Viewer** | Leadership / stakeholders | Read-only: can see everything, change nothing |

### 3.2 Roles *within* an incident (who is doing what on this particular incident)

Every incident has these four roles, each held by one named person:

- **Commander**: in charge of the response.
- **Communications lead**: responsible for posting updates.
- **Scribe**: responsible for keeping notes/timeline accurate.
- **Responder(s)**: one or more people investigating and fixing (can be several).

> Account role ≠ incident role. A person's account role says what they may do in the app; an incident role says what job they've been given on one incident.

### 3.3 Who can do what

| Action | Commander | Responder | Viewer |
|---|:---:|:---:|:---:|
| Sign in and view all incidents, updates, actions, timelines | ✅ | ✅ | ✅ |
| **Declare** (start) a new incident | ✅ | ✅ | ❌ |
| Post an update to the team/stakeholders | ✅ | ✅ | ❌ |
| Add notes / findings to the timeline | ✅ | ✅ | ❌ |
| Create an action item | ✅ | ✅ | ❌ |
| Update the status of an action (To do → In progress → Done) | ✅ | ✅ (own actions at minimum) | ❌ |
| **Change severity** | ✅ | ❌ | ❌ |
| **Change incident status** (Investigating → … → Resolved) | ✅ | ❌ | ❌ |
| **Assign people to incident roles** / reassign actions | ✅ | ❌ | ❌ |
| **Reopen** a resolved incident | ✅ | ❌ | ❌ |
| Fill in the post-incident write-up | ✅ | ✅ | ❌ |
| Use the "copy update" helper | ✅ | ✅ | ✅ |
| Use assistant skills that draft, suggest or check (Section 12) | ✅ | ✅ | ❌ |
| Use read-only skills: Catch me up, Timeline narrative, Leadership summary (Section 12) | ✅ | ✅ | ✅ |

---

## 4. Key Terms (so everyone means the same thing)

- **Incident**: one production problem being managed from start to finish.
- **Severity**: how serious it is. Four levels:
  - **SEV1: Critical.** Whole service or most customers down, data loss or security breach. All hands.
  - **SEV2: Major.** An important feature is down or badly degraded for many customers.
  - **SEV3: Minor.** Limited impact or a workaround exists.
  - **SEV4: Low.** Little or no customer impact (cosmetic, internal-only).
  - Colour-coded: SEV1 red, SEV2 orange, SEV3 yellow, SEV4 blue.
- **Status** (the stage of the incident), in this order:
  **Investigating → Identified → Monitoring → Resolved**
  - *Investigating*: something is wrong; we're finding out what.
  - *Identified*: we know the cause and are fixing it.
  - *Monitoring*: fix applied; watching to make sure it holds.
  - *Resolved*: confirmed fixed.
- **Affected system**: a part of the product that's impacted (e.g., Payments, Login). Each has an owning team and on-call contact.
- **Update**: a deliberate, timestamped message about the situation, written for people following along.
- **Note / finding**: an internal observation by a responder ("error rate spiked after 14:02 deploy").
- **Action item**: a piece of work with an owner.
  - **Incident action**: needed *now* to stop or limit the damage.
  - **Follow-up**: needed *later* to prevent a repeat (feeds the write-up).
- **Timeline**: the automatic chronological record of everything that happened.
- **Write-up**: the short post-incident summary filled in after resolution.

---

## 5. What the App Must Do (Functional Requirements)

Priority key: **M** = Must (core demo), **S** = Should (important, but can follow the core), **C** = Could (a nice extra).

### 5.1 Sign-in (M)
- **FR-1** Each person has an account with a role (Commander / Responder / Viewer).
- **FR-2** A person signs in with their credentials and lands on the Incident Dashboard.
- **FR-3** The app always shows who is signed in and their role; sign-out is one click.
- **FR-4** A person only sees buttons/options their role allows (e.g., Viewers do not see "Post update"). Hidden isn't enough: attempting a forbidden action must also be refused.
- **FR-5** Accounts are **pre-created** (sample users). No self-registration, no password reset in this version.

### 5.2 Incident Dashboard (M)
- **FR-6** Home screen shows **Active incidents** at the top (anything not Resolved), most severe first, then most recently updated.
- **FR-7** Each incident card shows: title, severity (colour + label), status, affected systems, who is Commander (or "⚠ No commander"), time since declared, and the latest update (short).
- **FR-8** Below (or on a second tab), **Past incidents** (Resolved) with title, severity, date, and duration.
- **FR-9 (S)** Search past incidents by title/system; filter by severity.
- **FR-10** Prominent **"Declare incident"** button (hidden for Viewers).
- **FR-11** The dashboard reflects other people's changes **live** (without needing a manual refresh).

### 5.3 Declare an Incident (M)
- **FR-12** Form fields: **Title** (required), **Description / what we see** (required), **Severity** (required, with one-line plain-language definition shown next to each level), **Affected system(s)** (pick one or more, at least one required), **Customer impact** (short text, optional).
- **FR-13** Status starts as **Investigating**. Declarer is recorded as "Reported by".
- **FR-14** If another **active** incident already involves the same affected system, show a visible warning: *"A similar active incident exists: [title]. Open it instead?"* The user may still proceed (it's a warning, not a block).
- **FR-15** The first timeline entry is created automatically: "Incident declared by [name] at [time], severity [X]."
- **FR-16** If the declarer is a Commander, they are offered "Take command now" (default yes). If the declarer is a Responder, the incident starts with **no commander** and shows a "⚠ Commander needed" banner until a Commander takes command.

### 5.4 Incident Page (the heart of the app) (M)
One page per incident, showing **at a glance** (top): title, severity, status, affected systems, commander, time running, latest update. Below, these sections:

**A. Who's involved (Coordinate people)**
- **FR-17** Shows the four incident roles (Commander, Communications lead, Scribe, Responders) and who holds each.
- **FR-18** Commanders can assign or change anyone to any incident role (picking from the user list; no free typing).
- **FR-19** A Commander may "take command" of an incident that has none.
- **FR-20** Every role change is added to the timeline ("Priya assigned as Scribe by Arjun").

**B. What's broken (Understand)**
- **FR-21** Shows the affected systems; each shows its **owning team and on-call contact** so people know who to pull in.
- **FR-22** Commanders can add or remove affected systems as understanding improves (logged on the timeline).
- **FR-23** Customer-impact text is visible and editable by Commander/Responders (edits logged).
- **FR-24** Responders can add **notes/findings** at any time (free text, timestamped, named).

**C. Updates (Communicate)**
- **FR-25** Commander/Responders can post an **Update** (free text). Each shows author, time, and the status/severity at that moment.
- **FR-26** Updates are listed newest first, clearly separated from internal notes.
- **FR-27** **"Copy update" helper**: one click produces a clean, ready-to-paste message, e.g.:
  > 🔴 **[SEV1] Checkout failing: Investigating**  
  > Update (14:32): We've identified the cause as a failed database change and are rolling back. Next update by 15:00.  
  > Affected: Payments, Checkout. Commander: Priya.
- **FR-28 (S)** A "next update due by" time can be set; if it passes with no new update, the incident card shows an "Update overdue" marker.
- **FR-29** Changing status or severity prompts for (but does not force) a short update to go with it.

**D. Actions (Track)**
- **FR-30** Create an action item with: **Title**, **Owner** (a user), **Priority** (High/Medium/Low), **Due time** (optional), **Type** (Incident action / Follow-up), **Status** (To do / In progress / Done).
- **FR-31** Actions are listed grouped by Type, then by status; overdue actions are visibly marked.
- **FR-32** Commander can reassign any action; Responders can update the status of their own actions (and, for simplicity, any action; see Assumption A5).
- **FR-33** Completing/creating/reassigning an action adds an entry to the timeline.
- **FR-34** Header shows counts: "3 open · 2 in progress · 5 done".

**E. Timeline (Document, automatic)**
- **FR-35** Chronological log (oldest first by default, with a toggle) of **everything**: declaration, status changes, severity changes, role assignments, system changes, updates, notes, action created/changed/completed, reopen, write-up saved.
- **FR-36** Each entry shows time, person, and what happened. Entries cannot be deleted.
- **FR-37** Timeline is shown on the incident page and is part of the post-incident view.

### 5.5 Status and Severity Changes (M)
- **FR-38** Only Commanders can change them.
- **FR-39** Status moves forward in order, but a Commander may **move it back** (e.g., Monitoring → Investigating if the fix failed). Every change is logged with a reason line (optional text).
- **FR-40** Severity can be raised or lowered at any time; the timeline records "SEV3 → SEV1 by Priya".

### 5.6 Resolving an Incident (M)
- **FR-41** Moving to **Resolved** checks for open **Incident actions** (not Follow-ups). If any are open: warn "N urgent actions are still open: Resolve anyway?" Commander can confirm and proceed. Open follow-ups never trigger a warning.
- **FR-42** On resolving, the app records the resolved time and total duration automatically.
- **FR-43** After resolving, the app prompts the team to complete the **write-up**.

### 5.7 Reopening (S)
- **FR-44** A Commander can **reopen** a Resolved incident (returns to *Investigating*). The reopen is logged on the timeline with a reason. The duration shows total time, with "reopened N times" visible.

### 5.8 Post-Incident Write-up (M, simple)
- **FR-45** Available once an incident is Resolved (also viewable earlier but flagged "incident still active").
- **FR-46** Simple form with: **Summary** (what happened), **Root cause**, **Customer impact** (pre-filled from the incident, editable), **What went well**, **What could be better**, **Follow-up actions** (shows the Follow-up actions already created; can add more).
- **FR-47** Shows **auto-generated facts** above the form: declared time, resolved time, duration, severity (and highest severity reached), systems affected, people involved, number of updates, and the full timeline.
- **FR-48** Commander/Responders can save it as **Draft** or mark **Final**. Editing a Final write-up is allowed but each edit is logged with who/when.
- **FR-49 (C)** A print-friendly view of the write-up.

### 5.9 Audit and History (M)
- **FR-50** Nothing can be deleted. If a note, update or action is wrong, it is **corrected** (edit) or **marked as "withdrawn"** (stays visible, struck through, with who/when). The original text stays viewable.
- **FR-51** Every edit shows "edited by [name] at [time]".

---

## 6. Information the App Holds (in plain terms)

- **People:** name, role (Commander / Responder / Viewer), sign-in details.
- **Systems:** name, owning team, on-call contact (name + how to reach them).
- **Incident:** title, description, severity, status, affected systems, customer impact, reported by, declared time, resolved time, number of times reopened, "next update due" (optional).
- **Incident roles:** who is Commander / Comms lead / Scribe / Responders on this incident.
- **Updates:** text, author, time, status and severity at the time.
- **Notes:** text, author, time.
- **Action items:** title, owner, priority, due time, type, status, created by/time.
- **Timeline entries:** time, person, what happened (generated automatically).
- **Write-up:** the fields in 5.8, status (Draft/Final), edit history.
- **Skill use record:** which skill was used, by whom, when, on which incident, and whether the result was accepted (shown on the timeline when accepted).

---

## 7. Rules and Edge Cases

Each row: *the situation* → *what the app should do*. "Must" edge cases are expected in the build; "Defer" are acknowledged and consciously left for later.

### 7.1 Declaring
| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E1 | Required field missing (title, description, severity, system) | Block submission; show which field is missing in plain words | Must |
| E2 | A similar active incident already exists for the same system | Warning with link to the existing incident; user may continue | Must |
| E3 | Responder declares; no Commander exists | Incident created with "⚠ Commander needed" banner; any Commander can take command | Must |
| E4 | Declarer double-clicks the submit button | Only one incident is created | Must |
| E5 | Very long title/description pasted | Accept up to a sensible limit; show a counter; never break the layout | Should |
| E6 | Viewer tries to declare (e.g., via a direct link) | Refused with a friendly message | Must |
| E7 | Unsure about severity at 3 a.m. | Plain-language definition next to each level; severity is easily changed later | Must |

### 7.2 During the incident
| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E8 | Two people edit the same thing at the same time | Last save wins; **both changes are logged** in the timeline so nothing is silently lost | Must |
| E9 | Someone is looking at an incident while another changes status/severity | Screen updates live (or at the latest on next action); no stale "you can still do X" buttons | Must |
| E10 | Severity raised/lowered repeatedly | Each change logged; write-up shows highest severity reached | Must |
| E11 | Status moved backwards (fix failed) | Allowed for Commander; logged | Must |
| E12 | Commander is unreachable / shift change | Another Commander can **take command**; the change is logged. (A formal handover with acknowledgement is deferred.) | Must (take command) / Defer (handover) |
| E13 | Responder assigned an action/role but isn't actually available | Commander can reassign instantly; old owner stays visible in the timeline | Must |
| E14 | The user who owns actions is removed/inactive | Not in this version (users are fixed); noted for later | Defer |
| E15 | A note/update contains a mistake (typo, wrong info, sensitive info pasted) | Edit or **withdraw** it; original remains in history (audit) | Must |
| E16 | Update posted with no one reading the app | "Copy update" lets the poster paste it to chat/email | Must |
| E17 | "Next update due" passes without an update | Marker shows "Update overdue" on card and incident page | Should |
| E18 | Action due time is in the past | Marked "Overdue" | Should |
| E19 | Time zones | All times shown in the viewer's local time with a clear indicator of which zone; the stored order of events is always correct | Should |
| E20 | Someone tries to do something while signed out / session expired | Return to sign-in; no work silently lost where possible (e.g., keep the text typed) | Should |
| E21 | Poor/lost connection while posting an update | Clear message "Not sent"; the typed text is not lost | Should |

### 7.3 Resolving, reopening, documenting
| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E22 | Resolve while incident actions still open | Warning + confirm; open ones stay open and are flagged in the write-up | Must |
| E23 | Resolve while only follow-ups open | No warning; follow-ups stay open and remain visible | Must |
| E24 | Resolve with no updates ever posted | Allowed, but prompt: "No update has been posted. Add a final update?" | Should |
| E25 | Incident recurs after Resolved | Commander reopens; timeline shows resolved → reopened; counts as one story | Should |
| E26 | A resolved incident is changed by someone | Responders can only add to the write-up and follow-ups; status/severity locked unless reopened | Must |
| E27 | Write-up opened for an unresolved incident | Allowed to view/draft, with a clear "incident still active" notice | Should |
| E28 | Write-up is saved as Final then edited | Allowed; edit is logged with who/when | Should |
| E29 | Incident resolved in a few minutes (a false alarm) | Allowed; a **"False alarm"** note can be written in the summary (no special status needed) | Should |
| E30 | Two people declared the same outage and both stay open | Warning at creation only. **Merging duplicates is deferred** | Defer |

### 7.4 People and access
| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E31 | Wrong sign-in details | Plain error; no hint about which part was wrong | Must |
| E32 | Viewer sees edit controls | Never; controls are hidden **and** blocked | Must |
| E33 | An incident has no Scribe / Comms lead assigned | Shown as "Unassigned" (not an error); Commander can assign any time | Must |
| E34 | Same person holds multiple incident roles | Allowed (common in small teams) | Must |
| E35 | One person is Commander on two incidents at once | Allowed; a small notice "also commanding: [other incident]" is nice to have | Could |

### 7.5 Data and display
| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E36 | No incidents at all | Friendly empty state: "No active incidents 🎉" with the Declare button | Must |
| E37 | Many active incidents | Dashboard stays scannable (sorted by severity, then recency) | Should |
| E38 | Very long timeline | Easy scrolling; jump to latest; optional filter (updates only / actions only) | Should |
| E39 | Small screen (phone) | Single-column layout, big tap targets, key info at top; timeline and actions reachable without sideways scrolling | Must |
| E40 | Sensitive information typed into notes/updates | Out of scope to detect; show a gentle reminder near the update box: "Don't paste passwords or customer personal data" | Could |
| E41 | Page refreshed mid-way | Everything is still there (the data is stored, not lost) | Must |

---

## 8. Screens

1. **Sign-in**
2. **Dashboard**: Active incidents, Past incidents, Declare button, signed-in person and role.
3. **Declare incident** (form; can be a popup).
4. **Incident page**: header summary; sections: People · What's broken · Updates · Actions · Timeline (tabs or stacked sections on mobile).
5. **Post-incident write-up**: auto facts + form + timeline (may be a section/tab of the incident page).

---

## 9. Look and Feel and Ease of Use

- Calm, clean and **high contrast**. Lots of white space; avoid clutter and decorative extras.
- **Severity colour-coding** everywhere it appears: SEV1 red, SEV2 orange, SEV3 yellow, SEV4 blue. **Never rely on colour alone**: always show the label ("SEV1 · Critical") too.
- Status shown as a clear step indicator (Investigating → Identified → Monitoring → Resolved) with the current step highlighted.
- The three most important things (what's wrong, how bad, who's in charge) are visible **without scrolling**.
- Plain language; no jargon. Buttons say what they do ("Post update", "Take command", "Mark done").
- Every time is shown with a "x min ago" and the exact time on hover/tap.
- Large tap targets; works on a phone browser (laptop is the main target).
- Confirmation only where mistakes are costly (resolve with open actions, withdraw, reopen), not for everyday actions.
- Accessible basics: readable font sizes, keyboard-friendly forms, clear focus.

---

## 10. Sample Data to Pre-load

**People (one per role, five total)**
| Name | Account role |
|---|---|
| Priya Nair | Incident Commander |
| Arjun Mehta | Incident Commander (second commander, for "take command" demo) |
| Meera Iyer | Responder |
| Karan Shah | Responder |
| Neha Kapoor | Viewer (leadership) |

**Systems (six)** with owner team and on-call contact
Payments (Payments Team), Login/Accounts (Identity Team), Search (Discovery Team), Notifications (Messaging Team), Database/Storage (Platform Team), Website/Frontend (Web Team). Each with a named on-call person and a contact detail (fictional).

**Incidents**
1. **Resolved (past):** "Search results slow for some users" · SEV3 · resolved in ~45 min · full timeline, a few updates, one follow-up, finished write-up.
2. **Active (live):** "Checkout payments failing" · SEV1 · status *Identified* · Payments + Database affected · Priya is Commander · a few updates, notes, 4–5 actions (mix of done / in progress / overdue, plus one follow-up) · one "next update due" soon.

> Sample sign-in details are to be shown on the sign-in screen for demo purposes only (clearly marked as demo).

---

## 11. Out of Scope for This Version

Deliberately **not** included (say these out loud in the demo as "next steps"):
- Real email / Slack / SMS / phone alerts and paging.
- Connecting to monitoring tools or auto-creating incidents from alerts.
- Public customer-facing status page.
- Company single sign-on, self-registration, password reset, adding/removing users from the app.
- Merging duplicate incidents; linking incidents to each other.
- Formal commander handover with acknowledgement.
- File/screenshot attachments.
- Charts, analytics, reports across incidents (e.g., average resolution time).
- Exporting write-ups to PDF/Word (a print-friendly view is a "Could").
- Multiple companies/teams (single team only).
- Chat inside the app (updates and notes only).
- Skills that act by themselves (posting, assigning or changing anything without a person confirming).
- Skills that sit outside the incident app (e.g., reading company chat or monitoring tools automatically).
- Learning/patterns across incidents (SK19) and a screen for managing or creating skills inside the app.

---

## 12. Skills (Reusable Assistant Helpers)

### 12.1 What a "skill" means here

A **skill** is a small, named helper with **one clear job**. It takes in what the app already knows about an incident, follows consistent rules, and hands back something useful: a draft, a summary, a suggestion or a check. Skills are **reusable**: the same skill can be offered from several places in the app and works on every incident.

Each skill is described in the same simple way (a **skill card**), so that new skills can be added later without rethinking everything:

| Card field | Meaning |
|---|---|
| **Name** | A plain-language name people recognise (e.g., "Draft update"). |
| **Job** | The one thing it does. |
| **When it's offered** | The place in the app / moment where the button or prompt appears. |
| **What it uses** | The information from the incident it reads. |
| **What it gives back** | The exact shape of the result. |
| **Who can use it** | Which roles. |
| **Rules** | What it must and must not do. |

### 12.2 Rules every skill must follow

| # | Rule | Why |
|---|---|---|
| G1 | **Suggest, never act.** A skill never posts, saves, assigns, changes severity/status or creates an action on its own. A person reviews and confirms. | Humans stay in charge during a crisis. |
| G2 | **Use only what is in the incident.** Never invent facts, causes, numbers or times. Where something is unknown, say "Not known yet". | A wrong statement during an outage can mislead the team and customers. |
| G3 | **Clearly labelled.** Output is marked "Drafted by assistant" until a person accepts it. Once posted, the person is the author, with a small "assistant-drafted" tag. | Honest record; people know what to double-check. |
| G4 | **Always editable and discardable.** The person can edit, discard or ask for another version. | Skills are a starting point. |
| G5 | **Recorded on the timeline.** When a skill's output is accepted (posted, saved, created), the timeline notes who used which skill. | Complete, trustworthy history. |
| G6 | **Respect roles.** Viewers can only use read-only skills (those marked "all roles" below). | Same permissions as everywhere else in the app. |
| G7 | **Never in the way.** If a skill is slow or unavailable, the app works exactly as before and shows a friendly message. A skill never blocks declaring, updating, resolving or documenting. | The core job must not depend on helpers. |
| G8 | **Calm, plain, blame-free wording.** No jargon in outward-facing text, no guessing at causes, no naming individuals as at fault. | Safe to forward to leadership or customers. |
| G9 | **Predictable format.** The same skill always produces the same structure. | Easy to scan; easy to trust; reusable. |
| G10 | **Protect sensitive information.** Outward-facing drafts must not include passwords, secrets or customer personal data; the person is warned if any appears in the input. | Safety and privacy. |
| G11 | **Quick.** A result should come back fast enough to be useful mid-incident; show that it's working. | Responders have no time to wait. |
| G12 | **Reusable everywhere.** One skill, many entry points; works across all incidents and for all affected systems. | Avoids duplication and keeps behaviour consistent. |

### 12.3 Skill catalogue: where skills can be created

Priority key: **M** = Must (first skills to deliver), **S** = Should, **C** = Could, **L** = Later.

#### A. Coordinate people

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK01 | **Severity advisor** | Reads the title, description, impact and affected systems and **suggests a severity** (SEV1–4) with a one-line reason, using the definitions in Section 4. | Declare-incident form ("Suggest severity"); incident page when impact text changes | Commander, Responder | S |
| SK02 | **Who to pull in** | From the affected systems, suggests the **owning teams and on-call contacts** to involve and **who could fill open incident roles** (Comms lead, Scribe). | Incident page → People section ("Suggest people") | Commander, Responder | S |
| SK03 | **Catch me up** | Gives a **short briefing**: what's wrong, how bad, current status, what's been found and tried, who's doing what, what's open, time of last update. Useful for anyone joining late, taking command, or returning from a break. | Prominent button at the top of every incident page | **All roles** | **M** |
| SK04 | **Staffing check** | Notices when an incident has no Commander, Scribe or Comms lead (or the same person holds everything) for a while, and **nudges** the Commander. | Banner on the incident page | Commander, Responder | C |

#### B. Understand what's broken

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK05 | **Impact statement writer** | Turns rough symptoms into a **clear, plain-language customer-impact sentence** ("Customers cannot complete payments; browsing is unaffected"). | Declare form and incident page next to the impact field | Commander, Responder | S |
| SK06 | **Similar past incidents** | Finds **earlier incidents with similar symptoms or systems** and shows what was found, the fix, and the lessons from their write-up. Complements the duplicate warning (FR-14). | Declare form; incident page ("Seen this before?") | Commander, Responder | S |
| SK07 | **Investigation prompts** | Offers a short **checklist of useful questions** for the current stage and affected system (e.g., "What changed recently?" "Is it all customers or some?" "Has it happened before?"). | Incident page → What's broken ("Need ideas?") | Commander, Responder | C |
| SK08 | **Note tidy-up** | Rewrites a rough, hurried note into a **clear, readable one** without changing its meaning; the original stays viewable. | Next to the note box | Commander, Responder | C |

#### C. Communicate updates

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK09 | **Draft update** | Writes a **ready-to-review update** from everything new since the last one, in a chosen **audience style**: *Team* (detailed), *Leadership* (short, impact-focused), *Customer-facing* (plain, no internal detail). | Update box ("Draft update"); also offered after a status or severity change (FR-29) | Commander, Responder | **M** |
| SK10 | **Update check** | Reviews a drafted or typed update before posting and flags: missing **next-update time**, missing **impact**, **speculation or blame**, **jargon** (for outward-facing), or **sensitive information**. | Just before "Post update" | Commander, Responder | S |
| SK11 | **Resolution announcement** | Drafts the **"all clear" message**: what was wrong, what fixed it, current state, what happens next. | On resolving an incident | Commander, Responder | S |
| SK12 | **Update reminder** | Suggests "It's been X minutes since the last update" and **pre-fills a draft** when the next-update time is near or passed (links to FR-28). | Incident card and page | Commander, Responder | C |

#### D. Track actions

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK13 | **Action extractor** | Reads pasted notes or chat text and **proposes action items** (title, suggested owner if named, priority, type) for the person to accept one by one. | Actions section ("Paste notes to find actions") | Commander, Responder | S |
| SK14 | **Follow-up suggester** | After a cause is known, suggests **follow-up actions to prevent a repeat** (not urgent fixes). | Resolve step; write-up | Commander, Responder | S |
| SK15 | **Action chaser** | Summarises **overdue, unowned and stuck** actions and suggests who to ask. | Actions section header; dashboard card | Commander, Responder | C |

#### E. Document what happened

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK16 | **Timeline narrative** | Turns the raw timeline into a **short readable story** ("At 14:02… by 14:20… fixed at 15:10…"). | Timeline section; write-up | **All roles** | S |
| SK17 | **Write-up drafter** | **Pre-fills the post-incident write-up** (summary, customer impact, what went well, what could be better, suggested follow-ups) from the incident record. | Write-up screen ("Draft write-up") | Commander, Responder | **M** |
| SK18 | **Leadership summary** | Produces a **one-paragraph summary** of an incident for leaders: impact, duration, cause (if known), what's being done to prevent a repeat. | Incident page and write-up | **All roles** | S |
| SK19 | **Patterns across incidents** | Notices **recurring systems, causes or themes** across past incidents. | Past-incidents view | Commander | L |

#### F. Cross-cutting

| ID | Skill | Job | Where it's offered | Who | Pri |
|---|---|---|---|---|---|
| SK20 | **Sensitive-information check** | Warns when text contains what looks like **passwords, access keys or customer personal details** before it is posted or shared. Supports edge case E40. | Any free-text box (updates, notes, write-up) | Commander, Responder | S |

**Recommended first three skills (the minimum that makes the idea visible):** SK09 Draft update · SK03 Catch me up · SK17 Write-up drafter. If more are possible, follow with SK01, SK10, SK13.

### 12.4 Detailed cards for the first three skills

#### SK09: Draft update
- **Offered:** next to the update box; also suggested after a status or severity change.
- **Person picks:** the audience (Team / Leadership / Customer-facing).
- **Uses:** current status and severity, affected systems, customer impact, notes and actions added since the last update, the previous update, "next update due".
- **Gives back:** a short draft in this order: **What's happening → Who/what is affected → What we're doing → What we don't know yet → When the next update is.**
- **Good looks like:** Leadership ≈ 3–4 sentences; Customer-facing has no internal system names or blame; always ends with a next-update time (blank placeholder if not set); doesn't repeat the previous update word for word.
- **Example (Leadership style):**
  > 🔴 **SEV1: Checkout payments failing (Identified).** Customers cannot complete purchases; browsing is unaffected. The cause has been identified as a faulty database change and the team is rolling it back. We don't yet know how many orders were affected. Next update by 15:00.
- **Never:** guess a cause, promise a fix time that nobody gave, or post by itself.

#### SK03: Catch me up
- **Offered:** one prominent button at the top of every incident page; also shown automatically to someone who has just taken command.
- **Uses:** the entire incident record.
- **Gives back:** a briefing that can be read in about 30 seconds: **What's wrong · How bad · Where we are (status) · What's been found/tried · Who's doing what · What's still open · Last update and when.**
- **Good looks like:** current state first, history second; open action count and any overdue items named; people referred to by name and role.
- **Never:** hides the severity, leaves out that no Commander is assigned, or makes up missing details.

#### SK17: Write-up drafter
- **Offered:** on the write-up screen as "Draft write-up".
- **Uses:** timeline, updates, notes, actions (including follow-ups), systems, durations, highest severity reached.
- **Gives back:** a draft for **Summary, Customer impact, What went well, What could be better, Suggested follow-ups**. **Root cause** is filled in only if it was stated in a note or update; otherwise it says "**Not stated: please complete**".
- **Good looks like:** factual, in time order, blame-free, and fields that need a human judgement are visibly marked "Needs your confirmation".
- **Never:** invents a root cause or lessons the team did not record.

### 12.5 Skill edge cases

| # | Situation | Expected behaviour | Priority |
|---|---|---|---|
| SE1 | Not enough information in the incident (just declared, almost empty) | Skill says what's missing ("No findings recorded yet") and still gives a minimal, honest result | Must |
| SE2 | Output is wrong or misleading | Person edits or discards; nothing is posted without confirmation (G1); a "Regenerate" option exists | Must |
| SE3 | Skill is slow or unavailable | Friendly message; manual route stays fully available (G7) | Must |
| SE4 | Notes contain conflicting theories | Skill lists them as competing possibilities; it does not pick one | Must |
| SE5 | Sensitive information appears in notes or the draft | Warn before posting; outward-facing drafts leave it out | Should |
| SE6 | Incident changes while a draft is open (new status, new update) | Show "Incident has changed since this was drafted: refresh?" | Should |
| SE7 | Two people use the same skill at once | Each gets their own draft; whichever is posted is logged; the other can still be discarded | Should |
| SE8 | Person requests the same skill repeatedly | Allowed; the previous result remains available until discarded | Should |
| SE9 | Customer-facing draft | Copy-only. It never leaves the app by itself (consistent with the no-real-notifications rule) | Must |
| SE10 | Viewer tries a restricted skill | Button not shown and the action is refused if attempted | Must |
| SE11 | Severity advisor disagrees with the Commander's choice | It's advice only; the Commander's choice stands; no repeated nagging | Must |
| SE12 | Draft update when nothing has changed since the last update | Skill says "No change since last update" and offers a short "still investigating" message | Should |
| SE13 | Action extractor proposes something already on the list | Flag as a possible duplicate; person decides | Should |
| SE14 | Action extractor can't tell who the owner is | Leave "Unassigned"; never guess a person | Must |
| SE15 | Similar-incident skill finds nothing | Say so plainly ("No similar past incidents") | Should |
| SE16 | Incident already Resolved | Update skills only offer the **resolution announcement**; write-up and summary skills remain available | Should |
| SE17 | Update contains a promise ("fixed by 3 pm") nobody recorded | Update check flags it as unverified | Could |

### 12.6 How skills appear on screen

- Skills appear as **small, clearly labelled buttons** beside the thing they help with (e.g., "Draft update" by the update box); never as pop-ups that interrupt.
- Result appears in a **review panel** with *Use this*, *Edit*, *Try again*, *Discard*.
- Everything produced shows the **"Drafted by assistant"** tag until accepted.
- Viewers see only the read-only skills (SK03, SK16, SK18).
- A short **"Assistant" help hint** explains what each skill will use and what it will not do.

### 12.7 Keeping skills easy to grow

- New skills are added by filling in a **skill card** (Section 12.1); nothing else in the app needs rethinking.
- A skill must always be useful on its own and never be required to complete any step.
- Each skill's **name, job and rules** are kept in one list so the team can review them together.

### 12.8 Skills delivered in this version (decision)

Not every helper is worth building. To keep the app focused, **six skills are delivered**; the other catalogue entries stay documented but are **not built** unless the team later decides otherwise.

| Delivered | Skill | Why it earns its place |
|---|---|---|
| SK03 | Catch me up | Saves the most time; anyone joining late, including leadership, gets the state in 30 seconds |
| SK09 | Draft update | Writing clear updates under stress is slow and error-prone |
| SK17 | Write-up drafter | Turns the record into a pre-filled write-up without inventing causes |
| SK01 | Severity advisor | Helps when unsure at the moment of declaring |
| SK13 | Action extractor | Turns messy pasted notes into trackable actions |
| SK20 | Sensitive-information check | Prevents secrets or personal data landing in a shared record |

**Not built for now:** SK02, SK04, SK05, SK06, SK07, SK08, SK10, SK11, SK12, SK14, SK15, SK16, SK18 (and SK19, already Later). Most are things a person does in seconds, or repeat what another feature already shows.

The six delivered skills are written as ready-to-use skill files in the project folder `.claude/skills/` (catch-me-up, draft-update, draft-writeup, suggest-severity, extract-actions, check-sensitive-info).

---

## 13. Suggested Build Order

A guide to protect the demo: finish each phase *before* starting the next; cut from the bottom if behind.

| Phase | Block | Contains |
|---|---|---|
| 1 | Setup and sample data | Users, systems, two demo incidents |
| 2 | Sign-in and roles + dashboard | FR-1–11 |
| 3 | Declare incident + incident page header | FR-12–16, summary |
| 4 | Updates, notes, actions, people/roles, timeline | FR-17–37 |
| 5 | Status/severity changes, resolve (with warning), audit/withdraw | FR-38–43, FR-50–51 |
| 6 | Write-up with auto facts | FR-45–48 |
| 7 | **First three skills**: Draft update (SK09), Catch me up (SK03), Write-up drafter (SK17), with the common rules G1–G12 | Section 12 |
| 8 | Polish: mobile layout, empty states, colours, copy-update helper checks, live updating | Sections 9, E36–E41 |
| 9 | Run through the demo script below; fix only breakages | Section 14 |

**Skills order if more can be added:** SK01 Severity advisor → SK10 Update check → SK13 Action extractor → SK11 Resolution announcement → SK16 Timeline narrative → the rest of the Should items.

**First to cut if short on effort:** FR-9 search, FR-28 overdue update marker, FR-44 reopen, FR-49 print view, E35, E17–E21, and all skills marked C.

---

## 14. Acceptance Checklist / Demo Script

The app is "done" when this can be walked through with **no errors**:

1. Sign in as **Meera (Responder)** → dashboard shows the live SEV1 incident first and the past incident below.
2. Meera **declares** a new incident, picks Payments → sees the *similar active incident* warning → continues anyway → incident created with "⚠ Commander needed".
3. Sign in as **Arjun (Commander)** → **takes command** of it; changes severity SEV3 → SEV2 → the timeline records it.
4. Arjun assigns Karan as Scribe and Meera as Communications lead.
5. Meera posts an **update**, clicks **Copy update** and the message is ready to paste.
6. Karan adds a **note** and creates two actions (one incident action, one follow-up) with owners, priority and due times.
7. Meera tries to change severity → **not allowed**.
8. Sign in as **Neha (Viewer)** → can see everything, sees **no** edit/post/declare controls.
9. While Arjun changes status, Neha's screen **updates without a manual refresh** (two windows side by side).
10. Arjun tries to **Resolve** with an incident action still open → **warning** → confirms → incident resolved; duration recorded.
11. Follow-up action remains open, and no warning appeared for it.
12. Team fills in the **write-up** (auto-facts pre-filled) → saves Draft → marks Final.
13. A wrong note is **withdrawn** → appears struck-through with who/when; original still visible.
14. Refresh the page → everything is still there.
15. Open the app on a **phone-sized** window → readable and usable.

**Skills**

16. As Meera, click **Catch me up** on the live SEV1 incident → a short briefing appears that includes status, who's doing what, and open actions. Neha (Viewer) can use it too.
17. Meera clicks **Draft update**, picks *Leadership* → a short draft appears, labelled "Drafted by assistant", ending with a next-update time → she edits one line and posts → the timeline shows it was assistant-drafted and who posted it.
18. Meera picks *Customer-facing* → the draft has no internal jargon or blame, and it is copy-only.
19. On the resolved incident, **Draft write-up** pre-fills the sections; Root cause says "Not stated: please complete" because none was recorded; the rest is marked "Needs your confirmation".
20. Neha (Viewer) does **not** see Draft update or Draft write-up.
21. With the skills made unavailable, every normal step above still works.

---

## 15. Assumptions I Made (you didn't explicitly answer these: please confirm or change)

| # | Assumption | Why |
|---|---|---|
| A1 | "Only the commander can change severity/status/assignments" means **any user with the Commander account role**, not only the one assigned to that incident. | Keeps "take command" and shift changes simple. |
| A2 | Only people with the **Commander account role** can hold the incident **Commander** role. Other incident roles (Comms lead, Scribe, Responder) can be held by Commanders or Responders. Viewers hold no incident roles. | Avoids a read-only person being "in charge". |
| A3 | Accounts are fixed/pre-created (the five sample users). No admin screen. | Time. |
| A4 | Several systems may be affected by one incident; at least one is required. | Real outages span systems. |
| A5 | Any Responder may update the status of any action (not only their own). | Under stress, whoever finishes the work should be able to tick it off; changes are logged. |
| A6 | Status can move backwards (Commander only). | Fixes fail. |
| A7 | Resolved incidents are read-only except the write-up and follow-up actions, until reopened. | Protects the record. |
| A8 | "Withdraw" (strike-through, still visible) is the way to "delete". | Matches "nothing deleted". |
| A9 | Severity and status changes **suggest** an update but don't force one. | Don't slow the team down. |
| A10 | Times shown in each viewer's local time. | Distributed teams. |
| A11 | Demo logins are visible on the sign-in screen. | For demo speed; not for real use. |
| A12 | The incident **title** can be edited by Commander/Responders (logged). | Titles often need clarifying mid-incident. |
| A13 | "Skills" means reusable assistant helpers (draft, summarise, suggest, check) described by a simple skill card, as in Section 12, not a feature that runs on its own. | Matches how you described them; please correct if you meant something different. |
| A14 | Skills only suggest; a person always reviews and confirms. | Safe during an outage. |
| A15 | Viewers can use only read-only skills (Catch me up, Timeline narrative, Leadership summary). | Consistent with read-only access. |
| A16 | The first three skills delivered are Draft update, Catch me up and Write-up drafter. | They cover communicate, coordinate and document, the visible heart of the app. |
| A17 | Skill output stays inside the app (copy-only); nothing is sent outside. | Matches the no-real-notifications rule. |

---

## 16. Still-Open Questions (answer if you can; otherwise I'll go with the assumption in brackets)

1. **Time zone:** Is one team in one time zone? *(Local time per viewer.)*
2. **Real names:** Should sample people/systems use fictional or real team names? *(Fictional.)*
3. **Title for the app / team name** to show in the header? *(Plain "Incident Response" name; you can supply a team name.)*
4. **Demo audience:** Who is judging and what matters most to them: depth of features, polish, or edge-case handling? *(Balanced; polish plus the demo script above.)*
5. **Write-up sections:** Does your team already use a standard post-mortem template whose headings we should copy? *(The headings in FR-46.)*
6. **Severity definitions:** Does your company have official wording for SEV1–4 we should use instead of mine in Section 4? *(Section 4 wording.)*
7. **"Update overdue" rule:** Is there a standard expected update frequency (e.g., SEV1 every 30 min)? *(Commander sets it manually per incident.)*
8. **Limits:** Is there any rule about how long incident data must be kept or who may *not* see it (e.g., security incidents hidden from most staff)? *(Everyone signed in sees everything.)*
9. **Skills:** Which 3–5 skills matter most to you or your audience? *(SK09 Draft update, SK03 Catch me up, SK17 Write-up drafter first.)*
10. **Skills, audiences:** Do you want the three audience styles for updates (Team / Leadership / Customer-facing) or fewer? *(All three.)*
11. **Skills, tone:** Any wording rules your company uses for outward-facing messages (e.g., phrases to avoid or always include)? *(Calm, plain, blame-free.)*
12. **Skills, scope:** Should skills be available only inside incidents, or also on the dashboard (e.g., summarise all active incidents for leadership)? *(Inside incidents only; dashboard summary is a possible later add.)*
