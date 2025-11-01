package com.facade.travel.model;

import java.time.LocalDate;

/**
 * Solicitud de viaje del usuario.
 * Contiene los datos necesarios para realizar una reserva completa.
 */
public class TripRequest {
    private final String destination;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final int travelers;

    public TripRequest(String destination, LocalDate startDate, LocalDate endDate, int travelers) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination must not be blank");
        }
        if (startDate == null || endDate == null || !endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        if (travelers <= 0) {
            throw new IllegalArgumentException("Travelers must be greater than zero");
        }
        this.destination = destination.trim();
        this.startDate = startDate;
        this.endDate = endDate;
        this.travelers = travelers;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getTravelers() {
        return travelers;
    }
}