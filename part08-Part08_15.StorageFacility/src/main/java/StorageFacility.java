import java.util.HashMap;
import java.util.Objects;
import java.util.ArrayList;

public class StorageFacility {

    private HashMap<String, ArrayList<String>> storage;

    public StorageFacility() {
        this.storage = new HashMap<>();
    }

    public void add(String unit, String item) {
        storage.putIfAbsent(unit, new ArrayList<>());

        ArrayList<String> items = storage.get(unit);

        items.add(item);
    }

    public ArrayList<String> contents(String storageUnit) {
        return storage.getOrDefault(storageUnit, new ArrayList<>());
    }

    public void remove(String storageUnit, String item) {
        ArrayList<String> items = storage.get(storageUnit);
        if (Objects.isNull(items)) {
            return;
        }

        items.remove(item);

        if (items.isEmpty()) {
            storage.remove(storageUnit);
        }        
    }

    public ArrayList<String> storageUnits() {
        return new ArrayList<>(storage.keySet());
    }
}
