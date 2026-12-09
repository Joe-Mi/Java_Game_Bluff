import java.util.ArrayList;

abstract class Player {

    int confidence = 0;
    int fear = 0;

    //pokercface is factor by whic the player shows
    // current state of mind ( how fearful or confident they are).
    float pokerface = 1.2f;

    //the players card are stored in the Arraylist Hand.
    protected final ArrayList<Card> Hand = new ArrayList<>();

    public void collectCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null.");
        }
        Hand.add(card);
    }

    //For the respective player to view the cards in their hand.
    public void displayHand(){
        System.out.println("Below are the cards in your hand: ");
        int i = 1;
        for(Card card: Hand){
            System.out.println("." + i + " " + card.face + " " + card.num);
            i++;
        }
    }

    //add confindence or fear;
    public void playCard(Card card) {
        if (card == null || !Hand.remove(card)) {
            throw new IllegalArgumentException("The played card is not in this player's hand.");
        }

        confidence += 2;
        fear -= 1;
    }

    public void punish() {
        if(confidence == 0){
            confidence -= 20;
        }
        fear += 10;
    }

    public void Reward() {
        if(confidence == 0){
            confidence -= 20;
        }
        fear += 10;
    }

}
