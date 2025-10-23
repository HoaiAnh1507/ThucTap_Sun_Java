
// File: VehicleManager.java
import java.util.*;
import java.util.stream.Collectors;

public class VehicleManager {
    private List<Vehicle> list = new ArrayList<>();

    public boolean addVehicle(Vehicle v) {
        // check unique vehicle number and unique owner cmnd
        if (findByVehicleNumber(v.getVehicleNumber()) != null) {
            return false;
        }
        // owner cmnd uniqueness across owners: if owner cmnd exists, it's allowed if same owner? requirement says each owner has unique identity card number => cannot add different owner with same cmnd; but same owner may own multiple vehicles - allowed.
        // So we'll not forbid same owner owning many vehicles. But two different owners cannot have same CMND - enforced by Owner equals/hash.
        list.add(v);
        return true;
    }

    public Vehicle findByVehicleNumber(String number) {
        for (Vehicle v : list) if (v.getVehicleNumber().equals(number)) return v;
        return null;
    }

    public List<Vehicle> findByOwnerCmnd(String cmnd) {
        return list.stream().filter(v -> v.getOwner().getCmnd().equals(cmnd)).collect(Collectors.toList());
    }

    public int deleteByManufacturer(Manufacturer m) {
        int before = list.size();
        list.removeIf(v -> v.getManufacturer() == m);
        return before - list.size();
    }

    public Manufacturer manufacturerWithMostVehicles() {
        if (list.isEmpty()) return null;
        Map<Manufacturer, Long> counts = list.stream().collect(Collectors.groupingBy(Vehicle::getManufacturer, Collectors.counting()));
        return counts.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
    }

    public List<Map.Entry<Manufacturer, Long>> sortedManufacturersByCountDesc() {
        Map<Manufacturer, Long> counts = list.stream().collect(Collectors.groupingBy(Vehicle::getManufacturer, Collectors.counting()));
        return counts.entrySet().stream().sorted((a,b)->Long.compare(b.getValue(), a.getValue())).collect(Collectors.toList());
    }

    public Map<String, Long> statisticsByType() {
        return list.stream().collect(Collectors.groupingBy(Vehicle::getType, Collectors.counting()));
    }

    public List<Vehicle> getAll() { return new ArrayList<>(list); }
}
