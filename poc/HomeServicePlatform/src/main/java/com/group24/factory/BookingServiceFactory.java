package com.group24.factory;


import com.group24.service.booking.core.BookingService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BookingServiceFactory {

    private final BookingService syncBookingService;
    private final BookingService asyncBookingService;

    @Value("${booking.architecture.use-kafka:false}")
    private boolean useKafka;

    public BookingServiceFactory(
            @Qualifier("syncBookingService") BookingService syncBookingService,
            @Qualifier("asyncBookingService") BookingService asyncBookingService) {
        this.syncBookingService = syncBookingService;
        this.asyncBookingService = asyncBookingService;
    }

    public BookingService getBookingService() {
        return useKafka ? asyncBookingService : syncBookingService;
    }

    public String getCurrentArchitecture() {
        return useKafka ? "Event-Driven (Kafka)" : "Synchronous (Direct DB)";
    }
}
