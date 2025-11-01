package com.facade.travel.model;

import java.util.Objects;

/**
 * Confirmación de la reserva generada por el Facade.
 * Resume los detalles de todos los subsistemas.
 */
public class BookingConfirmation {
    private final String bookingId;
    private final String details;

    public BookingConfirmation(String bookingId, String details) {
        this.bookingId = Objects.requireNonNull(bookingId, "bookingId");
        this.details = Objects.requireNonNull(details, "details");
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return "BookingConfirmation{" +
                "bookingId='" + bookingId + '\'' +
                ", details='" + details + '\'' +
                '}';
    }
}