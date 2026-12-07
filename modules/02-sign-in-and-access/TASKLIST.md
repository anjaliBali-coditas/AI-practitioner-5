# Task list: Module 02, Sign-in & Access

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 56 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M02-01** Confirm Module 01 is done: the five people with account role, sign-in name and shared demo password. _Refs: PLAN section 2._ _Done when: the five people can be read from Module 01._
- [ ] **M02-02** Ask the user to decide how "who is signed in" is remembered and how checks are enforced on the shared record (not just on screen), then record it in the root CLAUDE.md "Technology decisions". _Refs: FR-4, rule 7._ _Done when: a dated line exists in root CLAUDE.md._
- [ ] **M02-03** Confirm D11 (demo sign-in): default is lowercase first name with the shared password "demo1234". _Refs: A11, SPEC open point 1._ _Done when: the user agrees, or the default is noted as used._
- [ ] **M02-04** Confirm D3 (take command when held: Commander only, with confirmation), D4 (skip forward status steps: Commander only) and D5 (edit/withdraw: any Commander or Responder); the permissions table carries all three. _Refs: SPEC 3._ _Done when: the user agrees, or the defaults are noted as used._
- [ ] **M02-05** Confirm D2 (withdrawn sensitive text: original viewable by Commanders only) and tell Module 03 that the role answer is available for it. _Refs: PLAN section 6._ _Done when: the default is agreed or noted as used and Module 03 is told._
- [ ] **M02-06** Confirm the proposed items: idle sign-in period (open point 2), returning to the wanted page after sign-in (open point 4), and two windows with different people for demo step 9 (open point 3, N2). _Refs: SPEC 15._ _Done when: each is confirmed or noted as defaulted._
- [ ] **M02-07** Raise question: how to demonstrate a sign-in expiring during a demo (a simple demo-only way to end a sign-in). _Refs: PLAN section 6, E20._ _Done when: the user answers and it is recorded under SPEC "Open points"._

## B. Build tasks

### Step 1: Sign-in screen and a working sign-in
- [ ] **M02-08** Build the sign-in screen: app name, welcome line, sign-in name field, password field (hidden as typed), "Sign in" button, and the error area above the button. No "Create account" or "Forgot password". _Refs: FR-1, FR-5; rule 1._ _Done when: the screen matches SPEC section 6 and offers no registration or reset._
- [ ] **M02-09** Add the "Demo sign-ins" panel with the five people (name, role, sign-in name, password) marked as demo, shown only on this screen; a correct sign-in lands on a placeholder Dashboard. _Refs: FR-2; rules 2, 13; A11._ _Done when: all five people can sign in and reach the Dashboard._

### Step 2: Wrong details and empty fields
- [ ] **M02-10** Show one identical plain error for a wrong password and an unknown name; keep the name typed and clear the password. _Refs: E31; rule 8._ _Done when: both failures show the same message and nothing says which part was wrong._
- [ ] **M02-11** Ask plainly when a field is empty, and accept capitals and spaces at the ends of the name. _Refs: SPEC 7; N5._ _Done when: "PRIYA " signs in and empty fields show the plain request._

### Step 3: Header and one-click sign-out
- [ ] **M02-12** Add the header to every screen after sign-in: app name (back to Dashboard), "[Name] · [Role]" and an always-visible "Sign out". _Refs: FR-3; rule 3._ _Done when: the header shows the right person and role on every screen._
- [ ] **M02-13** Make "Sign out" return to sign-in with "You have signed out.", and make the back button show no private screens afterwards. _Refs: Flow B; rule 11._ _Done when: after sign-out the Dashboard cannot be opened until signing in again._

