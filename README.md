# LetterSurvival Plugin (v2.3.0 — Paper 1.21.11)

Features:
1. **4 Teams (`RED`, `BLUE`, `BLACK`, `WHITE`) with Rank Prefixes:** Join with `/ls join <red|blue|black|white>` to show `[RED]`, `[BLUE]`, `[BLACK]`, or `[WHITE]` in front of your name (chat, tab list, and nametag).
2. **Teammate-Only Swap at 2 Minutes:** At 2:00 remaining, teammates who are alive and have `>= 10` items spin names and swap locations & inventories **only within their own team**.
3. **Starter Tools:** Players receive `STONE_SWORD`, `STONE_PICKAXE`, and `STONE_AXE` on first join and respawn.
4. **Weighted Letter Spin (5 Easy : 5 Medium : 1 Hard, No Extreme)** + **Smooth Void Clearing & 10s Restore** + **Hourly Least-Deaths Leaderboard**.

## Commands
- `/ls join <red|blue|black|white>` — Join a team (`lettersurvival.join`).
- `/ls start` — Start the challenge (`lettersurvival.start`).
- `/ls stop` / `/ls spin` / `/ls reload` — Admin/OP only (`lettersurvival.admin`).
