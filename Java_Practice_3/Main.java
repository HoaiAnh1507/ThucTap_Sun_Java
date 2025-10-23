
// File: Main.java
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static VehicleManager manager = new VehicleManager();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedSample();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addVehicleFlow(); break;
                    case "2": searchByNumber(); break;
                    case "3": findByOwner(); break;
                    case "4": deleteByManufacturer(); break;
                    case "5": showManufacturerMost(); break;
                    case "6": showManufacturersSorted(); break;
                    case "7": showStatsByType(); break;
                    case "8": listAll(); break;
                    case "0": running = false; break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
        System.out.println("Exit.");
    }

    private static void printMenu() {
        System.out.println("--- Vehicle Manager ---");
        System.out.println("1. Add vehicle");
        System.out.println("2. Search by vehicle number");
        System.out.println("3. Find vehicles by owner CMND");
        System.out.println("4. Delete all vehicles by manufacturer");
        System.out.println("5. Which manufacturer has most vehicles");
        System.out.println("6. Sort manufacturers by vehicle count (desc)");
        System.out.println("7. Statistics by vehicle type");
        System.out.println("8. List all vehicles");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static void addVehicleFlow() {
        System.out.print("Enter type (Car/Motorcycle/Truck): ");
        String type = sc.nextLine().trim();
        System.out.print("Vehicle number (exact 5 chars): ");
        String number = sc.nextLine().trim();
        System.out.print("Manufacturer (Honda/Yamaha/Toyota/Suzuki): ");
        Manufacturer manu = Manufacturer.fromString(sc.nextLine());
        System.out.print("Year: ");
        int year = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Color: ");
        String color = sc.nextLine().trim();

        // owner
        System.out.print("Owner CMND (12 digits): ");
        String cmnd = sc.nextLine().trim();
        System.out.print("Owner full name: ");
        String name = sc.nextLine().trim();
        System.out.print("Owner email: ");
        String email = sc.nextLine().trim();
        Owner owner = new Owner(cmnd, name, email);

        Vehicle v = null;
        if (type.equalsIgnoreCase("Car")) {
            System.out.print("Seats: ");
            int seats = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Engine type: ");
            String eng = sc.nextLine().trim();
            v = new Car(number, manu, year, color, owner, seats, eng);
        } else if (type.equalsIgnoreCase("Motorcycle")) {
            System.out.print("Capacity: ");
            int cap = Integer.parseInt(sc.nextLine().trim());
            v = new Motorcycle(number, manu, year, color, owner, cap);
        } else if (type.equalsIgnoreCase("Truck")) {
            System.out.print("Tonnage: ");
            double ton = Double.parseDouble(sc.nextLine().trim());
            v = new Truck(number, manu, year, color, owner, ton);
        } else {
            System.out.println("Unknown vehicle type.");
            return;
        }

        boolean ok = manager.addVehicle(v);
        System.out.println(ok ? "Added." : "Vehicle number already exists. Not added.");
    }

    private static void searchByNumber() {
        System.out.print("Enter vehicle number: ");
        String num = sc.nextLine().trim();
        Vehicle v = manager.findByVehicleNumber(num);
        if (v == null) System.out.println("Not found."); else System.out.println(v);
    }

    private static void findByOwner() {
        System.out.print("Enter owner CMND: ");
        String cmnd = sc.nextLine().trim();
        List<Vehicle> found = manager.findByOwnerCmnd(cmnd);
        if (found.isEmpty()) System.out.println("No vehicles for this owner.");
        else found.forEach(System.out::println);
    }

    private static void deleteByManufacturer() {
        System.out.print("Enter manufacturer to delete (Honda/Yamaha/Toyota/Suzuki): ");
        Manufacturer m = Manufacturer.fromString(sc.nextLine());
        int removed = manager.deleteByManufacturer(m);
        System.out.println("Removed " + removed + " vehicles.");
    }

    private static void showManufacturerMost() {
        Manufacturer m = manager.manufacturerWithMostVehicles();
        if (m == null) System.out.println("No vehicles."); else System.out.println("Manufacturer with most vehicles: " + m);
    }

    private static void showManufacturersSorted() {
        List<Map.Entry<Manufacturer, Long>> list = manager.sortedManufacturersByCountDesc();
        if (list.isEmpty()) System.out.println("No vehicles.");
        else list.forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
    }

    private static void showStatsByType() {
        Map<String, Long> stats = manager.statisticsByType();
        if (stats.isEmpty()) System.out.println("No vehicles.");
        else stats.forEach((k,v) -> System.out.println(k + ": " + v));
    }

    private static void listAll() {
        List<Vehicle> all = manager.getAll();
        if (all.isEmpty()) System.out.println("No vehicles.");
        else all.forEach(System.out::println);
    }

    private static void seedSample() {
        try {
            Owner o1 = new Owner("012345678901", "Nguyen Van A", "a@example.com");
            Owner o2 = new Owner("111111111111", "Tran Thi B", "b@example.com");
            manager.addVehicle(new Car("A1234", Manufacturer.Toyota, 2010, "Red", o1, 4, "V8"));
            manager.addVehicle(new Motorcycle("B5678", Manufacturer.Honda, 2018, "Black", o2, 150));
            manager.addVehicle(new Truck("C0001", Manufacturer.Suzuki, 2020, "White", o1, 2.5));
        } catch (Exception e) {
            // ignore seed errors
        }
    }
}