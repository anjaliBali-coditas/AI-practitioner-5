# Plan: Module 02, Sign-in & Access

| | |
|---|---|
| **Phase** | 2 (sign-in + dashboard) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
Each of the five demo people can sign in and sign out, the header always shows who they are and their role, and the permissions table (requirements 3.3) is enforced in one place. Controls are hidden for people without permission, and the same action is refused if attempted another way. Every other module asks this one "may this person do this?".

## 2. Before you start
- [ ] Module 01 done: the five people with account role, sign-in name and shared demo password.
- [ ] Technology decision: how "who is signed in" is remembered and how checks are enforced on the shared record (not just on screen). Needs technology decision.
- [ ] Open decisions that affect this module:
  - D11 (demo sign-in). Default: lowercase first name, shared password "demo1234". Changes Steps 1 and 2.
  - D3 and D4 (take command when held; skipping status steps): both are Commander-only by default. The permission table in Step 4 must carry them as Commander-only actions.
  - D5 (who may edit or withdraw notes, updates, actions). Default: any Commander or Responder. Changes Step 4.
- [ ] Wording needed: all sign-in, refusal and sign-out text from SPEC section 7.
- [ ] Proposed items to confirm or default: idle sign-in period (spec proposes a long working day), return-to-wanted-page after sign-in, two windows with different people for demo step 9 (N2).

## 3. Build steps

**Step 1: Sign-in screen and a working sign-in** (M)
Do: Build the sign-in screen: name field, password field, "Sign in" button, welcome line, and the "Demo sign-ins" panel with the five people (marked as demo). A correct sign-in lands on a placeholder Dashboard.
Uses: Flow A; SPEC 6 sign-in screen; FR-1, FR-2; rules 1, 2, 13.
Check: Scenario 1 (all five sign in); Scenario 6 (no Create account or Forgot password).

**Step 2: Wrong details and empty fields** (S)
Do: Show one identical plain error for wrong password and unknown name; keep the name typed, clear the password; ask plainly when fields are empty. Accept capitals and stray spaces in the name (N5).
Uses: E31; rule 8; N5; SPEC 7.
Check: Scenarios 4 and 5 (identical error); N5 with "PRIYA " signs in.

**Step 3: Header and one-click sign-out** (S)
Do: Add the header to every screen after sign-in: app name (back to Dashboard), "[Name] · [Role]", and always-visible "Sign out". Sign-out returns to sign-in with "You have signed out." Back button must not reveal private screens afterwards.
Uses: Flow B; FR-3; rules 3, 11.
Check: Scenarios 2 and 3.

