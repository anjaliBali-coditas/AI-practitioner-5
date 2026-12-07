# Spec: Module 01, Foundation & Sample Data

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 1 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
This module is the single source of the shared vocabulary (roles, severities, statuses, action choices) and of the starting data (five people, six systems, two demo incidents) that every other module uses. The app must open already populated, so it looks alive straight away. It has no screens of its own; its content appears on the Dashboard, the Incident page and the Write-up.

## 2. Requirements covered
- Sections 3.1 (account roles), 3.2 (incident roles), 4 (key terms and severity wording), 6 (information the app holds), 10 (sample data)
- FR-30 (the choices for action priority, type and status are defined here)
- Edge case E41 (page refreshed mid-way)
- Assumptions A3 (accounts are fixed), A4 (several systems, at least one required), A11 (demo logins visible on sign-in)

## 3. Who can do what
| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| See the sample people, systems and incidents | Yes | Yes | Yes | Everyone signed in sees everything (Section 3.3, first row). |
| Change the fixed lists (roles, severities, statuses, action choices) | No | No | No | Fixed for this version. |
| Add, remove or edit people or systems in the app | No | No | No | Out of scope (Section 11, A3). |
| Add to the sample incidents (updates, notes, actions) | Per other modules | Per other modules | No | Same rules as any incident; this module adds no extra rights. |

## 4. Information used
### 4.1 Fixed lists (defined only here)
| List | Values |
|---|---|
| Account roles | Incident Commander, Responder, Viewer |
| Incident roles | Commander, Communications lead, Scribe, Responder(s). Each of the first three is held by one named person or shown "Unassigned"; Responders can be several. |
| Status order | Investigating, Identified, Monitoring, Resolved |
| Action status | To do, In progress, Done |
| Action priority | High, Medium, Low |
| Action type | Incident action, Follow-up |
| Write-up status | Draft, Final |

### 4.2 Severity wording and colours (one source, reused everywhere)
| Label shown | Colour | Definition (Section 4) |
|---|---|---|
| SEV1 · Critical | Red | Whole service or most customers down, data loss or security breach. All hands. |
| SEV2 · Major | Orange | An important feature is down or badly degraded for many customers. |
| SEV3 · Minor | Yellow | Limited impact or a workaround exists. |
| SEV4 · Low | Blue | Little or no customer impact (cosmetic, internal-only). |

### 4.3 Information held (Section 6)
| Field group | Fields | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|---|
| Person | Name, account role, sign-in details | All | Five fixed people | Nobody in the app | Sign-in details are shown on the sign-in screen (A11). |
| System | Name, owning team, on-call contact (name + how to reach them) | All | Six fixed systems | Nobody in the app | Contact details are fictional. |
| Incident | Title, description, severity, status, affected systems, customer impact, reported by, declared time, resolved time, times reopened, next update due | Title, description, severity, status, systems, reported by, declared time; the rest optional | Title 120 characters, description 2000, customer impact 500 (all proposed; used by Module 05) | Per Modules 06 to 11 | At least one affected system (A4). |
| Incident roles | Commander, Communications lead, Scribe, Responders | Optional | Several responders allowed | Commander (Module 06) | One person may hold several roles. |
| Update / Note | Text, author, time (update also: status and severity at that time) | Text | Limits set by Modules 07 and 08 | Per those modules | |
| Action item | Title, owner, priority, due time, type, status, created by and time | Title, owner, priority, type, status | Due time optional | Per Module 09 | |
| Timeline entry | Time, person, what happened | All | Created automatically | Nobody (append-only) | Owned by Module 03. |
| Write-up | Fields from FR-46, status, edit history | | | Per Module 12 | |
| Skill-use record | Skill, person, time, incident, accepted or not | | | Created automatically | Owned by Module 15. |

### 4.4 Sample data in full (proposed details, fictional)
**People**
| Name | Account role | Sign-in name |
|---|---|---|
| Priya Nair | Incident Commander | priya |
| Arjun Mehta | Incident Commander | arjun |
| Meera Iyer | Responder | meera |
| Karan Shah | Responder | karan |
| Neha Kapoor | Viewer | neha |

**Systems**
| System | Owning team | On-call contact |
|---|---|---|
| Payments | Payments Team | Rohan Desai, rohan.desai@example.com, +91 90000 00001 |
| Login/Accounts | Identity Team | Sana Qureshi, sana.qureshi@example.com, +91 90000 00002 |
| Search | Discovery Team | Vikram Rao, vikram.rao@example.com, +91 90000 00003 |
| Notifications | Messaging Team | Divya Menon, divya.menon@example.com, +91 90000 00004 |
| Database/Storage | Platform Team | Aditya Kulkarni, aditya.kulkarni@example.com, +91 90000 00005 |
| Website/Frontend | Web Team | Isha Patel, isha.patel@example.com, +91 90000 00006 |

