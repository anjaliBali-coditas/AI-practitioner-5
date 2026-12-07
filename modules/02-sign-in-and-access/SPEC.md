# Spec: Module 02, Sign-in & Access

| | |
|---|---|
| **Group** | Core |
| **Build phase** (Section 13) | 2 |
| **Priority** | Must |
| **Status** | Not started |
| **Test cases** | [TESTCASES.md](TESTCASES.md) |

## 1. Purpose
This module decides who you are and what you are allowed to do. It gives each person one of three roles, shows who is signed in on every screen, and makes sure the permissions table is obeyed everywhere: controls a person may not use are hidden, and the action is also refused if attempted another way. Every other module asks this module before offering or accepting an action.

## 2. Requirements covered
- FR-1 to FR-5 (Section 5.1)
- Section 3.3 (permissions table)
- Edge cases E6, E20, E31, E32
- Assumptions A1, A11 (A2 and A3 also apply)

## 3. Who can do what
This module owns the sign-in actions and enforces the whole permissions table (Section 3.3). The rows after "Sign out" are enforced here but carried out in the module named.

| Action | Commander | Responder | Viewer | Notes |
|---|:---:|:---:|:---:|---|
| Sign in with the demo accounts | Yes | Yes | Yes | Anyone with valid details. |
| Sign out | Yes | Yes | Yes | One click. |
| See own name and role in the header | Yes | Yes | Yes | On every screen except sign-in. |
| Sign in and view all incidents, updates, actions, timelines | Yes | Yes | Yes | |
| Declare a new incident | Yes | Yes | No | Module 05. |
| Post an update | Yes | Yes | No | Module 08. |
| Add notes / findings | Yes | Yes | No | Module 07. |
| Create an action item | Yes | Yes | No | Module 09. |
| Update an action's status | Yes | Yes | No | Responders: any action (A5). |
| Change severity | Yes | No | No | Any user with the Commander account role (A1). Module 10. |
| Change incident status | Yes | No | No | Module 10. |
| Assign people to incident roles / reassign actions | Yes | No | No | Modules 06, 09. |
| Reopen a resolved incident | Yes | No | No | Module 11. |
| Fill in the post-incident write-up | Yes | Yes | No | Module 12. |
| Use "Copy update" | Yes | Yes | Yes | |
| Use assistant skills that draft, suggest or check | Yes | Yes | No | Modules 15 to 20. |
| Use read-only skills (Catch me up, Timeline narrative, Leadership summary) | Yes | Yes | Yes | |
| Register, reset a password, add or remove users | No | No | No | Out of scope (FR-5, Section 11). |

## 4. Information used
| Field | Required? | Limits / default | Who can edit | Notes |
|---|---|---|---|---|
| Sign-in name | Yes | Up to 50 characters (proposed); not case sensitive (proposed) | Nobody (fixed accounts) | First name in lower case, e.g. priya. |
| Password | Yes | Up to 100 characters (proposed); hidden as typed | Nobody | One shared demo password (set in Module 01). |
| Person name | Fixed | Priya Nair, Arjun Mehta, Meera Iyer, Karan Shah, Neha Kapoor | Nobody | From Module 01. |
| Account role | Fixed | Incident Commander, Responder, Viewer | Nobody | Cannot be changed in the app. |
| Signed-in state | Automatic | Ends on sign-out or after 8 hours without activity (proposed) | System | |
| Page the person was trying to reach | Automatic | Kept until sign-in completes | System | Used to return the person after sign-in (proposed). |
| Text typed when sign-in expires | Automatic | Kept until the person signs in again | System | E20. |

## 5. User flows
**Flow A: Sign in (any role)**
1. The person opens the app and sees the sign-in screen.
2. They type their sign-in name and password, then press "Sign in".
3. They land on the Incident Dashboard (FR-2). If they were sent here while trying to open a specific page, they are taken to that page instead (proposed).
4. The header shows their name and role from now on (FR-3).

**Flow B: Sign out (any role)**
1. The person presses "Sign out" in the header.
2. They are returned to the sign-in screen with a short message. Nothing else is asked.

**Flow C: Forbidden action (Responder or Viewer)**
1. The person's screen never shows the control (FR-4).
2. If the action is attempted anyway (for example by opening a direct link or reusing an old screen), the app refuses it, shows a friendly message and changes nothing.

**Flow D: Viewer opens the Declare screen directly (E6)**
1. A Viewer opens the address of the declare form.
2. The app shows the refusal message with a "Back to dashboard" button. No form is shown.

**Flow E: Sign-in times out mid-task (E20)**
1. A person is typing an update when their sign-in has expired.
2. On sending, the app shows the sign-in screen with the message that their text is kept.
3. After signing in again, they return to the same page with the text restored (where possible).

**Failure paths**
- Wrong details: the app shows one plain error that does not say which part was wrong (E31). The sign-in name stays typed; the password is cleared.
- Empty fields: the app asks for both, in plain words.
- Someone changes a Commander's account role while they are signed in: not possible in this version (A3).

