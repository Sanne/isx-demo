package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PriceCalculatorTest {

    @Test
    void tenPercentOffOneHundred() {
        assertEquals(90.0, PriceCalculator.applyDiscount(100.0, 10.0), 0.001);
    }

    @Test
    void vatAddedToNetPrice() {
        assertEquals(121.0, PriceCalculator.addVat(100.0, 21.0), 0.001);
    }
}
