# NFL Picks Leaderboard

A Java command-line program that tracks weekly NFL picks and shows who's best at picking games.

## The Problem

I argue with friends about who's best at picking NFL games, but no one actually keeps track. I wanted a way to save everyone's picks and see who's really winning.

## How It Works

Game results come from ESPN's public scoreboard and are saved to `data/week.csv`, one finished game per line. The Java program loads those games, lets a player enter picks through a text menu, and saves each pick to `data/picks.csv`. The leaderboard compares each saved pick with its game's real winner, then shows each player's record, accuracy, points, and streaks. 

![System diagram](docs/diagram.png)

## Tech Stack

* Language: Java and Bash
* Libraries: None
* External tools: curl, jq, ESPN scoreboard API (unofficial, no key needed)
* Data storage: CSV files (`data/week.csv` for games, `data/picks.csv` for picks)

## What Changed From the Plan

* Fetching a week of games requires manual commands instead of a bash script. 

## Setup

Requires Java 25 (tested with OpenJDK Temurin 25.0.4.1). `curl` and `jq` are only needed to fetch a new week of games; the repo already includes a completed week in `data/week.csv`.

```bash
git clone https://github.com/sum07r/nfl_picks.git
cd nfl_picks
chmod +x scripts/run.sh
scripts/run.sh
```

`scripts/run.sh` compiles everything in `src/` into `out/`, then starts the program.

## Usage

The menu has four options:

1. **View Games** lists the games in `data/week.csv`, numbered, away team first.
2. **Make a Pick** asks for your name, a game number, the team you pick, and a confidence from 1 to 5, then saves the pick.
3. **Leaderboard** scores every saved pick and prints each player's record, percentage, points, and streaks. 
4. **Exit** quits.

Example session (Leaderboard has pre-saved picks in addition to the current ones made):

```
$ scripts/run.sh
Menu:
1. View Games
2. Make a Pick
3. View Leaderboard
4. Exit
Enter your choice: 1
Games:
1. IND at HOU
2. MIA at BUF
3. NO at CHI
4. TEN at DAL
5. TB at DET
6. ARI at KC
7. PIT at PHI
8. BAL at CAR
9. NYJ at LAC
10. LV at DEN
11. JAX at NYG
12. MIN at SF
13. CIN at WSH
Menu:
1. View Games
2. Make a Pick
3. View Leaderboard
4. Exit
Enter your choice: 2
Enter your name: jack
Enter the game number: 12
Enter your pick (home or away team): sf
Enter your confidence level (1-5): 2
Pick saved successfully!
Menu:
1. View Games
2. Make a Pick
3. View Leaderboard
4. Exit
Enter your choice: 3
Leaderboard:
1. sam         11 pts  3/3 (100.0%) [Current Streak: 3] [Longest Streak: 3]
2. alex         4 pts  2/2 (100.0%) [Current Streak: 2] [Longest Streak: 2]
3. jack         2 pts  1/1 (100.0%) [Current Streak: 1] [Longest Streak: 1]
4. kim          0 pts  0/2 (0.0%) [Current Streak: 0] [Longest Streak: 0]
Menu:
1. View Games
2. Make a Pick
3. View Leaderboard
4. Exit
Enter your choice: 4
Exiting...
```

### Scoring

* Each pick is matched to its game by game ID. A pick for a game not in `data/week.csv` is ignored.
* A pick is correct if the team picked equals the game's winner. Tie games are counted as incorrect. 
* A correct pick earns points equal to its confidence (1 to 5). A wrong pick earns 0. You can reuse confidence values across games.
* The leaderboard ranks players by total points, then by accuracy, then by number of correct picks.
* A streak is the number of correct picks in a row, in the order the picks were entered. A wrong pick resets the current streak, and the leaderboard shows both the current and the best streak.
* Names are saved in lowercase, and a player can't pick the same game twice.

### Data files

`data/week.csv` (one finished game per line):

```
game_id,date,week,away,away_score,home,home_score,winner
```

`data/picks.csv` (created the first time a pick is saved):

```
Name,Game ID,Pick,Confidence
```

## Project Layout

* `src/Main.java`: starts the program, and has the CSV loading and saving methods
* `src/Menu.java`: the text menu and input checking
* `src/Game.java`: one finished game
* `src/Picks.java`: one player's pick for one game
* `src/PlayerScore.java`: one player's running totals
* `src/Leaderboard.java`: scores the picks and prints standings
* `scripts/run.sh`: compiles and runs the program
* `data/`: `week.csv` and `picks.csv`

## Known Limitations

* The demo uses a completed week, so picks can only be entered for games that already have a result.
* Fetching a new week is manual
* Streaks follow the order picks were entered, not the order the games were played.
* A pick can't be edited or deleted from the menu.

## Roadmap

- [x] Set up the repo and README
- [x] Load one week of NFL results into a CSV
- [x] `Game` and `Picks` classes with CSV loading and saving
- [x] Menu for entering picks
- [x] Scoring and a basic leaderboard
- [x] Script to compile and run the program
- [x] Sort the leaderboard by score
- [x] Confidence points
- [x] Streak Tracker
- [ ] Upset tracker
- [ ] GUI version
- [ ] Script to fetch a week of results

## Demo

https://youtu.be/FsKGJcFlVSU

## Author

Sumukh - https://github.com/sum07r