**Incident 1 (live): Checkout payments failing**
- SEV1 · Critical, status Identified, declared about 100 minutes before first open, reported by Meera (raised from SEV2 to SEV1 by Priya).
- Description: "Customers see an error when they pay at checkout." Customer impact: "Customers cannot complete payments; browsing is unaffected."
- Systems: Payments, Database/Storage. Roles: Commander Priya; Communications lead Meera; Scribe Karan; Responders Meera and Karan.
- Updates: three (the latest ends with a next update due time), notes: two. Next update due about 15 minutes after first open.
- Actions: (1) Roll back the database change, Karan, High, Incident action, In progress, due in 20 minutes; (2) Confirm the payment provider is receiving requests, Priya, Medium, Incident action, Done; (3) Prepare a list of affected orders, Meera, High, Incident action, To do, due 15 minutes ago (overdue); (4) Check checkout error rates after the rollback, Meera, Medium, Incident action, In progress, due in 30 minutes; (5) Add a safety check before database changes go live, Karan, Medium, Follow-up, To do, no due time. Header count: "2 open · 2 in progress · 1 done".

**Incident 2 (resolved): Search results slow for some users**
- SEV3 · Minor, systems: Search; reported by Karan; Commander Arjun; Communications lead Meera; Scribe Karan; Responders Karan and Meera. Declared 3 days before first open, resolved about 45 minutes later, never reopened.
- Three updates, two notes, one follow-up ("Add an alert for slow search responses", Karan, Medium, To do), Final write-up.

## 5. User flows
**Flow A: First open (any role)**
1. A person opens the app for the first time.
2. The app already holds the five people, six systems and two incidents. Nothing needs to be set up.
3. After signing in (Module 02), the person sees the live SEV1 incident first and the resolved SEV3 incident under Past incidents.

**Flow B: Refresh or return later**
1. A person refreshes the page or closes and reopens the app.
2. Everything is as it was, including anything people added since the first open (E41).

**Alternative / failure paths**
- If the starting data were somehow missing, the app must still not show a broken screen. It would show the Dashboard empty state (Module 04) rather than an error. This is a safety net; it must not happen on a normal first open.

## 6. Screens and content
This module has no screen. Where its content appears:
- **Sign-in screen (Module 02):** the five people with role, sign-in name and password, marked as demo.
- **Dashboard (Module 04):** both sample incidents with severity badge, status, systems, commander, latest update.
- **Incident page (Modules 06 to 09):** roles, systems with owner team and on-call contact, updates, notes, actions, timeline.
- **Write-up (Module 12):** the finished write-up of the resolved incident.
- **Phone-size screen:** nothing special here; the other modules handle layout.

## 7. Wording
| Where | Wording |
|---|---|
| Severity labels | SEV1 · Critical, SEV2 · Major, SEV3 · Minor, SEV4 · Low (always text plus colour) |
| Status labels | Investigating, Identified, Monitoring, Resolved |
| Unfilled role | Unassigned |
| Account role names | Incident Commander, Responder, Viewer |
| Demo marking on sign-in | "Demo sign-ins: for demonstration only" (proposed; shown by Module 02) |

## 8. Business rules
1. There are exactly five people: Priya Nair (Incident Commander), Arjun Mehta (Incident Commander), Meera Iyer (Responder), Karan Shah (Responder), Neha Kapoor (Viewer).
2. There are exactly six systems, each with an owning team and a named on-call contact with a contact detail.
3. Exactly two incidents exist on first open: one Resolved (SEV3) and one live (SEV1, Identified).
4. Severity names, definitions and colours exist in one place and every screen shows the same wording.
5. The status order is always Investigating, Identified, Monitoring, Resolved.
6. Other modules must reuse these lists; no module may show different severity wording or add its own status.
7. All sample data is fictional. No real company, person or contact detail is used.
8. Sample times are set relative to the moment the app is first opened (proposed), so that "x min ago" looks alive.
9. Both sample incidents carry a complete timeline in the same wording the app uses for new entries (Module 03).
10. Anything saved after first open survives a refresh (E41).

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E41 | Page refreshed mid-way | Sample data and anything added since is still there | Must |
| N1 | Someone opens the app on a second computer or phone | Same data everywhere, including the sample incidents (new, please confirm) | Should |
| N2 | The live sample incident is resolved during a demo | It moves to Past incidents; the Dashboard shows the empty state. No error (new, please confirm) | Should |
| N3 | The "next update due" time on the live incident passes during a demo | The overdue marker appears (Module 08 / 04); this is expected and useful to show (new, please confirm) | Could |

## 10. Timeline entries this module writes
None while the app runs. On first open it pre-loads the timelines of the two sample incidents (wording patterns from Module 03). Times are minutes before first open.

