package Main.java;

import controller.PlayerController;
import model.Player;
import view.PlayerView;

public class Main {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        // Adding sample players
        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 6000, 4));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 150, 120));
        controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Wicket-Keeper", 4500, 0));

        // Display all players
        System.out.println("All Players:");
        controller.displayAllPlayers();

        // Display top scorer
        System.out.println("Top Scorer:");
        view.displayPlayerDetails(controller.getTopScorer());

        // Display top wicket-taker
        System.out.println("Top Wicket-Taker:");
        view.displayPlayerDetails(controller.getTopWicketTaker());
    }
}
