package edu.course.booking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;


class BookingManagerTest {

    @Test
    void bookSuccess() {
        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);
        BookingRequest req = new BookingRequest("C101", "E201", 2, 1500,  CustomerType.NEW, 0, false);

        when(er.isSoldOut("E201")).thenReturn(false);
        when(pg.processPayment("C101", 2850)).thenReturn("TXN-001");

        String res = bm.book(req);
        assertEquals("TXN-001", res);

        verify(er).isSoldOut("E201");
        verify(pg).processPayment("C101", 2850);
        verify(er).saveBooking(any());
        verify(ns).sendConfirmation(any());
    }

    @Test
    void bookingAppliesDiscountBeforePayment() {
        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);

        BookingRequest req = new BookingRequest(
                "C101", "E201", 2, 1500,
                CustomerType.PREMIUM, 10, true
        );

        when(er.isSoldOut("E201")).thenReturn(false);
        when(pg.processPayment("C101", 2550)).thenReturn("TXN-002");

        String result = bm.book(req);

        assertEquals("TXN-002", result);

        verify(pg).processPayment("C101", 2550);
    }

    @ParameterizedTest
    @MethodSource("invalidRequests")
    void invalidRequest(BookingRequest request) {

        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);

        assertThrows(IllegalArgumentException.class, () -> bm.book(request));

        verifyNoInteractions(pg, ns, er);
    }

    static Stream<BookingRequest> invalidRequests() {
        return Stream.of(
                new BookingRequest(null, "E201", 2, 1500),
                new BookingRequest("", "E201", 2, 1500),
                new BookingRequest("   ", "E201", 2, 1500),
                new BookingRequest("C101", null, 2, 1500),
                new BookingRequest("C101", "", 2, 1500),
                new BookingRequest("C101", "   ", 2, 1500),
                new BookingRequest("C101", "E201", 0, 1500),
                new BookingRequest("C101", "E201", 6, 1500),
                new BookingRequest("C101", "E201", 2, 0),
                new BookingRequest("C101", "E201", 2, -100)
        );
    }

    @Test
    void soldOut() {

        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);
        BookingRequest request = new BookingRequest("C101", "E201", 2, 1500, CustomerType.NEW, 0, false);

        when(er.isSoldOut("E201")).thenReturn(true);
        assertThrows(IllegalStateException.class, () -> bm.book(request));

        verify(er).isSoldOut("E201");
        verifyNoInteractions(pg, ns);
        verify(er, never()).saveBooking(any());
    }
    @Test
    void paymentFailed() {
        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);

        BookingRequest request = new BookingRequest("C101", "E201", 2, 1500, CustomerType.NEW, 0, false);

        when(er.isSoldOut("E201")).thenReturn(false);
        when(pg.processPayment("C101", 2850)).thenThrow(new RuntimeException("Payment failed"));


        assertThrows(RuntimeException.class, () -> bm.book(request));
        verify(er).isSoldOut("E201");
        verify(pg).processPayment("C101", 2850);
        verify(er, never()).saveBooking(any());
        verifyNoInteractions(ns);
    }

    @Test
    void integerDiscountTest() {
        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);

        BookingRequest request = new BookingRequest(
                "C101", "E201", 1, 101,
                CustomerType.NEW, 0, false
        );

        when(er.isSoldOut("E201")).thenReturn(false);
        when(pg.processPayment("C101", 96)).thenReturn("TXN-003");

        String result = bm.book(request);

        assertEquals("TXN-003", result);

        // 101 * 5 / 100 = 5 using integer division
        // Final amount = 101 - 5 = 96
        verify(pg).processPayment("C101", 96);
    }

    @Test
    void bookingAcceptsFiveTickets() {
        IPaymentGateway pg = mock(IPaymentGateway.class);
        INotificationService ns = mock(INotificationService.class);
        IEventRepository er = mock(IEventRepository.class);
        DiscountCalculator dc = new DiscountCalculator();

        BookingManager bm = new BookingManager(pg, ns, er, dc);
        BookingRequest request = new BookingRequest(
                "C101", "E201", 5, 1500,
                CustomerType.NEW, 0, false
        );

        when(er.isSoldOut("E201")).thenReturn(false);
        when(pg.processPayment("C101", 7125)).thenReturn("TXN-004");

        String result = bm.book(request);

        assertEquals("TXN-004", result);
        verify(pg).processPayment("C101", 7125);
    }

}