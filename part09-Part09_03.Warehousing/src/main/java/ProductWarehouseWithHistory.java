public class ProductWarehouseWithHistory extends ProductWarehouse {

    private ChangeHistory changeHistory;

    public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance) {
        super(productName, capacity);
        super.addToWarehouse(initialBalance);
        this.changeHistory = new ChangeHistory();
        if (initialBalance >= 0.0 && initialBalance <= capacity) {
            this.changeHistory.add(initialBalance);
        }
    }

    public String history() {
        return changeHistory.toString();
    }

    public void addToWarehouse(double amount) {
        super.addToWarehouse(amount);
        double newBalance = super.getBalance();
        changeHistory.add(newBalance);
    }

    public double takeFromWarehouse(double amount) {
        double took = super.takeFromWarehouse(amount);

        double newBalance = super.getBalance();
        changeHistory.add(newBalance);

        return took;
    }

    public void printAnalysis() {
        System.out.println("Product: " + super.getName());
        System.out.println("History: " + this.history());
        System.out.println("Largest amount of product: " + changeHistory.maxValue());
        System.out.println("Smallest amount of product: " + changeHistory.minValue());
        System.out.println("Average: " + String.format("%.1f", changeHistory.average()));
    }

}
