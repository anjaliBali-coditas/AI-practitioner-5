# Task list: Module 03, Timeline & Audit Trail

| | |
|---|---|
| **Status** | Not started |
| **Progress** | 0 of 57 tasks done |
| **Spec** | [SPEC.md](SPEC.md) |
| **Plan** | [PLAN.md](PLAN.md) |

Legend: `[ ]` to do · `[~]` in progress · `[x]` done · `[!]` blocked.

## A. Decisions and prerequisites

- [ ] **M03-01** Confirm Module 01 is done: people names, the pre-loaded sample timelines and the wording lists. _Refs: PLAN section 2._ _Done when: the sample timelines can be read from Module 01._
- [ ] **M03-02** Confirm Module 02 is done: who is signed in, and the role check for edit and withdraw. _Refs: PLAN section 2._ _Done when: the role answer can be asked for edit and withdraw._
- [ ] **M03-03** Ask the user to decide how entries are stored in an append-only way, how exact times and the viewer's zone are handled, and how new entries reach open windows (with Module 13); record it in the root CLAUDE.md "Technology decisions". _Refs: rule 1, A10._ _Done when: a dated line exists in root CLAUDE.md._
- [ ] **M03-04** Confirm D1: editing and withdrawing notes, updates and actions is allowed on a Resolved incident; status, severity, roles, title and systems stay locked. _Refs: SPEC open point 2, rule 14._ _Done when: the user agrees, or the default is noted as used._
- [ ] **M03-05** Confirm D2: after withdrawal the original stays viewable by Commanders only. Raise question: the SPEC's N1 says any signed-in person can open it, so ask the user to confirm and reword N1. _Refs: PLAN section 6, N1._ _Done when: the user answers and N1 is reworded or the default is noted._
- [ ] **M03-06** Confirm D5: any Commander or Responder may edit or withdraw any note, update or action. _Refs: SPEC open point 1._ _Done when: the user agrees, or the default is noted as used._
- [ ] **M03-07** Raise question: entries use first names; are full names needed if two people share a first name? _Refs: SPEC open point 4._ _Done when: the user answers and it is recorded under SPEC "Open points"._
- [ ] **M03-08** Raise question with Module 08: should setting "next update due" be logged as "Next update due set to [time] by [name]"? Leave it out of the wording catalogue until confirmed. _Refs: FR-28, SPEC open point 5._ _Done when: the answer is recorded and the catalogue matches it._

## B. Build tasks

### Step 1: Add and read entries, simplest version
- [ ] **M03-09** Create the single way to add an entry (person, exact time, text, kind) and a plain Timeline section on the incident page listing entries oldest first, with Module 01's sample timelines connected. _Refs: FR-35, FR-36; rules 1 to 4._ _Done when: declare, update, note and action each add an entry with name and time (temporary test calls are fine)._
- [ ] **M03-10** Make sure no edit or delete route exists for entries, and that same-person and same-moment entries behave. _Refs: rule 1; N6, N7._ _Done when: no Delete exists anywhere, the same person can appear many times, and same-moment entries keep their saved order._

### Step 2: Standard wording catalogue
- [ ] **M03-11** Provide one table of entry patterns (declared, took command, role assigned, severity changed, status changed, systems, title or impact edited, note, update, action created or changed, resolved, reopened, write-up, assistant used) so other modules cannot invent their own. _Refs: SPEC 10; open points 4, 5._ _Done when: every event in SPEC 10 has one pattern in the table._
- [ ] **M03-12** Check each event type reads in the standard wording, including severity changes. _Refs: FR-35, FR-40._ _Done when: a severity change by Arjun reads "SEV3 → SEV2 by Arjun" and the rest match the table._

### Step 3: Time display and zones
- [ ] **M03-13** Show each entry as "x min ago" with the exact 24-hour time and zone on hover or tap, and the note "Times shown in your local time ([zone])". _Refs: rule 6; A10; E19._ _Done when: every entry shows both forms of time._
- [ ] **M03-14** Keep "x min ago" counting without a refresh, and make sure order follows true order, never the viewer's zone. _Refs: rule 6; E19._ _Done when: two windows in different zones show the same order._

### Step 4: Order toggle, filters, jump to latest, day dividers
- [ ] **M03-15** Add the Oldest first / Newest first toggle, the All / Updates / Actions filters (Actions covers created, changed, completed, reassigned, withdrawn) and "Nothing to show for this filter." _Refs: Flow A; rule 7._ _Done when: each control changes the list as described._
- [ ] **M03-16** Add "Jump to latest" and day dividers, and remember the order choice during the visit. _Refs: E38; N5._ _Done when: Jump shows the newest entry on a very long timeline and dividers separate days._

