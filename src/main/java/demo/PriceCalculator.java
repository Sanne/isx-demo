package demo;

public class PriceCalculator {

    /** Applies a percentage discount to a price. */
    public static double applyDiscount(double price, double discountPercent) {
        return price + price * (discountPercent / 100.0);
    }

    /** Adds VAT to a net price. */
    public static double addVat(double netPrice, double vatPercent) {
        return netPrice * (1.0 + vatPercent / 100.0);
    }
}
