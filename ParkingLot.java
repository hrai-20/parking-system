
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

class ParkingLot {

    private List<ParkingSpot> spots;
    private Map<String, Ticket> activeTickets;

    public ParkingLot(List<ParkingSpot> spots) {
        this.spots = spots;
        this.activeTickets = new HashMap<>();
    }

    public boolean canFit(Vehicle vehicle, ParkingSpot spot) {
        SpotType parkingSpotType = spot.getSpotType();
        VehicleType vehicleType = vehicle.getVehicleType();

        return switch (vehicleType) {
            case BIKE ->
                true;
            case CAR ->
                parkingSpotType == SpotType.MEDIUM
                || parkingSpotType == SpotType.LARGE;
            case TRUCK ->
                parkingSpotType == SpotType.LARGE;
            default ->
                false;
        };

    }

    public ParkingSpot findAvailableSpot(List<ParkingSpot> spots, Vehicle vehicle) {
        for (ParkingSpot spot : spots) {
            if (!spot.isAvailable()) {
                continue;
            }
            if (canFit(vehicle, spot)) {
                return spot;
            }
        }
        return null;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = findAvailableSpot(spots, vehicle);
        if (spot == null) {
            System.out.println("No parking spot available");
        }
        spot.parkVehicle(vehicle);
        Ticket ticket = new Ticket(vehicle, spot.getSpotId());
        activeTickets.put(ticket.getTicketId(), ticket);

        System.out.println(
                "Vehicle parked. Spot Id = "
                + spot.getSpotId());
        return ticket;

    }

    public ParkingSpot getSpot(int spotId) {
        for (ParkingSpot spot : spots) {
            if (spot.getSpotId() == spotId) {
                return spot;
            }
        }
        return null;
    }

    public double getFeeCalculation(Ticket ticket) {
        LocalDateTime exitTime = LocalDateTime.now();
        LocalDateTime entryTime = ticket.getEntryTime();

        long hours = Math.max(1, Duration.between(ticket.getEntryTime(), exitTime).toHours());

        VehicleType vehicleType = ticket.getVehicle().getVehicleType();

        switch (vehicleType) {
            case BIKE:
                return hours * 20;

            case CAR:
                return hours * 50;

            case TRUCK:
                return hours * 100;

            default:
                return 0;
        }

    }

    public double unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            throw new RuntimeException("Invalid Ticket");
        }

        ParkingSpot parkingSpot = getSpot(ticket.getSpotId());
        parkingSpot.removeVehicle();

        double fee = getFeeCalculation(ticket);
        activeTickets.remove(ticketId);

        System.out.println("vehicle removed: fee -" + fee);

        return fee;
    }
}