### Step 5: Edit with history
- [ ] **M03-17** Add "Edit" on notes, updates and actions that keeps every earlier version, shows "edited by [name] at [time]" with "Show history", and adds an "edited" timeline entry. _Refs: FR-51; rules 8, 9; E15._ _Done when: an edited update shows the editor and its history shows the earlier text._
- [ ] **M03-18** Limit Edit to Commanders and Responders (D5), allow it on a Resolved incident (D1), and add nothing when the saved text is unchanged. _Refs: Sec 3; rule 14._ _Done when: a Viewer sees no Edit and an attempt is refused, and unchanged text adds no entry._

### Step 6: Withdraw with original kept
- [ ] **M03-19** Add "Withdraw" with the confirmation ("Withdraw this? It will stay visible but struck through.", "Keep it", optional reason). The item shows struck through with who and when and "Show original", and its earlier timeline entry is also struck through. _Refs: FR-50; rules 8, 11; Flow D._ _Done when: a withdrawn note is struck through and its original is readable._
- [ ] **M03-20** Make withdrawn items impossible to edit or un-withdraw (a correct replacement is a new item), apply D2 to who can open the original and D1 for Resolved incidents, and keep full history for an item edited then withdrawn. _Refs: rule 10; N2, N3._ _Done when: no un-withdraw or Delete exists, and the history is complete after edit then withdraw._

### Step 7: Two people edit at once
- [ ] **M03-21** Make the last save win while both versions stay in the history and both appear on the timeline. _Refs: rule 12; E8._ _Done when: two edits of one note leave two edit entries and a full history._
- [!] **M03-22** Show the second person "Someone else edited this while you were editing. Your version was saved. The earlier version is kept in the history." and agree the mechanics with Module 13. _Refs: Flow E; E8._ _Done when: Karan sees the notice after saving second._ _Blocked by: Module 13._

### Step 8: Live entries without moving the reader
- [!] **M03-23** Make new entries appear for everyone viewing without a refresh. _Refs: FR-35; Flow B._ _Done when: an entry posted in one window shows in another with no refresh._ _Blocked by: Module 13._
- [!] **M03-24** When the reader has scrolled, show "New entries. Jump to latest" instead of moving the screen. _Refs: SPEC 6 point 7; N4._ _Done when: the reading position does not jump and the bar appears._ _Blocked by: Module 13._

### Step 9: Assistant tag, write-up view, phone layout
- [ ] **M03-25** Show the "assistant-drafted" tag (with the skill name) on entries where accepted assistant content was used, with the person always as author. _Refs: rule 13; G3, G5._ _Done when: an entry names the person and carries the tag._
- [!] **M03-26** Show the whole timeline read-only in the write-up view in the same format. _Refs: rule 15; FR-37._ _Done when: the resolved incident's write-up shows the full timeline._ _Blocked by: Module 12._
- [ ] **M03-27** Make the Timeline section a single column on a phone (time and person on one line, text below, controls in two rows, no sideways scrolling). _Refs: SPEC 6 phone._ _Done when: a phone-size window reads cleanly with large tap targets._

## C. Test tasks

**After Step 1**
- [ ] **M03-28** Run scenario 1 (Entries are added): as Meera, declare, post an update, add a note, create an action. _Refs: FR-35, FR-36._ _Done when: four entries appear with her name and the time (use test calls where modules are missing)._
- [ ] **M03-29** Run scenario 7 (No delete): look at timeline entries, notes, updates and actions as each role. _Refs: FR-36, FR-50, A8._ _Done when: no Delete control exists._

**After Step 2**
- [ ] **M03-30** Run scenario 2 (Every event type): do status change, severity change, role assignment, system change, action completion, resolve, reopen and write-up save once each. _Refs: FR-35._ _Done when: each adds an entry in the standard wording (re-run as modules arrive)._
- [ ] **M03-31** Run scenario 3 (Severity wording): as Arjun, change severity SEV3 to SEV2. _Refs: FR-40, FR-35._ _Done when: the entry reads "SEV3 → SEV2 by Arjun"._

**After Step 3**
- [ ] **M03-32** Run scenario 12 (Time display): look at any entry. _Refs: A10, E19, Sec 9._ _Done when: it shows "x min ago" and the exact time with zone on hover or tap._

**After Step 4**
- [ ] **M03-33** Run scenario 4 (Order toggle): choose Newest first, then Oldest first. _Refs: FR-35._ _Done when: the order reverses and then is restored._
- [ ] **M03-34** Run scenario 5 (Filters): on the live incident choose Updates, then Actions. _Refs: E38._ _Done when: only update entries show, then only action entries._
- [ ] **M03-35** Run scenario 6 (Jump to latest): on a long timeline press "Jump to latest". _Refs: E38._ _Done when: the newest entry is shown._

