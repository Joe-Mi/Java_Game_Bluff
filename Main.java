import java.util.Scanner;

public class Main {
    private static final int STARTING_HAND_SIZE = 10;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Deck deck = new Deck();
            User user = new User();
            Bot bot = new Bot();
            Session session = new Session(deck.deck);

            session.dealStartingHands(user, bot, STARTING_HAND_SIZE);

            Card openingCard = session.deal();
            if (openingCard == null) {
                System.out.println("No cards available to start the game.");
                return;
            }
            session.play(openingCard, openingCard);

            boolean playerTurn = true;
            int turnNumber = 0;

            while (!user.Hand.isEmpty() && !bot.Hand.isEmpty()) {
                Player playingPlayer = playerTurn ? user : bot;
                Player caller = playerTurn ? bot : user;
                Card actualCard;
                Card claimedCard;

                if (playerTurn) {
                    user.promptUser(scanner);
                    actualCard = user.selectedCard;
                    claimedCard = user.bluffCard;
                } else {
                    bot.checkCards(session.getProposedCard());
                    bot.playACard();
                    actualCard = bot.selectedCard;
                    claimedCard = bot.bluffCard;
                }

                playingPlayer.playCard(actualCard);
                session.play(actualCard, claimedCard);
                turnNumber++;

                boolean called;
                if (playerTurn) {
                    called = bot.callUser(user, turnNumber);
                    if (called) {
                        System.out.println("[bot] Calls your play.");
                    }
                } else {
                    called = promptUserToCall(scanner);
                }

                if (called) {
                    boolean claimIsValid = session.call();
                    Player penalizedPlayer = claimIsValid ? caller : playingPlayer;
                    penalizedPlayer.punish();

                    if (!session.collectPenaltyCard(penalizedPlayer)) {
                        System.out.println("The draw pile is empty; no penalty card is available.");
                    }
                }

                playerTurn = !playerTurn;
            }

            if (user.Hand.isEmpty() && bot.Hand.isEmpty()) {
                System.out.println("The game is a draw.");
            } else if (user.Hand.isEmpty()) {
                System.out.println("You (the player) win.");
            } else {
                System.out.println("You (the player) lost.");
            }
        }
    }

    private static boolean promptUserToCall(Scanner scanner) {
        while (true) {
            System.out.println("Type Y to call, or N to continue:");
            String choice = scanner.nextLine().trim();
            if (choice.equalsIgnoreCase("Y")) {
                return true;
            }
            if (choice.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
}
