package Facade;

public class CheckoutFacade {
    private PaymentSystem payment;
    private NotificationSystem notifier;
    private InventorySystem inventory;

    public CheckoutFacade() {
        this.payment = new PaymentSystem();
        this.notifier = new NotificationSystem();
        this.inventory = new InventorySystem();
    }

    public void completeOrder(Product product) {
        System.out.println(" Starting checkout for: " + product.getName());
        payment.processPayment(product.getPrice());
        inventory.updateStock(product);
        notifier.sendEmail("Your order for " + product.getName() + " has been placed!");
        System.out.println("✅ Order completed.\n");
    }
}
