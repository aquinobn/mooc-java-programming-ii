import java.util.HashMap;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.List;

public class VehicleRegistry {

    private HashMap<LicensePlate, String> vehicleRegistry;

    public VehicleRegistry() {
        this.vehicleRegistry = new HashMap<>();
    }

    public boolean add(LicensePlate licencePlate, String owner) {
        if (vehicleRegistry.containsKey(licencePlate)) {
            return false;
        }
        vehicleRegistry.put(licencePlate, owner);
        return true;
    }

    public String get(LicensePlate licensePlate) {
        return vehicleRegistry.getOrDefault(licensePlate, null);
    }

    public boolean remove(LicensePlate licensePlate) {
        if (!vehicleRegistry.containsKey(licensePlate)) {
            return false;
        }
        vehicleRegistry.remove(licensePlate);
        return true;
    }

    public void printLicensePlates() {
        if (Objects.isNull(vehicleRegistry)) {
            return;
        }
        for (LicensePlate licensePlate : vehicleRegistry.keySet()) {
            System.out.println(licensePlate.toString());
        }
    }

    public void printOwners() {
        if (Objects.isNull(vehicleRegistry)) {
            return;
        }
        List<String> uniqueOwners = vehicleRegistry.values().stream()
                .distinct()
                .collect(Collectors.toList());
        for (String owner : uniqueOwners) {
            System.out.println(owner);
        }
    }

}
