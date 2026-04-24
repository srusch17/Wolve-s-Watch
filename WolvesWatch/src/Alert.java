import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Alert {
    private String message;
    private LocalDateTime createdAt;

    public Alert(String message) {
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public String getMessage() { return message; }

    public String getFormattedAlert() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "[" + createdAt.format(formatter) + "] " + message;
    }
}
