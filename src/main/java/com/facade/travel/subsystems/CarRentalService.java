package com.facade.travel.subsystems;

import com.facade.travel.model.TripRequest;

import java.util.UUID;

/**
 * Servicio de alquiler de autos (subsystem).
 * Simula el alquiler de un auto para el viaje.
 */
public class CarRentalService {
    public String reserveCar(TripRequest request) {
        // Lógica simulada de alquiler de autos
        String reservationId = "CR-" + UUID.randomUUID();
        return "Car rental reserved in " + request.getDestination() +
                " (id=" + reservationId + ")";
    }
}