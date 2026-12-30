package edu.course.booking;

public class BookingRequest {

    private final String customerId;
    private final String eventId;
    private final int tickets;
    private final int pricePerTicket;
    private final CustomerType customerType;
    private final int totalOrdersInLastYear;
    private final boolean subscribedToNewsletter;

    public BookingRequest(String customerId, String eventId, int tickets, int pricePerTicket) {
        this.customerId = customerId;
        this.eventId = eventId;
        this.tickets = tickets;
        this.pricePerTicket = pricePerTicket;
        this.customerType =  CustomerType.NEW;
        this.totalOrdersInLastYear = 0;
        this.subscribedToNewsletter = false;
    }

    public BookingRequest(String customerId, String eventId,
                          int tickets, int pricePerTicket,
                          CustomerType customerType,
                          int totalOrdersInLastYear,
                          boolean subscribedToNewsletter) {
        this.customerId = customerId;
        this.eventId = eventId;
        this.tickets = tickets;
        this.pricePerTicket = pricePerTicket;
        this.customerType = customerType;
        this.totalOrdersInLastYear = totalOrdersInLastYear;
        this.subscribedToNewsletter = subscribedToNewsletter;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getEventId() {
        return eventId;
    }

    public int getTickets() {
        return tickets;
    }

    public int getPricePerTicket() {
        return pricePerTicket;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public int getTotalOrdersInLastYear() {
        return totalOrdersInLastYear;
    }

    public boolean isSubscribedToNewsletter() {
        return subscribedToNewsletter;
    }

}