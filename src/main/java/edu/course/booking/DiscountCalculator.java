package edu.course.booking;

public class DiscountCalculator {

    public int calculateDiscountPercentage(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        if (customerType == null) {
            throw new IllegalArgumentException("Customer type cannot be null");
        }

        if (totalOrdersInLastYear < 0) {
            throw new IllegalArgumentException("Orders cannot be negative");
        }

        if (customerType == CustomerType.NEW && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("New customers cannot have 10 or more orders");
        }

        int discount = 5;

        if (subscribedToNewsletter) {
            discount += 2;
        }

        if (customerType == CustomerType.REGULAR) {
            discount += 3;
        }

        if (customerType == CustomerType.PREMIUM) {
            discount += 5;
        }

        if (totalOrdersInLastYear >= 10) {
            discount += 5;
        }

        return Math.min(discount, 15);
    }
}