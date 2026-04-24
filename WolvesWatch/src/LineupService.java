import java.util.ArrayList;
import java.util.List;

public class LineupService {
    public List<Player> getStartingFive(List<Player> players) {
        List<Player> starters = new ArrayList<>();
        for (Player player : players) {
            if (player.isStarter()) {
                starters.add(player);
            }
        }
        return starters;
    }

    public void printStartingFive(List<Player> players) {
        List<Player> starters = getStartingFive(players);
        System.out.println("\n=== Minnesota Timberwolves Starting Five ===");
        for (Player player : starters) {
            System.out.println(player);
        }
    }

    public boolean hasLineupChanged(List<Player> oldPlayers, List<Player> newPlayers) {
        return !getStarterNames(oldPlayers).equals(getStarterNames(newPlayers));
    }

    public void explainLineupChanges(List<Player> oldPlayers, List<Player> newPlayers, AlertService alertService) {
        List<String> oldStarters = getStarterNames(oldPlayers);
        List<String> newStarters = getStarterNames(newPlayers);

        for (String oldStarter : oldStarters) {
            if (!newStarters.contains(oldStarter)) {
                alertService.addAlert(oldStarter + " is no longer listed as a starter.");
            }
        }

        for (String newStarter : newStarters) {
            if (!oldStarters.contains(newStarter)) {
                alertService.addAlert(newStarter + " has been added to the starting five.");
            }
        }
    }

    private List<String> getStarterNames(List<Player> players) {
        List<String> names = new ArrayList<>();
        for (Player player : players) {
            if (player.isStarter()) {
                names.add(player.getName());
            }
        }
        return names;
    }
}
