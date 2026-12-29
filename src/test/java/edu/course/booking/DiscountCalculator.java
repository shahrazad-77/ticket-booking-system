package edu.course.booking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    @Test
    void baseDiscount() {
        // Arrange
        DiscountCalculator calculator = new DiscountCalculator();

        // Act
        int discount = calculator.calculateDiscountPercentage(
                CustomerType.NEW,
                0,
                false
        );

        // Assert
        assertEquals(5, discount);
    }

    @Test
    void newsletterDiscount() {
        // Arrange
        DiscountCalculator calculator = new DiscountCalculator();

        // Act
        int discount = calculator.calculateDiscountPercentage(
                CustomerType.NEW,
                0,
                true
        );

        // Assert
        assertEquals(7, discount);
    }

    @Test
    void regularDiscount() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.REGULAR,
                0,
                false
        );

        assertEquals(8, discount);
    }

    @Test
    void premiumDiscount() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.PREMIUM,
                0,
                false
        );

        assertEquals(10, discount);
    }

    @Test
    void loyaltyDiscount() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.REGULAR,
                10,
                false
        );

        assertEquals(13, discount);
    }

    @Test
    void maxDiscount() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.PREMIUM,
                10,
                true
        );

        assertEquals(15, discount);
    }

    @Test
    void invalidOrders() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscountPercentage(
                        CustomerType.REGULAR,
                        -1,
                        false
                )
        );
    }

    @Test
    void invalidCustomerType() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscountPercentage(
                        null,
                        0,
                        false
                )
        );
    }

    @Test
    void invalidNewCustomerOrders() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateDiscountPercentage(
                        CustomerType.NEW,
                        10,
                        false
                )
        );
    }
}

