# Plan: Module 05, Declare Incident

| | |
|---|---|
| **Phase** | 3 (declare + incident page header) |
| **Effort** | M |
| **Status** | Not started |
| **Spec** | [SPEC.md](SPEC.md) |

## 1. Goal
A Commander or Responder can raise an incident quickly by filling only four things (title, what we see, severity, at least one system). The incident starts as Investigating, reported by the declarer, with a first timeline entry, and the app warns, without blocking, if a similar active incident exists. Viewers cannot open or submit the form.

## 2. Before you start
- [ ] Module 01 done: severity names, definitions and colours; six systems with owning team; status "Investigating"; field limits.
- [ ] Module 02 done: signed-in person and role; Viewer refusal for the declare address.
- [ ] Module 03 done: the way to add timeline entries and the standard wording for "declared" and "took command".
- [ ] Module 13 behaviours available by Step 7 (double-submit protection, "Not sent" with text kept, live check). Earlier steps do not need them.
- [ ] Module 06 (incident page) arrives later; until then, landing after declaring goes to a simple placeholder incident view.
- [ ] Open decisions that affect this module:
  - D12 (numbers). Default: customer impact limit 500; title 120 and description 2000 as in the SPEC. Changes Step 3.
  - D10 (demo-only switch to turn skills off). Default: yes. The form must work fully with the assistant buttons off or failing (Step 8).
  - D3 does not apply here (Take command at declaration happens only when no one holds command).
- [ ] Proposed items to default: no pre-selected severity; "similar" means sharing at least one system with a not-yet-resolved incident; landing on the new incident page.
- [ ] Wording needed: all form, error, warning and refusal text from SPEC section 7.

## 3. Build steps

**Step 1: Smallest working declare** (M)
Do: Build the form with only the four required fields (title, what we see, severity as four choices, systems as a tick list) and "Declare incident" / "Cancel". On submit, create the incident as Investigating, reported by the signed-in person, with the declared time, then send the person to the new incident. It appears on the Dashboard.
Uses: Flows A and B; FR-12, FR-13; rules 2, 5, 14.
Check: Scenario 1 (quick declare with only required fields).

**Step 2: First timeline entry** (S)
Do: On every declaration, add "Incident declared by [name] at [time], severity [X]." through Module 03.
Uses: FR-15; rule 8.
Check: Scenario 12 (first entry present and correct).

**Step 3: Severity definitions, counters and limits** (M)
Do: Show each severity as a large choice with colour, label and one-line definition (from Module 01), plus the hint "Not sure? Pick your best guess...". Add counters "0 / 120", "0 / 2000", "0 / 500". Cut over-long pasted text with the message, trim leading and trailing spaces on the title, and keep the layout intact. Add the optional Customer impact field.
Uses: E5, E7; rules 4, 12; N5; D12.
Check: Scenarios 5 and 14.

**Step 4: Missing fields called out** (S)
Do: If anything required is missing or only spaces, create nothing, show "Please fix the items marked below." plus each plain message, mark each field, select the first missing one, and keep all typed text.
Uses: Flow D; E1; rules 2, 3; N4.
Check: Scenarios 2, 3 and 4.

**Step 5: Commander status and "Take command now"** (M)
Do: For a Commander show "Take command now", ticked by default; if ticked, they become the incident's Commander and "[name] took command" is added to the timeline. Responders see "No Commander yet..." instead. With no Commander, show "⚠ Commander needed" on the new incident. Hand the "take command" entry point to Module 06.
Uses: Flows A to C; FR-16; rules 9, 10; E3; N9.
Check: Scenarios 9, 10 and 11; wording of the took-command entry matches Module 06 (open point 5).

**Step 6: Duplicate warning that never blocks** (M)
Do: As soon as a ticked system is also affected by a not-yet-resolved incident, show "A similar active incident exists: [title]. Open it instead?" directly under the systems list, one line per incident, each with a link that opens in a new window so typed text is not lost. Remove it when the system is unticked; no warning for resolved incidents; the person can always continue.
Uses: FR-14; rules 6, 7; E2; N2, N3, N10.
Check: Scenarios 6, 7 and 8.

