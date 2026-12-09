import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class Session {
    private final Stack<Card> playedCards = new Stack<>();
    private final Stack<Card> availableCards = new Stack<>();
    private Card previousCard;
    private Card proposedCard;
    private Card currentCard;

    public Session(List<Card> deck) {
        if (deck == null) {
            throw new IllegalArgumentException("Deck cannot be null.");
        }

        ArrayList<Card> shuffledDeck = new ArrayList<>(deck);
        Collections.shuffle(shuffledDeck);
        availableCards.addAll(shuffledDeck);
    }

    public Card deal() {
        return availableCards.isEmpty() ? null : availableCards.pop();
    }

    public void dealStartingHands(Player firstPlayer, Player secondPlayer, int cardsPerPlayer) {
        if (firstPlayer == null || secondPlayer == null) {
            throw new IllegalArgumentException("Players cannot be null.");
        }
        if (firstPlayer == secondPlayer) {
            throw new IllegalArgumentException("Starting hands require two different players.");
        }
        if (cardsPerPlayer <= 0) {
            throw new IllegalArgumentException("Cards per player must be positive.");
        }
        if (availableCards.size() < cardsPerPlayer * 2L) {
            throw new IllegalArgumentException("Not enough cards to deal both starting hands.");
        }

        for (int i = 0; i < cardsPerPlayer; i++) {
            firstPlayer.collectCard(deal());
            secondPlayer.collectCard(deal());
        }
    }

    public boolean collectPenaltyCard(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        Card card = deal();
        if (card == null) {
            return false;
        }
        player.collectCard(card);
        return true;
    }

    public void play(Card card, Card claim) {
        if (card == null || claim == null) {
            throw new IllegalArgumentException("Played and claimed cards cannot be null.");
        }

        previousCard = proposedCard;
        proposedCard = claim;
        currentCard = card;
        playedCards.push(card);
        System.out.println("I play the " + claim.face + " " + claim.num);
    }

    public Card getProposedCard() {
        return proposedCard;
    }

    public boolean call() {
        return Card.Compare(previousCard, proposedCard)
                && currentCard != null
                && currentCard.rank == proposedCard.rank
                && currentCard.face.equalsIgnoreCase(proposedCard.face);
    }
}
