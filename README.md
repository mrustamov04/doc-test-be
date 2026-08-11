# doc-test-be

Throwaway **backend** repo used to test the `ihamkor-doc-routine` documentation pipeline
(back / per-task, PR-based flow). It loosely mirrors the real `rakhmatov-dev/iHamkor`
framing (Java `InternalAction` helpers alongside lsFusion domain logic) so the back
generator's framing fits. This is **fake code, no secrets**.

The back flow reads a task's change from **Pull Requests** via the GitHub MCP tools, so the
**Claude GitHub App must have (at least) read access on this repo**. Public is fine and
avoids clone tokens, but the App still needs to be installed to read PRs.

## Branches
- `main` — released baseline (a task reaches "Documentation" once merged to `main`).
- `dev` — integration baseline.

## Keyed PRs — added LATER (by the human running the test)
The back gather matches a task by **PR title containing the Jira key** OR **head branch
containing the task number**. Those PRs do **NOT** exist yet — the real Jira task key
doesn't exist until the tester creates the BackEnd task in their personal Jira. After
creating the task:

1. Branch off `dev` as e.g. `feature/BEDOC-3-loyalty-accrual`.
2. Commit a small change, open a PR whose **title** is e.g. `BEDOC-3: add loyalty accrual`
   targeting `dev` (and/or `main` for the released state).
3. Fire the routine with the **task** key. See `PERSONAL-TEST-RUNBOOK.md` in the ai-bots repo.
