import java.util.Comparator;

public class BySuitInValueOrder implements Comparator<Card> {

    @Override
    public int compare(Card c1, Card c2) {
        if (c1 == null && c2 == null) return 0;
        if (c1 == null) return -1;
        if (c2 == null) return 1;

        int suitCompare = c1.getSuit().ordinal() - c2.getSuit().ordinal();
        if (suitCompare != 0) {
            return suitCompare;
        }
        return c1.getValue() - c2.getValue();
    }
}
