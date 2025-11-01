package com.facade.travel.app;

import com.facade.travel.facade.TravelFacade;
import com.facade.travel.model.BookingConfirmation;
import com.facade.travel.model.TripRequest;
import com.facade.travel.subsystems.CarRentalService;
import com.facade.travel.subsystems.FlightService;
import com.facade.travel.subsystems.HotelService;
import com.facade.travel.subsystems.PaymentService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Aplicación de consola para demostrar el Patrón Facade.
 * Los comentarios y los menús para el usuario están en español.
 */
public class Main {
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        // Inicializar subsistemas y Facade
        TravelFacade facade = new TravelFacade(
                new FlightService(),
                new HotelService(),
                new CarRentalService(),
                new PaymentService()
        );

        // Menú principal en español
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("============================");
            System.out.println("  Menú de Reserva de Viajes ");
            System.out.println("============================");
            System.out.println("1) Reservar paquete de viaje");
            System.out.println("2) Cancelar una reserva");
            System.out.println("3) Salir");
            System.out.print("Seleccione una opción: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> handleBooking(scanner, facade);
                case "2" -> handleCancel(scanner, facade);
                case "3" -> {
                    System.out.println("Hasta pronto.");
                    running = false;
                }
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }
            System.out.println();
        }
    }

    // Maneja el flujo de reserva solicitando datos en español
    private static void handleBooking(Scanner scanner, TravelFacade facade) {
        try {
            System.out.print("Destino: ");
            String destination = scanner.nextLine().trim();

            System.out.print("Fecha de inicio (yyyy-MM-dd): ");
            LocalDate start = LocalDate.parse(scanner.nextLine().trim(), DATE_FMT);

            System.out.print("Fecha de fin (yyyy-MM-dd): ");
            LocalDate end = LocalDate.parse(scanner.nextLine().trim(), DATE_FMT);

            System.out.print("Número de viajeros: ");
            int travelers = Integer.parseInt(scanner.nextLine().trim());

            TripRequest request = new TripRequest(destination, start, end, travelers);
            BookingConfirmation confirmation = facade.bookTrip(request);

            System.out.println("\nReserva completada.");
            System.out.println("ID de reserva: " + confirmation.getBookingId());
            System.out.println("Detalles:\n" + confirmation.getDetails());
        } catch (DateTimeParseException ex) {
            System.out.println("Formato de fecha inválido. Use yyyy-MM-dd.");
        } catch (NumberFormatException ex) {
            System.out.println("Número inválido para viajeros.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Datos inválidos: " + ex.getMessage());
        }
    }

    // Maneja la cancelación de una reserva
    private static void handleCancel(Scanner scanner, TravelFacade facade) {
        System.out.print("Ingrese el ID de la reserva a cancelar: ");
        String id = scanner.nextLine().trim();
        if (id.isBlank()) {
            System.out.println("El ID no puede estar vacío.");
            return;
        }
        String result = facade.cancelTrip(id);
        System.out.println("Resultado: " + result);
    }
}