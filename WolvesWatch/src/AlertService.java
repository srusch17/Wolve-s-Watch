import java.util.ArrayList;
import java.util.List;

public class AlertService {
    private List<Alert> alerts;

    public AlertService() {
        alerts = new ArrayList<>();
    }

    public void addAlert(String message) {
        Alert alert = new Alert(message);
        alerts.add(alert);
        System.out.println("ALERT: " + message);
    }

    public List<Alert> getAlerts() { return alerts; }

    public void printAlerts() {
        if (alerts.isEmpty()) {
            System.out.println("No alerts yet.");
            return;
        }

        System.out.println("\n=== Alerts ===");
        for (Alert alert : alerts) {
            System.out.println(alert.getFormattedAlert());
        }
    }
}
