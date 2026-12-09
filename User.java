import java.util.Scanner;

public class User extends Player {
    Card bluffCard;
    Card selectedCard;

    public void promptUser(Scanner scanner) {
        System.out.println("Your turn. Choose a card to play:");
        displayHand();

        String choice;
        while (true) {
            System.out.println("Type Y to play truthfully, or N to bluff:");
            choice = scanner.nextLine().trim();
            if (choice.equalsIgnoreCase("Y") || choice.equalsIgnoreCase("N")) {
                break;
            }
            System.out.println("Please enter Y or N.");
        }

        selectedCard = selectCard(scanner);
        if (choice.equalsIgnoreCase("Y")) {
            bluffCard = selectedCard;
            return;
        }

        String face = selectFace(scanner);
        String rankName;
        int rank;
        while (true) {
            System.out.println("What rank are you claiming (A, 2-10, J, Q, K)?");
            rankName = scanner.nextLine().trim().toUpperCase();
            rank = parseRank(rankName);
            if (rank != 0) {
                break;
            }
            System.out.println("Please enter A, 2-10, J, Q, or K.");
        }

        bluffCard = new Card(face, rankName, rank);
    }

    private Card selectCard(Scanner scanner) {
        while (true) {
            System.out.println("Enter the number of the card to play:");
            String input = scanner.nextLine().trim();
            try {
                int cardIndex = Integer.parseInt(input) - 1;
                if (cardIndex >= 0 && cardIndex < Hand.size()) {
                    return Hand.get(cardIndex);
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid card number.");
                continue;
            }
            System.out.println("That card number is not in your hand.");
        }
    }

    private String selectFace(Scanner scanner) {
        String[] faces = {"Hearts", "Daimonds", "Spades", "Clovers"};
        while (true) {
            System.out.println("What suit are you claiming (Hearts, Daimonds, Spades, Clovers)?");
            String input = scanner.nextLine().trim();
            for (String face : faces) {
                if (face.equalsIgnoreCase(input)) {
                    return face;
                }
            }
            System.out.println("Please enter one of the listed suits.");
        }
    }

    private int parseRank(String rankName) {
        if (rankName.equals("A")) {
            return 1;
        }
        if (rankName.equals("J")) {
            return 11;
        }
        if (rankName.equals("Q")) {
            return 12;
        }
        if (rankName.equals("K")) {
            return 13;
        }
        try {
            int rank = Integer.parseInt(rankName);
            return rank >= 2 && rank <= 10 ? rank : 0;
        } catch (NumberFormatException exception) {
            return 0;
        }
    }
}
