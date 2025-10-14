package Decorator;

public class GiftWrapDecorator implements ProductDecorator {
    private ProductDecorator product;

    public GiftWrapDecorator(ProductDecorator product) {
        this.product = product;
    }

    public double getPrice() { return product.getPrice() + 5.0; }
    public String getDescription() { return product.getDescription() + " +  Gift Wrap"; }
}
