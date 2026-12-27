package edu.course.booking;

public class DiscountCalculator {

    public int calculateDiscountPercentage(
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        int discount = 5;

        if (subscribedToNewsletter) {
            discount += 2;
        }

        return discount;
    }
}