
import java.time.LocalDateTime;
import java.util.UUID;

class Ticket {

    private String ticketId;
    private Vehicle vehicle;
    private int spotId;
    private LocalDateTime entryTime;

    public Ticket(Vehicle vehicle, int spotId) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spotId = spotId;
        this.entryTime = LocalDateTime.now();
    }

    public String getTicketId() {
        return this.ticketId;
    }

    public Vehicle getVehicle() {
        return this.vehicle;
    }

    public int getSpotId() {
        return this.spotId;
    }

    public LocalDateTime getEntryTime() {
        return this.entryTime;
    }
}
