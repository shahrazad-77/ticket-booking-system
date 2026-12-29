package edu.course.booking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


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

    @ParameterizedTest
    @CsvSource({
            "NEW, 0, false, 5",
            "NEW, 0, true, 7",
            "REGULAR, 0, false, 8",
            "PREMIUM, 0, false, 10",
            "REGULAR, 10, false, 13",
            "PREMIUM, 10, true, 15"
    })
    void discountCalculation(CustomerType type, int orders,
                             boolean newsletter, int expected) {

        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                type, orders, newsletter
        );

        assertEquals(expected, discount);
    }

    @Test
    void noLoyaltyAtNine() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.REGULAR, 9, false
        );

        assertEquals(8, discount);
    }

    @Test
    void newCustomerNineOrders() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.NEW, 9, false
        );

        assertEquals(5, discount);
    }

    @Test
    void maxDiscountExactly15() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.PREMIUM, 10, false
        );

        assertEquals(15, discount);
    }

    @Test
    void maxDiscountWithNewsletter() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.PREMIUM, 10, true
        );

        assertEquals(15, discount);
    }

    @Test
    void zeroOrders() {
        DiscountCalculator calculator = new DiscountCalculator();

        int discount = calculator.calculateDiscountPercentage(
                CustomerType.NEW, 0, false
        );

        assertEquals(5, discount);
    }

    @Test
    void oneNegativeOrder() {
        DiscountCalculator calculator = new DiscountCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateDiscountPercentage(
                        CustomerType.NEW, -1, false
                )
        );
    }
}

