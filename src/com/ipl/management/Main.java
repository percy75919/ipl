package com.ipl.management;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();

        controller.addPlayer(new Player(1, "Rohit", "MI", "Batsman", 4500, 10));
        controller.addPlayer(new Player(2, "Bumrah", "MI", "Bowler", 200, 120));
        controller.addPlayer(new Player(3, "Dhoni", "CSK", "Wicketkeeper", 5000, 5));

        controller.showPlayer(1);
        controller.showTeam("MI");

        controller.updateStats(1, 100, 0);
        controller.showPlayer(1);

        controller.showTopScorer();
        controller.showTopWicketTaker();
    }
}
