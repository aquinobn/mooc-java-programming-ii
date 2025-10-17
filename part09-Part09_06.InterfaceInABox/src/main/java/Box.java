import java.util.ArrayList;
import java.util.Objects;

public class Box implements Packable {

    private ArrayList<Packable> packages;
    private double maxWeight;

    public Box(double maximumCapacity) {
        this.maxWeight = maximumCapacity;
        this.packages = new ArrayList<>();
    }

    public void add(Packable newPackage) {
        if (Objects.isNull(newPackage)) {
            return;
        }
        if (this.weight() + newPackage.weight() <= maxWeight) {
            packages.add(newPackage);
        }
    }

    @Override
    public double weight() {
        double weight = packages.stream()
                .mapToDouble(Packable::weight)
                .sum();
        return weight;
    }

    @Override
    public String toString() {
        String s = String.format("Box: %d items, total weight %.1f kg", packages.size(), this.weight());
        // remove an accidental trailing dot if present (makes the output robust)
        if (s.endsWith(".")) {
            s = s.substring(0, s.length() - 1);
        }
        return s;
    }

}
