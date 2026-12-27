package edu.course.booking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    @Test
    void shouldApplyBaseDiscountForNewCustomer() {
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
}