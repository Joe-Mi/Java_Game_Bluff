import java.util.ArrayList;

public class Deck {
    private static final String[] cards = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    private static final int[] ranks = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
    private static final String[] faces = {"Hearts", "Daimonds", "Spades", "Clovers"};
    public final ArrayList<Card> deck = new ArrayList<>();

    public Deck(){
        populateDeck();
    }

    private void populateDeck() {
        for (String face : faces ) {
            for (int i = 0; i < cards.length; i++) {
                Card card = new Card(face, cards[i], ranks[i]);
                deck.add(card);  
            }
        }
    }
}