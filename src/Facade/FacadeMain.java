package Facade;

public class FacadeMain {
    public static void main(String[] args) {
        Product phone = new Product("Smartphone", 1000);
        CheckoutFacade checkout = new CheckoutFacade();
        checkout.completeOrder(phone);
    }
}
