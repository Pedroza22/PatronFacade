package com.facade.travel.subsystems;

import com.facade.travel.model.TripRequest;

import java.util.UUID;

/**
 * Servicio de hoteles (subsystem).
 * Simula la reserva de alojamiento.
 */
public class HotelService {
    public String reserveHotel(TripRequest request) {
        // Lógica simulada de reserva de hotel
        String reservationId = "HT-" + UUID.randomUUID();
        return "Hotel reserved in " + request.getDestination() +
                " (" + request.getStartDate() + " to " + request.getEndDate() + ") " +
                "for " + request.getTravelers() + " guest(s) " +
                "(id=" + reservationId + ")";
    }
}