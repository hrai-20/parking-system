import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<ParkingSpot> spots =
                new ArrayList<>();

        spots.add(
                new ParkingSpot(
                        1,
                        SpotType.SMALL));

        spots.add(
                new ParkingSpot(
                        2,
                        SpotType.SMALL));

        spots.add(
                new ParkingSpot(
                        3,
                        SpotType.MEDIUM));

        spots.add(
                new ParkingSpot(
                        4,
                        SpotType.LARGE));

        ParkingLot parkingLot =
                new ParkingLot(spots);

        Vehicle car =
                new Car("UP32AB1234");

        Vehicle bike =
                new Bike("UP32XY9999");

        Ticket carTicket =
                parkingLot.parkVehicle(car);

        Ticket bikeTicket =
                parkingLot.parkVehicle(bike);

        parkingLot.unparkVehicle(
                carTicket.getTicketId());

        parkingLot.unparkVehicle(
                bikeTicket.getTicketId());
    }
}