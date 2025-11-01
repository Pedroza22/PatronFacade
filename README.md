# Travel Facade (Java)

This project demonstrates the Facade design pattern using a simple travel booking scenario. The console UI text and code comments seen by the end user are in Spanish, while identifiers and implementation are in English as requested.

## Structure
- `com.facade.travel.model` — simple domain models (`TripRequest`, `BookingConfirmation`).
- `com.facade.travel.subsystems` — concrete subsystem services (`FlightService`, `HotelService`, `CarRentalService`, `PaymentService`).
- `com.facade.travel.facade` — the `TravelFacade` that orchestrates all subsystems.
- `com.facade.travel.app` — `Main` console application with a Spanish menu.

## Why Facade
- Provides a single, cohesive API (`TravelFacade`) to perform a complex operation (booking a trip) over multiple subsystems.
- Shields clients from sequencing, error handling, and coordination details.
- Improves readability and reduces coupling.

## Run
Requirements: Java 17+ and Maven.

```bash
mvn -q -v   # optional: verify Maven is installed
mvn clean package
java -jar target/travel-facade-1.0.0.jar
```

Follow the Spanish prompts in the console to book or cancel.

## Notes
- Subsystems are simulated; in a real system they would integrate with external services.
- `TravelFacade` estimates a simple total amount and processes a mock payment.