## 6. Screens and content
**Sign-in screen (top to bottom)**
1. App name "Incident Response" and a one-line welcome.
2. Sign-in name field, password field, "Sign in" button.
3. Error message area (shown only after a failed attempt), directly above the button.
4. "Demo sign-ins" panel, clearly marked as demo: a table of the five people with name, role, sign-in name and password.

**Header on every other screen**
- Left: app name (taps back to the Dashboard).
- Right: the signed-in person's name and role (for example "Priya Nair · Incident Commander") and a "Sign out" button. Always visible, never behind a menu.

**Refusal message (any forbidden attempt)**
- A calm box with the reason, the person's current role, and one button back to where they were.

**Phone-size screen**
- Single column; fields and buttons are full width with large tap targets.
- The demo panel moves below the form and each person is a stacked card.
- Header: name and role on two short lines, "Sign out" stays visible as a large button.

## 7. Wording
| Where | Wording |
|---|---|
| Welcome line | "Sign in to see what is happening right now." (proposed) |
| Sign-in name label / password label | "Sign-in name" / "Password" (proposed) |
| Button | "Sign in" |
| Wrong details | "We could not sign you in with those details. Please check them and try again." (proposed) |
| Empty fields | "Please enter your sign-in name and your password." (proposed) |
| Demo panel title | "Demo sign-ins" |
| Demo panel note | "These details are shown for demonstration only. A real version would not display them." (proposed) |
| After sign-out | "You have signed out." (proposed) |
| Header | "[Name] · [Incident Commander / Responder / Viewer]" and "Sign out" |
| Viewer refused (declare) | "Declaring an incident needs a Commander or Responder account. You can view everything but not make changes." (proposed) |
| Generic refusal | "Your role ([role]) can't do this. [Who can] can." (proposed), e.g. "Your role (Responder) can't do this. Incident Commanders can." |
| Specific refusals (proposed) | Severity: "Only Incident Commanders can change severity." Status: "Only Incident Commanders can change status." Roles: "Only Incident Commanders can assign people." Reopen: "Only Incident Commanders can reopen an incident." Viewer posting or adding: "Viewers can read everything but cannot add or change anything." |
| Button back | "Back to dashboard" |
| Sign-in timed out | "Your sign-in has timed out. Sign in again and your text will still be here." (proposed) |

## 8. Business rules
1. Exactly five accounts exist (Module 01); there is no registration, password reset or user management.
2. Signing in with correct details always lands on the Dashboard (or the page the person was trying to reach).
3. The header shows the signed-in person's name and role on every screen after sign-in, and "Sign out" is one click.
4. "Commander" means any user with the Incident Commander account role, not only the Commander assigned to one incident (A1).
5. A Viewer is never shown: Declare incident, Post update, Add note, Add action, any status or severity control, role assignment, Take command, Reopen, edit or withdraw buttons, write-up save buttons, or drafting skills.
6. A Responder is never shown severity, status, role-assignment, reassign-action or Reopen controls.
7. Every attempted change is checked against the permissions table before it is carried out. A forbidden attempt is refused, changes nothing, and adds nothing to any incident record.
8. The wrong-details message is identical for "unknown name" and "wrong password".
9. The sign-in screen is the only screen visible when signed out. Any other address leads to sign-in.
10. A person who is already signed in and opens the sign-in screen goes straight to the Dashboard (proposed).
11. After sign-out, pressing the browser's back button must not show private screens (proposed).
12. When a person's text is in progress and sign-in has ended, the text is kept and restored after signing in again.
13. Demo credentials appear only on the sign-in screen and are marked as demo.

## 9. Edge cases
| ID | Situation | Expected behaviour | Priority |
|---|---|---|---|
| E6 | Viewer tries to declare (for example via a direct link) | Refused with a friendly message; no form shown | Must |
| E20 | Signed out or sign-in expired mid-task | Return to sign-in; typed text kept and restored where possible | Should |
| E31 | Wrong sign-in details | Plain error; no hint about which part was wrong | Must |
| E32 | Viewer sees edit controls | Never; controls hidden and blocked | Must |
| N1 | Responder tries to change severity or status by any route | Refused with the specific message; nothing changes | Must |
| N2 | Someone is already signed in on another window as a different person (side-by-side demo) | Both windows keep their own person; signing in on one does not sign out the other (new, please confirm) | Must |
| N3 | Many wrong attempts in a row | No lock-out in this version; same error each time (new, please confirm) | Could |
| N4 | A person opens a page that does not exist or was typed wrongly | Friendly "page not found" with "Back to dashboard" (new, please confirm) | Should |
| N5 | Sign-in name typed in capitals or with spaces at the ends | Accepted as the same person (new, please confirm) | Should |
| N6 | Signed in on two windows as the same person, signs out in one | The other window returns to sign-in on its next action (new, please confirm) | Could |

## 10. Timeline entries this module writes
None. Sign-in and sign-out are not incident events. Refused attempts are not logged on any incident timeline.

