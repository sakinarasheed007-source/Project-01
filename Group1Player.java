package uno.players;

import uno.Card;
import uno.ColoredCard;
import uno.Player;

import java.util.List;

public class Group1Player implements Player {
    @Override
    public int makeChoice(Card top, List<Card> hand, ColoredCard.Color color) {

        System.out.println(top.getName());
        System.out.println(color.getName());
        System.out.println(hand);
        return 0;
    }

    @Override
    public ColoredCard.Color pickColor() {
        return null;
    }

    @Override
    public void startGame(int players, int index, Card top) {

    }

    @Override
    public void playerPlays(int index, Card card) {

    }

    @Override
    public void playerPicks(ColoredCard.Color color) {

    }

    @Override
    public void playerDraws(int index) {

    }

    @Override
    public void deckShuffles() {

    }

}
