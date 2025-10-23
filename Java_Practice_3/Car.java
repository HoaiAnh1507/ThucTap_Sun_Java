public class Car extends Vehicle {
    private int seats;
    private String engineType;

    public Car(String vehicleNumber, Manufacturer manufacturer, int year, String color, Owner owner, int seats, String engineType) {
        super(vehicleNumber, manufacturer, year, color, owner);
        if (seats <= 0) throw new IllegalArgumentException("Seats must be positive.");
        if (engineType == null || engineType.trim().isEmpty()) throw new IllegalArgumentException("Engine type required.");
        this.seats = seats;
        this.engineType = engineType.trim();
    }

    public int getSeats() {
        return seats;
    }

    public String getEngineType() {
        return engineType;
    }

    @Override
    public String getType() { return "Car"; }

    @Override
    public String toString() {
        return super.toString() + String.format("(seats=%d, engine=%s)", seats, engineType);
    }
}

