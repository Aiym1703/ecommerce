package Decorator;

public class DecoratorMain {
    public static void main(String[] args) {
        ProductDecorator laptop =
                new DiscountDecorator(new GiftWrapDecorator(new BasicProduct("Laptop", 1000)));

        System.out.println("Selected: " + laptop.getDescription());
        System.out.println("Final price: $" + laptop.getPrice());
    }
}
