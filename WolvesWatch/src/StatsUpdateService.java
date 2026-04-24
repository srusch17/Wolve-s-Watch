import java.util.List;

public class StatsUpdateService {
    public void compareStats(List<Player> oldPlayers, List<Player> newPlayers, AlertService alertService) {
        for (Player newPlayer : newPlayers) {
            Player oldPlayer = findPlayerByName(oldPlayers, newPlayer.getName());

            if (oldPlayer != null) {
                double pointsDifference = newPlayer.getPointsPerGame() - oldPlayer.getPointsPerGame();

                if (pointsDifference >= 1.0) {
                    alertService.addAlert(newPlayer.getName() + " increased scoring average by "
                            + String.format("%.1f", pointsDifference) + " PPG.");
                }

                if (oldPlayer.getStatus() != newPlayer.getStatus()) {
                    alertService.addAlert(newPlayer.getName() + " status changed from "
                            + oldPlayer.getStatus() + " to " + newPlayer.getStatus() + ".");
                }
            }
        }
    }

    private Player findPlayerByName(List<Player> players, String name) {
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }
}
