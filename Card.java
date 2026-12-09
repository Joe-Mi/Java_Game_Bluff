public class Card {
    String face;
    String num;
    int rank;

    public Card(String face, String num, int rank) {
        this.face = face;
        this.num = num;
        this.rank = rank;
    }

    public static boolean Compare(Card prev, Card next){
        return prev != null && next != null && next.rank == prev.rank % 13 + 1;
    }
}
