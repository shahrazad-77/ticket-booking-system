package edu.course.booking;

public class BookingManager {

    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;
    private final DiscountCalculator discountCalculator;

    public BookingManager(IPaymentGateway paymentGateway, INotificationService notificationService, IEventRepository eventRepository, DiscountCalculator discountCalculator) {

        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.eventRepository = eventRepository;
        this.discountCalculator = discountCalculator;
    }

    public String book(BookingRequest request) {

        if (request == null || request.getCustomerId() == null || request.getCustomerId().isBlank() || request.getEventId() == null ||
                request.getEventId().isBlank() || request.getTickets() < 1 || request.getTickets() > 5 || request.getPricePerTicket() <= 0) {
            throw new IllegalArgumentException("Invalid booking request");}

        if (eventRepository.isSoldOut(request.getEventId())) {
                throw new IllegalStateException("Event is sold out");
            }


        int subtotal = request.getTickets() * request.getPricePerTicket();

        int discountPercentage = discountCalculator.calculateDiscountPercentage(
                request.getCustomerType(),
                request.getTotalOrdersInLastYear(),
                request.isSubscribedToNewsletter()
        );
        int discount = subtotal * discountPercentage / 100;
        int finalAmount = subtotal - discount;

        String transactionId = paymentGateway.processPayment(request.getCustomerId(), finalAmount);
        eventRepository.saveBooking(request);
        notificationService.sendConfirmation(request);

        return transactionId;
    }
}