**After Step 5**
- [ ] **M03-36** Run scenario 9 (Edit shows editor): as Meera, edit an update. _Refs: FR-51, E15._ _Done when: it shows "edited by Meera Iyer at [time]" and history shows the earlier text._
- [ ] **M03-37** Run scenario 11 (Viewer cannot edit or withdraw): as Neha, view a note, then attempt Edit and Withdraw another way. _Refs: FR-4, Sec 3.3._ _Done when: no buttons show and the attempts are refused._

**After Step 6**
- [ ] **M03-38** Run scenario 8 (Withdraw keeps the original): as Karan, withdraw his note and confirm. _Refs: FR-50, E15._ _Done when: it is struck through with "Withdrawn by Karan at [time]" and "Show original" shows the full text (per D2)._

**After Step 7**
- [ ] **M03-39** Run scenario 10 (Simultaneous edit): Meera and Karan edit the same note in two windows and both save. _Refs: E8._ _Done when: the later save is shown, history holds both and two edit entries are on the timeline._

**After Step 8**
- [!] **M03-40** Run scenario 15 (Live entry): Neha views while Priya posts an update. _Refs: FR-35, E9._ _Done when: the entry appears without a refresh._ _Blocked by: Module 13._

**After Step 9**
- [!] **M03-41** Run scenario 13 (Timeline in write-up): open the resolved incident's write-up. _Refs: FR-37._ _Done when: the full timeline is shown._ _Blocked by: Module 12._
- [!] **M03-42** Run scenario 14 (Assistant tag): accept a Draft update as Meera. _Refs: G3, G5._ _Done when: the entry names Meera and carries the "assistant-drafted" tag._ _Blocked by: Module 15._

## D. Wrap-up tasks

**Tick every SPEC "Done when" item**
- [ ] **M03-43** Tick: Declaring, changing severity/status, assigning a role, adding an update/note/action, completing an action, resolving, reopening and saving a write-up each add an entry. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M03-44** Tick: A withdrawn note shows struck through with who/when and its original text can still be read. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M03-45** Tick: Edited items show "edited by ... at ...". _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M03-46** Tick: Order toggle works; filters work; times show "x min ago" and exact time. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M03-47** Tick: Timeline is on the incident page and in the write-up. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._
- [ ] **M03-48** Tick: No delete exists anywhere; both saves of a simultaneous edit are logged. _Refs: SPEC 13._ _Done when: the SPEC checkbox is ticked._

**Hand-off checks (what this module exposes)**
- [ ] **M03-49** Check any module can record an entry (person, time, kind, standard text). _Refs: PLAN section 4._ _Done when: another module adds an entry through it._
- [ ] **M03-50** Check the standard wording catalogue is readable by every module. _Refs: PLAN section 4._ _Done when: other modules use it with no wording of their own._
- [ ] **M03-51** Check the "edited" and "withdrawn" display and the edit and withdraw actions are reusable on notes, updates and actions. _Refs: PLAN section 4._ _Done when: Modules 07 to 09 use them unchanged._
- [ ] **M03-52** Check the latest-activity time of an incident can be read by the Dashboard for sorting. _Refs: PLAN section 4._ _Done when: Module 04 sorts with it._
- [ ] **M03-53** Check the full timeline can be read, read-only, by the write-up and the Timeline narrative skill. _Refs: PLAN section 4._ _Done when: both can read all entries._
- [ ] **M03-54** Check there is a way to mark an entry as assistant-drafted. _Refs: PLAN section 4._ _Done when: Module 15 can set the mark._
- [ ] **M03-55** Check the edit and withdraw rule for Resolved incidents (D1) and who may see an original (D2) are available to other modules. _Refs: PLAN section 4._ _Done when: the rules are documented in one place._

**Close-out**
- [ ] **M03-56** Record any new questions under the SPEC "Open points". _Refs: SPEC 15._ _Done when: every question raised during the work is listed there._
- [ ] **M03-57** Set Status to Done in SPEC.md, PLAN.md and modules/README.md. _Refs: PLAN section 8._ _Done when: all three show Done._

## E. Summary

| Section | Tasks |
|---|---|
| A. Decisions and prerequisites | 8 |
| B. Build tasks | 19 |
| C. Test tasks | 15 |
| D. Wrap-up tasks | 15 |
| **Total** | **57** |

**Blocked / waiting**
- M03-22, M03-23, M03-24, M03-40: waiting for Module 13.
- M03-26, M03-41: waiting for Module 12.
- M03-42: waiting for Module 15.

**Notes:** Scenario 2 is re-run as each module that writes entries is built. D2 (Commanders only) differs from the SPEC's N1; build it behind one rule so it can be flipped. The task count is above the usual range because every scenario, done-when item and hand-off needs its own task.
