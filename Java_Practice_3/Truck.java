public class Truck extends Vehicle {
    private double tonnage;

    public Truck(String vehicleNumber, Manufacturer manufacturer, int year, String color, Owner owner, double tonnage) {
        super(vehicleNumber, manufacturer, year, color, owner);
        if (tonnage <= 0) throw new IllegalArgumentException("Tonnage must be positive.");
        this.tonnage = tonnage;
    }

    public double getTonnage() {
        return tonnage;
    }

    @Override
    public String getType() { return "Truck"; }

    @Override
    public String toString() {
        return super.toString() + String.format("(tonnage=%.2f)", tonnage);
    }
}
