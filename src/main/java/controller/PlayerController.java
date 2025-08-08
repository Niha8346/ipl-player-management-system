package controller;

import model.Player;
import view.PlayerView;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.setRuns(runs);
                player.setWickets(wickets);
                break;
            }
        }
    }

    public void displayAllPlayers() {
        for (Player player : players) {
            view.displayPlayerDetails(player);
        }
    }

    public Player getTopScorer() {
        Player top = null;
        for (Player player : players) {
            if (top == null || player.getRuns() > top.getRuns()) {
                top = player;
            }
        }
        return top;
    }

    public Player getTopWicketTaker() {
        Player top = null;
        for (Player player : players) {
            if (top == null || player.getWickets() > top.getWickets()) {
                top = player;
            }
        }
        return top;
    }
}
