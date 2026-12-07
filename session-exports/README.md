# Session exports

One file per working session, added in order and never merged.

| File | Session |
|---|---|
| `sess1.md` | First session |
| `sess2.md` | Second session |
| `sess3.md` | Third session, and so on |

## Rules
- Each file is produced with the `/export` command only. Do not write or edit these files by hand, and do not rebuild them from logs.
- One session = one file. Never combine several sessions into one file.
- Number them in order: `sess1`, `sess2`, `sess3`, and so on. Never renumber or overwrite an earlier one.
- Commit and push each export on its own (one commit per session file).
