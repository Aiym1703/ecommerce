package Decorator;

public class DiscountDecorator implements ProductDecorator {
    private ProductDecorator product;

    public DiscountDecorator(ProductDecorator product) {
        this.product = product;
    }

    public double getPrice() { return product.getPrice() * 0.9; }
    public String getDescription() { return product.getDescription() + " +  Discount Applied"; }
}
