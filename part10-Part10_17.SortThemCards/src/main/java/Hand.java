import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hand implements Comparable<Hand> {

    private List<Card> cards;

    public Hand() {
        this.cards = new ArrayList<>();
    }

    public void add(Card card) {
        if (card == null)
            return;
        cards.add(card);
    }

    public void print() {
        cards.stream()
            .forEach(card -> System.out.println(card));
    }

    public void sort() {
        Collections.sort(cards);
    }

    @Override
    public int compareTo(Hand other) {
        if (other == null) {
            return 1;
        }
        int thisSum = this.cards.stream().mapToInt(Card::getValue).sum();
        int otherSum = other.cards.stream().mapToInt(Card::getValue).sum();
        return thisSum - otherSum;
    }

    public void sortBySuit() {
        Collections.sort(cards, new BySuitInValueOrder());
    }
}