## 11. Connections to other modules
- **Needs from Module 01:** the five people, their roles and demo sign-in details.
- **Gives to all modules:** the signed-in person (name, role) and the answer to "may this person do this?" for every action in Section 3.3.
- **Gives to Module 03:** the person's name as author of every timeline entry.
- **Gives to Modules 15 to 20:** whether the person may use a drafting skill or only the read-only ones (G6).
- **Works with Module 13:** keeping typed text when the sign-in ends (E20).
- **Works with Module 14:** the header and sign-in look.

## 12. Test scenarios
Detailed test cases (one per scenario below, ids TC-02-01 onward, with Given / When / Then, status and an edge-case coverage table) are in [TESTCASES.md](TESTCASES.md).

1. **Each person signs in.** Given the sign-in screen, when each of the five people enters their demo details, then each lands on the Dashboard. *Proves: FR-1, FR-2.*
2. **Header shows who and role.** Given Meera is signed in, when she opens any screen, then the header shows "Meera Iyer · Responder" and a Sign out button. *Proves: FR-3.*
3. **Sign out is one click.** Given Priya is signed in, when she presses "Sign out", then she sees the sign-in screen and cannot open the Dashboard until signing in again. *Proves: FR-3.*
4. **Wrong password.** Given "karan" with a wrong password, when he presses Sign in, then he sees the plain error. *Proves: E31.*
5. **Unknown name looks the same.** Given a name that does not exist, when it is submitted, then the identical error appears. *Proves: E31.*
6. **No registration or reset.** Given the sign-in screen, then there is no "Create account" or "Forgot password". *Proves: FR-5.*
7. **Viewer sees no controls.** Given Neha opens the Dashboard, the live incident page and the write-up, then none of Declare incident, Post update, Add note, Add action, status, severity, assign, Reopen, Draft update, Draft write-up is shown. *Proves: FR-4, E32, Sec 3.3.*
8. **Viewer refused on direct link.** Given Neha is signed in, when she opens the declare screen directly, then she sees the Viewer refusal message and no form. *Proves: E6, FR-4.*
9. **Viewer refused on any attempt.** Given Neha's screen from before a role check, when a post-update attempt is made anyway (for example from a page left open before the role was checked), then it is refused and no update exists. *Proves: FR-4, E32.*
10. **Responder cannot change severity or status.** Given Meera on the live incident, then no severity or status control is shown; when she attempts either by another route, then it is refused and the incident is unchanged. *Proves: FR-4, Sec 3.3.*
11. **Any Commander may change severity.** Given Arjun (not the incident's Commander), when he changes severity on Priya's incident, then it is allowed. *Proves: A1, Sec 3.3.*
12. **Read-only helpers for Viewer.** Given Neha on an incident, then "Copy update" and "Catch me up" are shown and work. *Proves: Sec 3.3.*
13. **Timeout keeps text.** Given Meera is typing an update when her sign-in ends, when she sends, then she is asked to sign in, and after signing in her text is back. *Proves: E20.*
14. **Page requires sign-in.** Given no one is signed in, when an incident address is opened, then the sign-in screen appears, and after signing in the incident opens. *Proves: FR-2.*
15. **Side-by-side windows.** Given Arjun in one window and Neha in a second window, then both stay signed in as themselves. *Proves: Demo step 9 (N2).*

## 13. Done when
- [ ] Each of the five sample users can sign in and lands on the Dashboard.
- [ ] Header always shows name and role; sign-out works in one click.
- [ ] A Viewer never sees Declare, Post update, Add note, Add action, or status/severity controls, and forbidden actions are refused if attempted another way.
- [ ] A Responder cannot change severity or status.
- [ ] Wrong details give one plain error that does not reveal which part was wrong.
- [ ] Demo sign-in details are on the sign-in screen, marked as demo.
- [ ] A Viewer opening the declare screen directly gets a friendly refusal.
- [ ] A timed-out sign-in sends the person to sign-in and keeps their typed text where possible.

## 14. Not part of this module
- Single sign-on, self-registration, password reset, adding or removing users, changing a person's role (Section 11, A3).
- Deciding what each action does; this module only says who may do it.
- Incident roles (Commander, Scribe, and so on); those are Module 06.
- Lock-out after repeated failures, two-step sign-in, "remember me".

## 15. Assumptions and Open points
**Assumptions**
- A1 "Commander" means any user with the Commander account role.
- A2 Only Commander-role people can hold the incident Commander role; Viewers hold no incident roles.
- A3 Accounts are fixed; no admin screen.
- A5 Any Responder may update the status of any action.
- A11 Demo logins are visible on the sign-in screen.
- A15 Viewers may use only the read-only skills.

**Open points**
None yet, apart from:
1. **Sign-in name format (proposed).** First name in lower case with one shared demo password. Confirm, or ask for email-style names.
2. **Time-out length (proposed).** 8 hours without activity. Requirements only say "session expired".
3. **Two people on one computer (N2).** Required for demo step 9; please confirm that two windows with different people is the intended way to demo it.
4. **Returning to the wanted page after sign-in (proposed).** Not in the requirements; kept because it protects work under stress.
