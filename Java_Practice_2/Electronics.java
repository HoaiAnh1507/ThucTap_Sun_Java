package Java_Practice_2;

public class Electronics extends Goods {
    private int warrantyMonths;
    private double powerKW;

    public Electronics(String code, String name, int quantity, double price,
                       int warrantyMonths, double powerKW) {
        super(code, name, quantity, price);
        this.warrantyMonths = Math.max(0, warrantyMonths);
        this.powerKW = Math.max(0, powerKW);
    }

    @Override
    public double getVAT() { return 0.1; }

    @Override
    public String evaluateConsumption() {
        if (quantity < 3)
            return "Fast selling";
        return "No evaluation";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | Warranty: %d months | Power: %.2f KW",
            warrantyMonths, powerKW
        );
    }
}
