package com.ipl.management;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updateStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(p.getRuns() + runs);
                p.setWickets(p.getWickets() + wickets);
                break;
            }
        }
    }

    public void showTeam(String team) {
        view.printTeamRoster(team, players);
    }

    public void showPlayer(int id) {
        for (Player p : players) {
            if (p.getId() == id) {
                view.printPlayerDetails(p);
                break;
            }
        }
    }

    public void showTopScorer() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        System.out.println("Top Scorer:");
        view.printPlayerDetails(top);
    }

    public void showTopWicketTaker() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getWickets() > top.getWickets()) {
                top = p;
            }
        }
        System.out.println("Top Wicket Taker:");
        view.printPlayerDetails(top);
    }
}
