public class Motorcycle extends Vehicle {
    private int capacity;

    public Motorcycle(String vehicleNumber, Manufacturer manufacturer, int year, String color, Owner owner, int capacity) {
        super(vehicleNumber, manufacturer, year, color, owner);
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String getType() { return "Motorcycle"; }

    @Override
    public String toString() {
        return super.toString() + String.format("(capacity=%d)", capacity);
    }
}
