import java.time.Year;

public abstract class Vehicle {
    protected String vehicleNumber; // unique, exactly 5 chars
    protected Manufacturer manufacturer;
    protected int year;
    protected String color;
    protected Owner owner;

    public Vehicle(String vehicleNumber, Manufacturer manufacturer, int year, String color, Owner owner) {
        if (vehicleNumber == null || vehicleNumber.trim().length() != 5)
            throw new IllegalArgumentException("Vehicle number must be exactly 5 characters.");
        int current = Year.now().getValue();
        if (year > current || year <= 2000) throw new IllegalArgumentException("Year must be >2000 and <= current year.");
        if (color == null || color.trim().isEmpty()) throw new IllegalArgumentException("Color required.");
        if (owner == null) throw new IllegalArgumentException("Owner required.");
        this.vehicleNumber = vehicleNumber.trim();
        this.manufacturer = manufacturer;
        this.year = year;
        this.color = color.trim();
        this.owner = owner;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public Owner getOwner() {
        return owner;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return String.format("%s[number=%s, manu=%s, year=%d, color=%s, owner=%s]",
                getType(), vehicleNumber, manufacturer, year, color, owner.getCmnd());
    }
}
