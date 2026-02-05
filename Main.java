package uno.players;

import uno.Game;
import uno.IllegalCardException;
import uno.IllegalDrawException;

public class Main {
    public static void main(String[] args) throws IllegalDrawException, IllegalCardException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //System.out.println("Hello");
        Group1Player semih = new Group1Player();
        Group1Player semih2 = new Group1Player();

        Group1Player[] players = {semih,semih2};

        Game g = new Game(players,true);
        g.play();



    }
}