**Live incident, "Checkout payments failing"**
| When | Entry |
|---|---|
| -100 min | Incident declared by Meera at [time], severity SEV2 |
| -98 min | Priya took command |
| -96 min | Karan assigned as Scribe by Priya |
| -96 min | Meera assigned as Communications lead by Priya |
| -92 min | SEV2 → SEV1 by Priya |
| -90 min | Note added by Karan: Failed payments started shortly after a database change was applied. |
| -85 min | Update posted by Meera (first update) |
| -80 min | Action created: Roll back the database change |
| -70 min | Status changed from Investigating to Identified by Priya |
| -60 min | Update posted by Meera: We've identified the cause as a failed database change and are rolling back. |
| -50 min | Action done: Confirm the payment provider is receiving requests |
| -30 min | Update posted by Priya (third update, with a next update due time) |
| -15 min | Note added by Meera (progress on the rollback) |
| Later | Further entries for the other actions as listed in 4.4 |

**Resolved incident, "Search results slow for some users"** (declared 3 days before first open, resolved 45 min later, proposed)
Declared by Karan (SEV3) → Arjun took command → update → note → status Identified → update → status Monitoring → update → status Resolved by Arjun (total time 45 minutes) → follow-up action created → write-up saved as Draft by Arjun → write-up marked Final by Arjun.

## 11. Connections to other modules
- **Needs:** nothing.
- **Gives to Module 02:** the five people with roles and demo sign-in details.
- **Gives to Module 03:** the pre-loaded timelines (above) and the wording lists.
- **Gives to Modules 04 to 12:** severity, status and action lists; systems with team and on-call contact; both sample incidents.
- **Gives to Modules 13 and 14:** the storage expectation (nothing lost on refresh) and the severity colour rules.
- **Gives to Modules 15 to 20:** content for skills to read (see open point on the resolved incident's root cause).

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-01-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. **Five people.** Given a fresh first open, when the sign-in screen shows the demo list, then five people appear with the roles in 8.1. *Proves: Sec 10, A3.*
2. **Six systems.** Given the live incident page, when the systems section is viewed, then Payments and Database/Storage each show owner team and on-call contact; the other four systems show the same fields where they are listed (declare form or systems picker). *Proves: Sec 10, FR-21.*
3. **Live incident complete.** Given Priya's incident, when opened, then it shows SEV1 · Critical, status Identified, Payments and Database/Storage, Priya as Commander, three updates, at least two notes, five actions. *Proves: Sec 10.*
4. **Action mix.** Given the live incident's actions, then one is Done, two are In progress, two are To do (one overdue incident action, one follow-up). *Proves: Sec 10, FR-31, FR-34.*
5. **Next update due.** Given the live incident on first open, then a "next update due" time exists about 15 minutes ahead. *Proves: Sec 10.*
6. **Resolved incident complete.** Given the resolved sample, when opened, then it shows SEV3 · Minor, duration about 45 minutes, a few updates, one open follow-up, and a Final write-up. *Proves: Sec 10, FR-8.*
7. **Same severity wording everywhere.** Given the Dashboard, Declare form, Incident page and Write-up, then each shows "SEV1 · Critical" etc. with the same colour. *Proves: Sec 4, Sec 9.*
8. **Refresh keeps everything.** Given a person has added a note, when they refresh, then the note and all sample data are still there. *Proves: E41.*
9. **No empty first screen.** Given a first open, when the Dashboard appears, then it is not empty. *Proves: Module rule.*
10. **No user management.** Given any role, when looking for a way to add or remove people or systems, then none exists. *Proves: A3, Sec 11.*

## 13. Done when
- [ ] Five sample people exist, one of each role plus a second Commander.
- [ ] Six sample systems each show owner team and on-call contact.
- [ ] The live SEV1 incident and the resolved SEV3 incident both open and look complete.
- [ ] Severity names, definitions and colours appear identically wherever shown.
- [ ] A page refresh loses nothing (E41).
- [ ] Both sample timelines are pre-loaded in the standard wording.

## 14. Not part of this module
- Adding or removing users or systems in the app (Section 11)
- Real company data
- Any screen of its own
- Sign-in rules (Module 02) and timeline behaviour (Module 03)

## 15. Assumptions and Open points
**Assumptions**
- A3 Accounts are fixed; no admin screen.
- A4 An incident may affect several systems, at least one required.
- A11 Demo logins are visible on sign-in.

**Open points**
None yet, apart from these found while writing this spec:
1. **Conflict in the demo script (please confirm).** Section 10 says the resolved incident has a "finished write-up", but demo step 19 expects "Draft write-up" to say Root cause "Not stated: please complete". Proposed: the finished write-up has a root cause written by the team, but no sample note or update states a cause, so the skill still says "Not stated".
2. **Sign-in details (proposed).** Sign-in name is the first name in lower case (priya, arjun, meera, karan, neha); one shared demo password, "demo1234".
3. **Sample times (proposed).** Relative to first open. Is there a need to reset the sample data between demos? Not in the requirements, so not included.
