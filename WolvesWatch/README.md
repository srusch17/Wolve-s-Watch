# WolvesWatch

WolvesWatch is a Java console application that tracks the Minnesota Timberwolves starting five and simulates daily player-stat updates.

## Automation Requirements Covered

This project satisfies the System Automation Focus requirement by including automated status changes such as:

1. Fetching daily data
2. Game-day check
3. Lineup change detection
4. Player status change detection
5. Stats updated
6. Alert generated
7. Report saved to file

## Features

- Shows current starting five
- Shows all player stats
- Simulates daily updates using CSV files
- Detects lineup changes automatically
- Detects player status changes automatically
- Generates alerts
- Saves reports
- Includes a scheduled auto-update demo using `ScheduledExecutorService`

## How to Run

Open the project in VS Code or your Java IDE.

From the `src` folder, run:

```bash
javac *.java
java Main
```

## Future Improvements

- JavaFX or Swing GUI
- Real NBA API connection
- Database integration with SQLite or MySQL
- Web API layer using Spring Boot
- Player trend charts
