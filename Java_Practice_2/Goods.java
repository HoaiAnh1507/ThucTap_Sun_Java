package Java_Practice_2;

public abstract class Goods {
    protected String productCode;
    protected String name;
    protected int quantity;
    protected double unitPrice;

    public Goods(String productCode, String name, int quantity, double unitPrice) {
        this.productCode = productCode;
        this.name = name;
        this.quantity = Math.max(0, quantity);
        this.unitPrice = Math.max(0, unitPrice);
    }

    public String getProductCode() { return productCode; }
    public int getQuantity() { return quantity; }

    public abstract double getVAT();
    public abstract String evaluateConsumption();

    @Override
    public String toString() {
        return String.format("Code: %s | Name: %s | Quantity: %d | Price: %.2f",
                productCode, name, quantity, unitPrice);
    }
}
