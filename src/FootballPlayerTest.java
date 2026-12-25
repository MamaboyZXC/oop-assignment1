public class FootballPlayerTest {
    public static void main(String[] args) {
        FootballPlayer p1 = new FootballPlayer("Player One", "FWD", 10, 50.0, false);
        check("unique positive IDs are generated", p1.getId() >= 1);
        check("full constructor saves goals", p1.getGoals() == 10);

        FootballPlayer p2 = new FootballPlayer("Player Two", "mid", 25.0);
        check("secondary constructor normalizes position and defaults goals to 0",
                p2.getPosition().equals("MID") && p2.getGoals() == 0 && p2.isAvailable());

        check("healthy player can score goal", p1.scoreGoal() && p1.getGoals() == 11);

        p1.updateMarketValue(60.0);
        check("market value updates to new number", Math.abs(p1.getMarketValue() - 60.0) < 0.001);

        Team team = new Team("Test FC", 2);
        team.addPlayer(p1);
        team.addPlayer(p2);
        check("average market value is calculated correctly",
                Math.abs(team.averageMarketValue() - 42.5) < 0.001);
        check("removeById removes existing player", team.removeById(p1.getId()) && team.getCount() == 1);

        FootballPlayer zeroGoals = new FootballPlayer("Goalkeeper", "GK", 0, 1.0, false);
        check("0 goals is accepted as boundary", zeroGoals.getGoals() == 0);

        Team fullTeam = new Team("Small FC", 1);
        boolean firstAdded = fullTeam.addPlayer(zeroGoals);
        boolean secondAdded = fullTeam.addPlayer(p2);
        check("full team rejects extra player", firstAdded && !secondAdded);

        Team emptyTeam = new Team("Empty FC", 3);
        check("empty team returns 0.0 average and false on remove",
                emptyTeam.averageMarketValue() == 0.0 && !emptyTeam.removeById(1));

        try {
            new FootballPlayer("   ", "DEF", 10.0);
            check("blank name is rejected", false);
        } catch (IllegalArgumentException e) {
            check("blank name is rejected", true);
        }

        try {
            new FootballPlayer("Test", "STRIKER", 10.0);
            check("invalid position is rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid position is rejected", true);
        }

        try {
            new FootballPlayer("Test", "DEF", -1, 10.0, false);
            check("negative goals are rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative goals are rejected", true);
        }

        try {
            new FootballPlayer("Test", "DEF", 0.0);
            check("zero market value is rejected", false);
        } catch (IllegalArgumentException e) {
            check("zero market value is rejected", true);
        }

        try {
            new Team("Bad FC", 0);
            check("zero team capacity is rejected", false);
        } catch (IllegalArgumentException e) {
            check("zero team capacity is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
