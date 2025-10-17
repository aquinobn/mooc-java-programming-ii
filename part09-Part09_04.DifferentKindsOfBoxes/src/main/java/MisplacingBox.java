import java.util.ArrayList;
import java.util.Objects;

public class MisplacingBox extends Box {

    private ArrayList<Item> items;    

    public MisplacingBox() {
        this.items = new ArrayList<>();
    }

    @Override
    public void add(Item item) {
        if (Objects.isNull(item)) {
            return;
        }
        items.add(item);        
    }

    @Override
    public boolean isInBox(Item item) {        
        return false;
    }
    
    
}
