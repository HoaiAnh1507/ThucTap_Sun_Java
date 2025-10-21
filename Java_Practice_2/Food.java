package Java_Practice_2;

import java.time.LocalDate;

public class Food extends Goods {
    private LocalDate manufactureDate;
    private LocalDate expiryDate;
    private String supplier;

    public Food(String code, String name, int quantity, double price,
                LocalDate manufactureDate, LocalDate expiryDate, String supplier) {
        super(code, name, quantity, price);
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate.isAfter(manufactureDate) ? expiryDate : manufactureDate;
        this.supplier = supplier;
    }

    @Override
    public double getVAT() { return 0.05; }

    @Override
    public String evaluateConsumption() {
        if (quantity > 0 && expiryDate.isBefore(LocalDate.now()))
            return "Hard to sell (Expired)";
        return "No evaluation";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | Supplier: %s | MFG: %s | EXP: %s",
            supplier, manufactureDate, expiryDate
        );
    }
}
