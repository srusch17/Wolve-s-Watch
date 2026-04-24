import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataService {
    public List<Player> loadPlayers(String filePath) {
        List<Player> players = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];
                String position = parts[1];
                boolean starter = Boolean.parseBoolean(parts[2]);
                PlayerStatus status = PlayerStatus.valueOf(parts[3]);
                double ppg = Double.parseDouble(parts[4]);
                double rpg = Double.parseDouble(parts[5]);
                double apg = Double.parseDouble(parts[6]);

                players.add(new Player(name, position, starter, status, ppg, rpg, apg));
            }
        } catch (IOException e) {
            System.out.println("Could not load file: " + filePath);
        }

        return players;
    }

    public void savePlayers(String filePath, List<Player> players) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("name,position,starter,status,ppg,rpg,apg");
            for (Player player : players) {
                writer.println(player.toCsvLine());
            }
        } catch (IOException e) {
            System.out.println("Could not save player data.");
        }
    }
}
