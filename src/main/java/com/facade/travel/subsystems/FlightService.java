package com.facade.travel.subsystems;

import com.facade.travel.model.TripRequest;

import java.util.UUID;

/**
 * Servicio de vuelos (subsystem).
 * Simula la reserva de vuelos para el viaje.
 */
public class FlightService {
    public String reserveFlights(TripRequest request) {
        // Lógica simulada de reserva de vuelos
        String reservationId = "FL-" + UUID.randomUUID();
        return "Flights reserved to " + request.getDestination() +
                " for " + request.getTravelers() + " traveler(s) " +
                "from " + request.getStartDate() + " to " + request.getEndDate() +
                " (id=" + reservationId + ")";
    }
}