package com.facade.travel.facade;

import com.facade.travel.model.BookingConfirmation;
import com.facade.travel.model.TripRequest;
import com.facade.travel.subsystems.CarRentalService;
import com.facade.travel.subsystems.FlightService;
import com.facade.travel.subsystems.HotelService;
import com.facade.travel.subsystems.PaymentService;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Facade que simplifica la interacción con múltiples subsistemas
 * para reservar un paquete de viaje completo.
 */
public class TravelFacade {
    private final FlightService flightService;
    private final HotelService hotelService;
    private final CarRentalService carRentalService;
    private final PaymentService paymentService;

    public TravelFacade(FlightService flightService,
                        HotelService hotelService,
                        CarRentalService carRentalService,
                        PaymentService paymentService) {
        this.flightService = flightService;
        this.hotelService = hotelService;
        this.carRentalService = carRentalService;
        this.paymentService = paymentService;
    }

    /**
     * Reserva un paquete de viaje completo y devuelve una confirmación.
     */
    public BookingConfirmation bookTrip(TripRequest request) {
        String flightInfo = flightService.reserveFlights(request);
        String hotelInfo = hotelService.reserveHotel(request);
        String carInfo = carRentalService.reserveCar(request);

        BigDecimal totalAmount = estimateTotalAmount(request);
        String paymentInfo = paymentService.processPayment(totalAmount);

        String bookingId = "BK-" + UUID.randomUUID();
        String details = String.join("\n",
                flightInfo,
                hotelInfo,
                carInfo,
                paymentInfo,
                "Total amount: $" + totalAmount);

        return new BookingConfirmation(bookingId, details);
    }

    /**
     * Cancela una reserva. En este ejemplo es una operación simulada.
     */
    public String cancelTrip(String bookingId) {
        // En un sistema real, aquí se llamaría a cada subsistema para cancelar.
        return "Booking " + bookingId + " cancelled";
    }

    // Estimación simple del costo total
    private BigDecimal estimateTotalAmount(TripRequest request) {
        BigDecimal basePerTraveler = BigDecimal.valueOf(550); // precio simulado
        long nights = Math.max(1, request.getEndDate().toEpochDay() - request.getStartDate().toEpochDay());
        BigDecimal hotelPerNight = BigDecimal.valueOf(120);
        BigDecimal carPerDay = BigDecimal.valueOf(45);

        BigDecimal flights = basePerTraveler.multiply(BigDecimal.valueOf(request.getTravelers()));
        BigDecimal hotel = hotelPerNight.multiply(BigDecimal.valueOf(nights));
        BigDecimal car = carPerDay.multiply(BigDecimal.valueOf(nights));

        return flights.add(hotel).add(car);
    }
}