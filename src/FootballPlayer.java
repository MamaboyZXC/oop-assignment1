public class FootballPlayer {
    private static int nextId = 1;

    private final int id;
    private String name;
    private String position;
    private int goals;
    private double marketValue;
    private boolean injured;

    public FootballPlayer(String name, String position, int goals, double marketValue, boolean injured) {
        if (goals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative");
        }
        setName(name);
        setPosition(position);
        setMarketValue(marketValue);
        this.id = nextId++;
        this.goals = goals;
        this.injured = injured;
    }

    public FootballPlayer(String name, String position, double marketValue) {
        this(name, position, 0, marketValue, false);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        if (position == null) {
            throw new IllegalArgumentException("Position cannot be null");
        }
        String p = position.trim().toUpperCase();
        if (!p.equals("GK") && !p.equals("DEF") && !p.equals("MID") && !p.equals("FWD")) {
            throw new IllegalArgumentException("Position must be GK, DEF, MID, or FWD");
        }
        this.position = p;
    }

    public int getGoals() {
        return goals;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public void setMarketValue(double marketValue) {
        if (marketValue <= 0) {
            throw new IllegalArgumentException("Market value must be positive");
        }
        this.marketValue = marketValue;
    }

    public boolean isInjured() {
        return injured;
    }

    public boolean scoreGoal() {
        if (injured) {
            return false;
        }
        goals++;
        return true;
    }

    public void updateMarketValue(double newMarketValue) {
        setMarketValue(newMarketValue);
    }

    public void markInjured() {
        injured = true;
    }

    public void recover() {
        injured = false;
    }

    public boolean isAvailable() {
        return !injured;
    }

    @Override
    public String toString() {
        return "FootballPlayer{id=" + id
                + ", name='" + name + '\''
                + ", position='" + position + '\''
                + ", goals=" + goals
                + ", marketValue=" + marketValue + "M"
                + ", available=" + isAvailable() + "}";
    }
}
