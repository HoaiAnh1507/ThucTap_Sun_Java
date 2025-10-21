package Java_Practice_2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Crockery extends Goods {
    private String manufacturer;
    private LocalDate importDate;

    public Crockery(String code, String name, int quantity, double price,
                    String manufacturer, LocalDate importDate) {
        super(code, name, quantity, price);
        this.manufacturer = manufacturer;
        this.importDate = importDate;
    }

    @Override
    public double getVAT() { return 0.1; }

    @Override
    public String evaluateConsumption() {
        long daysStored = ChronoUnit.DAYS.between(importDate, LocalDate.now());
        if (quantity > 50 && daysStored > 10)
            return "Slow selling";
        return "No evaluation";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | Manufacturer: %s | Import Date: %s",
            manufacturer, importDate
        );
    }
}