**Step 4: The permissions table as one source** (M)
Do: Encode every row of SPEC section 3 as one question the rest of the app can ask: "may this person do this action?". Commander means any person with the Commander account role. Include edit and withdraw (D5), take command (D3), skip status steps (D4), and the skill split (drafting skills for Commander and Responder; read-only skills for all).
Uses: SPEC 3; rules 4, 5, 6; A1, A15.
Check: A written table of role against action matches SPEC section 3 row for row; Scenario 11 (Arjun, not the incident's Commander, may change severity).

**Step 5: Hide controls by role** (M)
Do: Provide the shared way screens show or hide controls from the answer in Step 4. Apply it to everything that exists so far (Dashboard Declare button) and document it for later modules. A Viewer sees none of: Declare, Post update, Add note, Add action, status, severity, assign, Take command, Reopen, edit, withdraw, write-up save, drafting skills.
Uses: FR-4; E32; rules 5, 6.
Check: Scenario 7 on every screen that exists; Scenario 12 (Copy update and Catch me up still shown to Viewer, once those exist).

**Step 6: Refuse forbidden actions, not just hide them** (M)
Do: Make the shared record itself refuse any forbidden change, with the friendly refusal box (reason, current role, "Back to dashboard") and the specific wording per action. A refused attempt changes nothing and writes no timeline entry.
Uses: Flow C; rule 7; N1; SPEC 7 refusal wording.
Check: Scenarios 9 and 10 (attempt by another route is refused, incident unchanged). Needs technology decision for the "another route" test.

**Step 7: Direct links, signed-out access and page not found** (S)
Do: Any address when signed out leads to sign-in, then returns to the page wanted. A Viewer opening the declare address sees the refusal and no form. Signed-in people opening sign-in go to the Dashboard. Unknown addresses show "page not found" with "Back to dashboard".
Uses: Flows D; E6; rules 9, 10; N4.
Check: Scenarios 8 and 14.

**Step 8: Two windows, two people** (S)
Do: Make sure each window keeps its own signed-in person; signing in one does not sign out the other. Signing out in one window sends a same-person second window to sign-in on its next action (N6, Could).
Uses: N2; N6.
Check: Scenario 15.

**Step 9: Sign-in ending mid-task keeps typed text** (M)
Do: When sign-in has ended and someone sends, show sign-in with "Your sign-in has timed out. Sign in again and your text will still be here.", then restore the text on the same page. Agree the hook with Module 13 so every form can use it.
Uses: Flow E; E20; rule 12.
Check: Scenario 13. Re-run once Modules 05 and 08 have forms.

## 4. What this module must expose to others
- Who is signed in: name and account role, for authorship of every change.
- The answer to "may this person do this action?" for every row of the permissions table.
- A shared way to show or hide controls by role, and a shared friendly refusal box with the specific wordings.
- A rule that the shared record refuses forbidden changes even if the screen was left open.
- A hook to keep typed text when sign-in ends, and to return to the page wanted.
- Whether a person may use drafting skills or only read-only skills (Modules 15 to 20).

## 5. Test plan
| After step | SPEC scenarios | Pass means |
|---|---|---|
| 1 | 1, 6 | All five sign in; no registration or reset |
| 2 | 4, 5 | Identical plain error whatever was wrong |
| 3 | 2, 3 | Header shows name and role; sign-out is one click and private pages stay closed |
| 5 | 7, 11, 12 | Viewer sees no change controls; any Commander may change severity; read-only helpers visible |
| 6 | 9, 10 | Forbidden attempts refused, nothing changed, nothing logged |
| 7 | 8, 14 | Viewer refused on declare link; sign-in then returns to the wanted page |
| 8 | 15 | Two windows keep two people |
| 9 | 13 | Typed text restored after re-sign-in |

## 6. Risks and watch-outs
- Hiding controls without refusing the action (the main failure for E32). Reduce: build Step 6 before declaring Step 5 done and test through a second route.
- The permissions table drifting as modules add actions. Reduce: every module adds its actions to the single table in Step 4; review at each module's Done when.
- Responders mistaking "A Commander can" refusals for faults. Reduce: use the specific wordings from SPEC section 7.
- Showing demo credentials leaking into other screens (rule 13). Reduce: demo panel only on the sign-in screen.
- Gap: the SPEC says "idle period" is proposed only; there is no stated way to demonstrate expiry. Reduce: provide a simple demo-only way to end a sign-in, raised with the user as an open point.
- D2 (original viewable by Commanders only) needs the role to be known where originals are shown; tell Module 03.

## 7. Cut line
Drop first: N6 (same person, two windows signing out), N3 (no lock-out; nothing to build), returning to the page wanted after sign-in (Step 7 part), N4 friendly page-not-found (Should). Then keep text on timeout (E20, Should) as a last drop. Never drop: sign in/out, header with role, permission table, hiding controls and refusing actions, identical wrong-details error, Viewer refusal on declare (E6).

## 8. Progress tracker
- [ ] Step 1: Sign-in screen and a working sign-in
- [ ] Step 2: Wrong details and empty fields
- [ ] Step 3: Header and one-click sign-out
- [ ] Step 4: The permissions table as one source
- [ ] Step 5: Hide controls by role
- [ ] Step 6: Refuse forbidden actions, not just hide them
- [ ] Step 7: Direct links, signed-out access and page not found
- [ ] Step 8: Two windows, two people
- [ ] Step 9: Sign-in ending mid-task keeps typed text
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
