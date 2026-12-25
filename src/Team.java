public class Team {
    private String teamName;
    private final FootballPlayer[] players;
    private int count;

    public Team(String teamName, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Team capacity must be positive");
        }
        setTeamName(teamName);
        this.players = new FootballPlayer[capacity];
        this.count = 0;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        if (teamName == null || teamName.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        this.teamName = teamName.trim();
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return players.length;
    }

    public boolean addPlayer(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        if (count >= players.length) {
            return false;
        }
        if (findById(player.getId()) != null) {
            return false;
        }
        players[count++] = player;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public FootballPlayer findById(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public FootballPlayer[] searchByName(String query) {
        if (query == null || query.trim().isEmpty() || count == 0) {
            return new FootballPlayer[0];
        }
        String lowerQuery = query.trim().toLowerCase();
        int matchCount = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].getName().toLowerCase().contains(lowerQuery)) {
                matchCount++;
            }
        }
        FootballPlayer[] matches = new FootballPlayer[matchCount];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].getName().toLowerCase().contains(lowerQuery)) {
                matches[idx++] = players[i];
            }
        }
        return matches;
    }

    public double averageMarketValue() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += players[i].getMarketValue();
        }
        return sum / count;
    }

    public int totalGoals() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += players[i].getGoals();
        }
        return sum;
    }

    public FootballPlayer[] getAvailablePlayers() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].isAvailable()) {
                availableCount++;
            }
        }
        FootballPlayer[] result = new FootballPlayer[availableCount];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].isAvailable()) {
                result[idx++] = players[i];
            }
        }
        return result;
    }

    public FootballPlayer getTopScorer() {
        if (count == 0) {
            return null;
        }
        FootballPlayer top = players[0];
        for (int i = 1; i < count; i++) {
            if (players[i].getGoals() > top.getGoals()) {
                top = players[i];
            }
        }
        return top;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Team '" + teamName + "' is empty.");
            return;
        }
        System.out.println("Team '" + teamName + "' (" + count + "/" + players.length + " players):");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + players[i]);
        }
    }
}
