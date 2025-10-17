import java.util.ArrayList;
import java.util.Objects;

public class BoxWithMaxWeight extends Box{
    
    private int capacity;
    private ArrayList<Item> items;

    public BoxWithMaxWeight(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    @Override
    public void add(Item item) {        
        if (Objects.isNull(item)) {
            return;
        } 
        int currentWeight = 0;
        for (Item i : items) {
            currentWeight += i.getWeight();
        }
        if (currentWeight + item.getWeight() <= capacity) {
            items.add(item);
        }       
    }

    @Override
    public boolean isInBox(Item item) {
        if (Objects.isNull(item)) {
            return false;
        }
        return items.contains(item);
    }

    
    
}
