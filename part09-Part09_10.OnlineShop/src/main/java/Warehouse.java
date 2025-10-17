import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Warehouse {

    private Map<String, Integer> productStock;
    private Map<String, Integer> productPrices;

    public Warehouse() {
        this.productStock = new HashMap<>();
        this.productPrices = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock) {
        if (Objects.isNull(product)) {
            return;
        }
        if (product.isEmpty() || price < 0 || stock < 0) {
            return;
        }
        productStock.put(product, stock);
        productPrices.put(product, price);
    }

    public int price(String product) {
        if (Objects.isNull(product)) {
            return -99;
        }
        if (product.isEmpty()) {
            return -99;
        }
        return productPrices.getOrDefault(product, -99);
    }

    public int stock(String product) {
        if (Objects.isNull(product)) {
            return -1;
        }
        if (product.isEmpty()) {
            return 0;
        }
        return productStock.getOrDefault(product, 0);
    }

    public boolean take(String product) {
        if (product == null || product.isEmpty() || !productStock.containsKey(product)) {
            return false;
        }
        int stock = productStock.get(product);
        if (stock <= 0) {
            return false;
        }
        return productStock.replace(product, stock, stock - 1);
    }

    public Set<String> products() {
        return productPrices.keySet();
    }
}
