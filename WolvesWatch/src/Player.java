public class Player {
    private String name;
    private String position;
    private boolean starter;
    private PlayerStatus status;
    private double pointsPerGame;
    private double reboundsPerGame;
    private double assistsPerGame;

    public Player(String name, String position, boolean starter, PlayerStatus status,
                  double pointsPerGame, double reboundsPerGame, double assistsPerGame) {
        this.name = name;
        this.position = position;
        this.starter = starter;
        this.status = status;
        this.pointsPerGame = pointsPerGame;
        this.reboundsPerGame = reboundsPerGame;
        this.assistsPerGame = assistsPerGame;
    }

    public String getName() { return name; }
    public String getPosition() { return position; }
    public boolean isStarter() { return starter; }
    public PlayerStatus getStatus() { return status; }
    public double getPointsPerGame() { return pointsPerGame; }
    public double getReboundsPerGame() { return reboundsPerGame; }
    public double getAssistsPerGame() { return assistsPerGame; }

    public void setStarter(boolean starter) { this.starter = starter; }
    public void setStatus(PlayerStatus status) { this.status = status; }

    public void setStats(double pointsPerGame, double reboundsPerGame, double assistsPerGame) {
        this.pointsPerGame = pointsPerGame;
        this.reboundsPerGame = reboundsPerGame;
        this.assistsPerGame = assistsPerGame;
    }

    public String toCsvLine() {
        return name + "," + position + "," + starter + "," + status + "," +
                pointsPerGame + "," + reboundsPerGame + "," + assistsPerGame;
    }

    @Override
    public String toString() {
        return String.format("%-24s %-3s Starter: %-5s Status: %-12s PPG: %-5.1f RPG: %-5.1f APG: %-5.1f",
                name, position, starter, status, pointsPerGame, reboundsPerGame, assistsPerGame);
    }
}
