import java.util.ArrayList;

public class ChangeHistory {

    private ArrayList<Double> changeHistory;

    public ChangeHistory() {
        changeHistory = new ArrayList<>();
    }

    public void add(double status) {
        this.changeHistory.add(status);
    }

    public void clear() {
        this.changeHistory.clear();
    }

    public String toString() {
        return changeHistory.toString();
    }

    public double maxValue() {
        if (changeHistory.isEmpty()) {
            return 0.0;
        }
        return changeHistory.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(0.0);
    }

    public double minValue() {
        if (changeHistory.isEmpty()) {
            return 0.0;
        }
        return changeHistory.stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElse(0.0);
    }

    public double average() {
        if (changeHistory.isEmpty()) {
            return 0.0;
        }
        return changeHistory.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }
}
