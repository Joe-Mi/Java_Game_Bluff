import java.util.ArrayList;

public class Bot extends Player {
    Card targetCard;
    Card bluffCard;
    Card selectedCard;
    private final ArrayList<Card> possibleCards = new ArrayList<>();

    public void checkCards(Card card) {
        targetCard = card;
        possibleCards.clear();
        if (card == null) {
            return;
        }

        int expectedRank = nextRank(card.rank);
        for (Card handCard : Hand) {
            if (handCard.rank == expectedRank) {
                possibleCards.add(handCard);
            }
        }
    }

    public void selectCard() {
        if (targetCard == null || Hand.isEmpty()) {
            throw new IllegalStateException("The bot needs a target card and a non-empty hand.");
        }

        int expectedRank = nextRank(targetCard.rank);
        selectedCard = possibleCards.isEmpty() ? Hand.get(0) : possibleCards.get(0);
        bluffCard = selectedCard.rank == expectedRank
                ? selectedCard
                : new Card(selectedCard.face, rankName(expectedRank), expectedRank);
    }

    public void playACard() {
        selectCard();
        System.out.println("The last claimed card was the " + targetCard.num + " of " + targetCard.face);
        System.out.println("I play the " + bluffCard.num + " of " + bluffCard.face);
    }

    public boolean callUser(User user, int turnsPlayed) {
        if (user == null) {
            return false;
        }

        int turns = Math.max(turnsPlayed, 1);
        double confidence = (user.confidence * 10.0 / turns) * user.pokerface;
        double fear = (user.fear * 10.0 / turns) * user.pokerface;
        return confidence <= 60 || fear >= 50;
    }

    private int nextRank(int rank) {
        return rank % 13 + 1;
    }

    private String rankName(int rank) {
        if (rank == 1) {
            return "A";
        }
        if (rank <= 10) {
            return String.valueOf(rank);
        }
        if (rank == 11) {
            return "J";
        }
        if (rank == 12) {
            return "Q";
        }
        return "K";
    }
}
