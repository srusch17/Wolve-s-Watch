import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportService {
    public void saveReport(List<Player> players, List<Alert> alerts, AppStatus status) {
        File reportsFolder = new File("../reports");
        if (!reportsFolder.exists()) {
            reportsFolder.mkdirs();
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fileName = "../reports/wolveswatch_report_" + LocalDateTime.now().format(formatter) + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("WolvesWatch Report");
            writer.println("==================");
            writer.println("Current App Status: " + status);
            writer.println();
            writer.println("Starting Five:");

            for (Player player : players) {
                if (player.isStarter()) {
                    writer.println(player);
                }
            }

            writer.println();
            writer.println("Alerts:");
            if (alerts.isEmpty()) {
                writer.println("No alerts generated.");
            } else {
                for (Alert alert : alerts) {
                    writer.println(alert.getFormattedAlert());
                }
            }

            System.out.println("Report saved to: " + fileName);
        } catch (IOException e) {
            System.out.println("Could not save report.");
        }
    }
}
