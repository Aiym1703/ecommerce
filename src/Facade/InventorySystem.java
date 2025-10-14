package Facade;

public class InventorySystem {
    public void updateStock(Product product) {
        System.out.println(" Inventory updated for: " + product.getName());
    }
}
