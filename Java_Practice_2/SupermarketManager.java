package Java_Practice_2;

import java.time.LocalDate;

public class SupermarketManager {
    public static void main(String[] args) {
        InventoryManagement inv = new InventoryManagement();

        inv.addGoods(new Food("F01", "Milk", 10, 2.5,
                LocalDate.of(2025, 9, 1),
                LocalDate.of(2025, 10, 15),
                "Vinamilk"));

        inv.addGoods(new Electronics("E01", "Fan", 2, 500, 12, 0.5));

        inv.addGoods(new Crockery("C01", "Bowl Set", 60, 20,
                "Minh Long", LocalDate.of(2025, 10, 1)));

        inv.displayAll();
    }
}