**Step 7: Reliability on submit** (M)
Do: Disable the button and show "Declaring..." while sending; a quick double press creates exactly one incident; a failed send shows "Not sent. Your text is still here. Please try again."; an ended sign-in keeps the text (with Modules 02 and 13). Ask "Discard what you've typed?" if leaving a form with typed text. Update the warning live on an open form when someone else declares (N1).
Uses: E4, E20, E21; rule 11; N1, N6, N7.
Check: Scenarios 13 and 16. Needs Module 13.

**Step 8: Viewer refusal and assistant buttons** (S)
Do: Hide the form from Viewers, including via direct link, with the refusal message and "Back to dashboard". Reserve the three optional assistant buttons (Suggest severity, Suggest impact wording, Seen this before?) in their places; they only appear when Modules 16 and 17 exist, and failure of any never blocks declaring.
Uses: E6; rules 1, 13; N8; G7; D10.
Check: Scenarios 15 and 17 (assistant off or failing).

**Step 9: Phone layout and final walk-through** (S)
Do: One column; full-width severity and system choices; full-width, reachable "Declare incident" button; counters under boxes; no sideways scrolling. Run the whole form as Meera (Responder), Arjun (Commander) and Neha (Viewer).
Uses: SPEC 6 phone; Module 14.
Check: All scenarios 1 to 17.

## 4. What this module must expose to others
- New incidents that the Dashboard shows without refresh (Module 04).
- The new incident record: Investigating, reported by, declared time, severity, systems, optional impact.
- The "⚠ Commander needed" state for an incident with no Commander, and the entry point where a Commander takes command (Module 06).
- The first timeline entry and, for Commanders who take command, the took-command entry.
- Reserved places for the three assistant buttons (Modules 16 and 17).

## 5. Test plan
| After step | SPEC scenarios | Pass means |
|---|---|---|
| 1 | 1 | An incident can be declared with required fields only |
| 2 | 12 | First timeline entry reads correctly |
| 3 | 5, 14 | Definitions beside each level; long text cut with message |
| 4 | 2, 3, 4 | Missing items named; typed text kept; spaces count as missing |
| 5 | 9, 10, 11 | Responder: banner; Commander: took command; unticked: banner |
| 6 | 6, 7, 8 | Warning appears and never blocks; no warning for unrelated systems |
| 7 | 13, 16 | One incident per double press; "Not sent" keeps text |
| 8 | 15, 17 | Viewer refused; assistant failure does not stop declaring |
| 9 | 1 to 17 | Everything passes on phone and desktop |

## 6. Risks and watch-outs
- Duplicate warning turning into a blocker. Reduce: the continue path is the default; test with the warning showing.
- "Similar" only checks systems; unrelated incidents on the same system may annoy. Reduce: follow the proposed definition; log any change request under SPEC open points.
- Double-submit creating duplicates under a slow connection. Reduce: protect on both the button and the shared record (with Module 13) and test with an artificially slow send.
- Taking-command wording mismatching Module 06. Reduce: copy the wording from Module 03's catalogue.
- Gap: the requirements aim for quick declaring but give no way to measure it. Reduce: keep only four required fields and judge by counting the steps and taps in a walk-through.
- Assistant buttons added later changing the layout. Reduce: reserve their space now.

## 7. Cut line
Drop first, in order: the discard check (N6), live warning on an open form (N1), text-shortened message polish, phone polish. Then the Customer impact counter detail. Never drop: required-field checks, the warning (E2, Must), Responder / Commander handling, first timeline entry, double-click protection, Viewer refusal, severity definitions.

## 8. Progress tracker
- [ ] Step 1: Smallest working declare
- [ ] Step 2: First timeline entry
- [ ] Step 3: Severity definitions, counters and limits
- [ ] Step 4: Missing fields called out
- [ ] Step 5: Commander status and "Take command now"
- [ ] Step 6: Duplicate warning that never blocks
- [ ] Step 7: Reliability on submit
- [ ] Step 8: Viewer refusal and assistant buttons
- [ ] Step 9: Phone layout and final walk-through
- [ ] All SPEC "Done when" items ticked
- [ ] Status set to Done in SPEC.md and modules/README.md