### Step 4: The permissions table as one source
- [ ] **M02-14** Encode every row of SPEC section 3 as one question the rest of the app can ask ("may this person do this action?"), with Commander meaning any person with the Commander account role. Include edit and withdraw (D5), take command (D3), skip status steps (D4) and the skill split. _Refs: A1, A15; rules 4, 5, 6._ _Done when: any action can be checked for any role through this one place._
- [ ] **M02-15** Write out the table of role against action and compare it to SPEC section 3 row by row. _Refs: SPEC 3._ _Done when: the written table matches every row, and Arjun (not the incident's Commander) may change severity._

### Step 5: Hide controls by role
- [ ] **M02-16** Provide the shared way for screens to show or hide controls from the answer in Step 4, and document it for later modules. _Refs: FR-4; E32._ _Done when: a screen can hide any control for a role using this one way._
- [ ] **M02-17** Apply it to every screen that exists (for example the Dashboard Declare button) so a Viewer sees none of: Declare, Post update, Add note, Add action, status, severity, assign, Take command, Reopen, edit, withdraw, write-up save, drafting skills. Do not call this step finished until Step 6 is checked. _Refs: rules 5, 6; E32._ _Done when: Viewer and Responder screens show no forbidden control._

### Step 6: Refuse forbidden actions, not just hide them
- [!] **M02-18** Make the shared record itself refuse any forbidden change, even from a screen left open or another route. _Refs: rule 7; N1; FR-4._ _Done when: a forbidden attempt changes nothing and adds nothing to any incident record or timeline._ _Blocked by: M02-02._
- [ ] **M02-19** Add the friendly refusal box (reason, current role, "Back to dashboard") with the generic wording and the specific wording per action. _Refs: Flow C; SPEC 7._ _Done when: each refusal shows its own wording from SPEC section 7._

### Step 7: Direct links, signed-out access and page not found
- [ ] **M02-20** Send any address opened while signed out to sign-in, then return the person to the page they wanted; send a signed-in person who opens sign-in to the Dashboard. _Refs: rules 9, 10; FR-2._ _Done when: an incident link opened signed out shows sign-in first, then the incident._
- [ ] **M02-21** Show a Viewer who opens the declare address the refusal and "Back to dashboard" with no form; show unknown addresses a friendly "page not found" with "Back to dashboard". _Refs: Flow D; E6; N4._ _Done when: no form is shown to a Viewer and a mistyped address shows the friendly page._

### Step 8: Two windows, two people
- [ ] **M02-22** Make each window keep its own signed-in person, so signing in on one does not sign out the other. _Refs: N2._ _Done when: Arjun in one window and Neha in another both stay themselves._
- [ ] **M02-23** (Could) Send a second window of the same person to sign-in on its next action after they sign out in the first. _Refs: N6._ _Done when: the second window returns to sign-in on its next action._

### Step 9: Sign-in ending mid-task keeps typed text
- [ ] **M02-24** When sign-in has ended and someone sends, show sign-in with "Your sign-in has timed out. Sign in again and your text will still be here.", then bring the person back to the same page with their text restored. _Refs: Flow E; E20; rule 12._ _Done when: typed text is back after signing in again._
- [!] **M02-25** Agree the shared hook with Module 13 so every form can keep text, then re-run once Modules 05 and 08 have forms. _Refs: E20; SPEC 11._ _Done when: the declare form and the update form both restore text after re-sign-in._ _Blocked by: Module 13, Module 05, Module 08._

## C. Test tasks

**After Step 1**
- [ ] **M02-26** Run scenario 1 (Each person signs in): sign in as each of the five people. _Refs: FR-1, FR-2._ _Done when: each lands on the Dashboard._
- [ ] **M02-27** Run scenario 6 (No registration or reset): look at the sign-in screen. _Refs: FR-5._ _Done when: no "Create account" or "Forgot password" exists._

**After Step 2**
- [ ] **M02-28** Run scenario 4 (Wrong password): sign in as "karan" with a wrong password. _Refs: E31._ _Done when: the plain error appears._
- [ ] **M02-29** Run scenario 5 (Unknown name looks the same): submit a name that does not exist. _Refs: E31._ _Done when: the identical error appears._

**After Step 3**
- [ ] **M02-30** Run scenario 2 (Header shows who and role): sign in as Meera and open every screen. _Refs: FR-3._ _Done when: the header shows "Meera Iyer · Responder" and Sign out._
- [ ] **M02-31** Run scenario 3 (Sign out is one click): sign in as Priya and press Sign out. _Refs: FR-3._ _Done when: sign-in appears and the Dashboard cannot be opened until signing in again._

**After Step 5**
- [ ] **M02-32** Run scenario 7 (Viewer sees no controls): sign in as Neha and open the Dashboard, live incident page and write-up. _Refs: FR-4, E32, Sec 3.3._ _Done when: none of Declare, Post update, Add note, Add action, status, severity, assign, Reopen, Draft update, Draft write-up shows (re-run as each module arrives)._
- [ ] **M02-33** Run scenario 11 (Any Commander may change severity): as Arjun, change severity on Priya's incident. _Refs: A1, Sec 3.3._ _Done when: the change is allowed (re-run once Module 10 exists)._
- [!] **M02-34** Run scenario 12 (Read-only helpers for Viewer): as Neha, use "Copy update" and "Catch me up". _Refs: Sec 3.3._ _Done when: both are shown and work._ _Blocked by: Module 08, Module 16._

**After Step 6**
- [ ] **M02-35** Run scenario 9 (Viewer refused on any attempt): from a stale screen, attempt a post-update as Neha. _Refs: FR-4, E32._ _Done when: it is refused and no update exists._
- [ ] **M02-36** Run scenario 10 (Responder cannot change severity or status): as Meera, look for the controls, then attempt each by another route. _Refs: FR-4, Sec 3.3._ _Done when: no control shows, the attempt is refused and the incident is unchanged._

**After Step 7**
- [ ] **M02-37** Run scenario 8 (Viewer refused on direct link): as Neha, open the declare address. _Refs: E6, FR-4._ _Done when: the Viewer refusal message shows and no form._
- [ ] **M02-38** Run scenario 14 (Page requires sign-in): open an incident address while signed out. _Refs: FR-2._ _Done when: sign-in appears, then the incident opens after signing in._

**After Step 8**
- [ ] **M02-39** Run scenario 15 (Side-by-side windows): Arjun in one window, Neha in a second. _Refs: Demo step 9, N2._ _Done when: both stay signed in as themselves._

**After Step 9**
- [ ] **M02-40** Run scenario 13 (Timeout keeps text): as Meera, type an update, let sign-in end, then send. _Refs: E20._ _Done when: sign-in is asked for and her text is back afterwards._

## D. Wrap-up tasks

**Tick every SPEC "Done when" item**
- [ ] **M02-41** Tick: Each of the five sample users can sign in and lands on the Dashboard. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-42** Tick: Header always shows name and role; sign-out works in one click. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-43** Tick: A Viewer never sees Declare, Post update, Add note, Add action, or status/severity controls, and forbidden actions are refused if attempted another way. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-44** Tick: A Responder cannot change severity or status. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-45** Tick: Wrong details give one plain error that does not reveal which part was wrong. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-46** Tick: Demo sign-in details are on the sign-in screen, marked as demo. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-47** Tick: A Viewer opening the declare screen directly gets a friendly refusal. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M02-48** Tick: A timed-out sign-in sends the person to sign-in and keeps their typed text where possible. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._

**Hand-off checks (what this module exposes)**
- [ ] **M02-49** Check who is signed in (name and account role) can be read by every module for authorship. _Refs: PLAN section 4._ _Done when: another module shows the signed-in name on a change._
- [ ] **M02-50** Check the answer to "may this person do this action?" exists for every row of the permissions table. _Refs: PLAN section 4._ _Done when: every row of SPEC section 3 can be asked._
- [ ] **M02-51** Check the shared way to show or hide controls by role and the shared refusal box with specific wordings are usable by other modules. _Refs: PLAN section 4._ _Done when: a later module can use both without copying them._
- [ ] **M02-52** Check the shared record refuses forbidden changes even if the screen was left open. _Refs: PLAN section 4._ _Done when: a stale-screen attempt is refused._
- [ ] **M02-53** Check the hook that keeps typed text when sign-in ends, and returns to the page wanted, is available to forms. _Refs: PLAN section 4._ _Done when: a form can use it._
- [ ] **M02-54** Check a person's right to use drafting skills versus read-only skills can be read by Modules 15 to 20. _Refs: PLAN section 4; A15._ _Done when: the answer is available for Commander, Responder and Viewer._

**Close-out**
- [ ] **M02-55** Record any new questions under the SPEC "Open points". _Refs: SPEC 15._ _Done when: every question raised during the work is listed there._
- [ ] **M02-56** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: PLAN section 8._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 7 |
| B. Build tasks | 18 |
| C. Test tasks | 15 |
| D. Wrap-up tasks | 16 |
| **Total** | **56** |

**Blocked / waiting**
- M02-18: waiting for the technology decision (M02-02).
- M02-25: waiting for Modules 13, 05 and 08.
- M02-34: waiting for Modules 08 and 16.

**Notes:** Scenarios 7, 11 and 12 are re-run as later modules add their screens. The task count is above the usual range because every scenario, done-when item and hand-off needs its own task. Build Step 6 before calling Step 5 done.
