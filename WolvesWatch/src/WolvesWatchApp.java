import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class WolvesWatchApp {
    private AppStatus currentStatus;
    private List<Player> currentPlayers;
    private int currentDayIndex;

    private DataService dataService;
    private LineupService lineupService;
    private StatsUpdateService statsUpdateService;
    private AlertService alertService;
    private ReportService reportService;

    private final String[] dailyFiles = {
            "../data/day1.csv",
            "../data/day2.csv",
            "../data/day3.csv"
    };

    public WolvesWatchApp() {
        currentStatus = AppStatus.IDLE;
        currentDayIndex = 0;
        dataService = new DataService();
        lineupService = new LineupService();
        statsUpdateService = new StatsUpdateService();
        alertService = new AlertService();
        reportService = new ReportService();
        currentPlayers = dataService.loadPlayers(dailyFiles[currentDayIndex]);
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to WolvesWatch!");
        System.out.println("Automated Minnesota Timberwolves Starting Five Tracker");

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    lineupService.printStartingFive(currentPlayers);
                    break;
                case "2":
                    printAllPlayerStats();
                    break;
                case "3":
                    runDailyUpdateSimulation();
                    break;
                case "4":
                    alertService.printAlerts();
                    break;
                case "5":
                    System.out.println("Current app status: " + currentStatus);
                    break;
                case "6":
                    reportService.saveReport(currentPlayers, alertService.getAlerts(), currentStatus);
                    currentStatus = AppStatus.SAVED_TO_FILE;
                    break;
                case "7":
                    startAutoUpdateDemo();
                    break;
                case "8":
                    running = false;
                    System.out.println("Goodbye from WolvesWatch.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n==============================");
        System.out.println("WolvesWatch Main Menu");
        System.out.println("==============================");
        System.out.println("1. Show current starting five");
        System.out.println("2. Show all player stats");
        System.out.println("3. Run daily update simulation");
        System.out.println("4. View alerts");
        System.out.println("5. Show app status");
        System.out.println("6. Save report");
        System.out.println("7. Start auto-update demo");
        System.out.println("8. Exit");
    }

    private void printAllPlayerStats() {
        System.out.println("\n=== All Player Stats ===");
        for (Player player : currentPlayers) {
            System.out.println(player);
        }
    }

    public void runDailyUpdateSimulation() {
        currentStatus = AppStatus.FETCHING_DATA;
        System.out.println("\nFetching daily Timberwolves data...");

        int nextDayIndex = currentDayIndex + 1;
        if (nextDayIndex >= dailyFiles.length) {
            alertService.addAlert("No newer daily data available. App remains on current data.");
            currentStatus = AppStatus.IDLE;
            return;
        }

        List<Player> newPlayers = dataService.loadPlayers(dailyFiles[nextDayIndex]);
        currentStatus = AppStatus.GAME_DAY;
        System.out.println("Game day check completed.");

        if (lineupService.hasLineupChanged(currentPlayers, newPlayers)) {
            currentStatus = AppStatus.LINEUP_CHANGED;
            lineupService.explainLineupChanges(currentPlayers, newPlayers, alertService);
        }

        statsUpdateService.compareStats(currentPlayers, newPlayers, alertService);
        currentPlayers = newPlayers;
        currentDayIndex = nextDayIndex;
        currentStatus = AppStatus.STATS_UPDATED;
        alertService.addAlert("Daily player stats have been updated.");
        currentStatus = AppStatus.ALERT_GENERATED;
        lineupService.printStartingFive(currentPlayers);
    }

    private void startAutoUpdateDemo() {
        System.out.println("Starting auto-update demo.");
        System.out.println("The app will simulate one update every 5 seconds, then stop.");
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        Runnable task = new Runnable() {
            private int runs = 0;

            @Override
            public void run() {
                if (runs >= 2) {
                    scheduler.shutdown();
                    System.out.println("Auto-update demo finished.");
                    return;
                }
                runDailyUpdateSimulation();
                runs++;
            }
        };

        scheduler.scheduleAtFixedRate(task, 0, 5, TimeUnit.SECONDS);
    }
}
