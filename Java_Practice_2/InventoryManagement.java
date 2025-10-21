package Java_Practice_2;

import java.util.ArrayList;

public class InventoryManagement {
    private ArrayList<Goods> goodsList = new ArrayList<>();

    public boolean addGoods(Goods g) {
        for (Goods item : goodsList) {
            if (item.getProductCode().equalsIgnoreCase(g.getProductCode()))
                return false; // Duplicate code
        }
        goodsList.add(g);
        return true;
    }

    public void displayAll() {
        for (Goods g : goodsList) {
            System.out.println(g);
            System.out.println("VAT: " + (g.getVAT() * 100) + "% | Evaluation: " + g.evaluateConsumption());
            System.out.println("---------------------------------------------------");
        }
    }
}
