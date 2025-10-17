import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<String, Item> cart;

    public ShoppingCart() {
        this.cart = new HashMap<>();
    }

    public void add(String product, int price) {
        if (product == null || product.isEmpty() || price < 0) {
            return;
        }
        if (cart.containsKey(product)) {
            cart.get(product).increaseQuantity();
        } else {            
            cart.put(product, new Item(product, 1, price));
        }        
    }

    public int price() {        
        return cart.values().stream()
            .mapToInt(Item::price)
            .sum();
    }

    public void print() {
        for (Item item : cart.values()) {
            System.out.println(item.toString());
        }
    }
    
}
