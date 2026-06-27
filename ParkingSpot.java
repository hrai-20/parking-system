
class ParkingSpot {

    private int spotId;
    private SpotType spotType;
    private Vehicle vehicle;

    public ParkingSpot(int spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void removeVehicle() {
        this.vehicle = null;
    }

    public int getSpotId() {
        return this.spotId;
    }

    public SpotType getSpotType() {
        return this.spotType;
    }

    public Vehicle getVehicle() {
        return this.vehicle;
    }
}
