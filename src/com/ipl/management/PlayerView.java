package com.ipl.management;

import java.util.List;

public class PlayerView {
    public void printPlayerDetails(Player player) {
        System.out.println(player);
    }

    public void printTeamRoster(String team, List<Player> players) {
        System.out.println("Team: " + team);
        for (Player p : players) {
            if (p.getTeam().equalsIgnoreCase(team)) {
                System.out.println(p);
            }
        }
    }
}
