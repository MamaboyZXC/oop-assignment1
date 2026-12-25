public class Main {
    public static void main(String[] args) {
        Team team = new Team("Astana FC", 4);

        System.out.println("=== 1. Empty Team ===");
        team.printAll();
        System.out.println("Average market value: " + team.averageMarketValue());
        System.out.println("Top scorer: " + team.getTopScorer());
        System.out.println();

        System.out.println("=== 2. Adding Players ===");
        FootballPlayer p1 = new FootballPlayer("Kylian Mbappe", "FWD", 25, 180.0, false);
        FootballPlayer p2 = new FootballPlayer("Jude Bellingham", "MID", 15, 150.0, false);
        FootballPlayer p3 = new FootballPlayer("Thibaut Courtois", "GK", 35.0);
        FootballPlayer p4 = new FootballPlayer("Virgil van Dijk", "DEF", 3, 45.0, true);
        FootballPlayer p5 = new FootballPlayer("Lamine Yamal", "FWD", 90.0);

        System.out.println("Add p1: " + team.addPlayer(p1));
        System.out.println("Add p2: " + team.addPlayer(p2));
        System.out.println("Add p3: " + team.addPlayer(p3));
        System.out.println("Add p4: " + team.addPlayer(p4));
        System.out.println("Add p5 (team is full): " + team.addPlayer(p5));
        System.out.println();

        System.out.println("=== 3. All Players ===");
        team.printAll();
        System.out.println();

        System.out.println("=== 4. Behaviour Methods ===");
        System.out.println(p1.getName() + " scored: " + p1.scoreGoal() + " (goals: " + p1.getGoals() + ")");
        System.out.println(p4.getName() + " (injured) scored: " + p4.scoreGoal());

        p4.recover();
        System.out.println(p4.getName() + " recovered, available: " + p4.isAvailable());
        p2.markInjured();
        System.out.println(p2.getName() + " injured, available: " + p2.isAvailable());

        p3.updateMarketValue(50.0);
        System.out.println(p3.getName() + " new value: " + p3.getMarketValue() + "M");
        System.out.println();

        System.out.println("=== 5. Search and Statistics ===");
        System.out.println("Find ID " + p2.getId() + ": " + team.findById(p2.getId()));
        System.out.println("Find ID 999: " + team.findById(999));
        System.out.println("Average market value: " + team.averageMarketValue() + "M");
        System.out.println("Total goals: " + team.totalGoals());
        System.out.println("Top scorer: " + team.getTopScorer());

        FootballPlayer[] available = team.getAvailablePlayers();
        System.out.println("Available players (" + available.length + "):");
        for (FootballPlayer player : available) {
            System.out.println("  " + player);
        }
        System.out.println();

        System.out.println("=== 6. Remove by ID ===");
        System.out.println("Remove ID " + p2.getId() + ": " + team.removeById(p2.getId()));
        System.out.println("Remove ID 999: " + team.removeById(999));
        team.printAll();
        System.out.println();

        System.out.println("=== 7. Validation (try/catch) ===");
        try {
            new FootballPlayer("Test", "FWD", -5, 10.0, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected negative goals: " + e.getMessage());
        }

        try {
            p1.setPosition("COACH");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid position: " + e.getMessage());
        }
    }
}
