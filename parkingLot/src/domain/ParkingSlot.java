package domain;

import java.util.UUID;

public class ParkingSlot {
    private UUID id;
    private Vehicle.VehicleType slotType;
    private boolean isParked;
    private int floorNumber;


    public ParkingSlot(Vehicle.VehicleType slotType, boolean isParked, int floorNumber) {
        this.id = UUID.randomUUID();
        this.slotType = slotType;
        this.isParked = isParked;
        this.floorNumber = floorNumber;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public boolean isParked() {
        return isParked;
    }

    public void setParked(boolean parked) {
        isParked = parked;
    }

    public Vehicle.VehicleType getSlotType() {
        return slotType;
    }

    public void setSlotType(Vehicle.VehicleType slotType) {
        this.slotType = slotType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ParkingSlot{" +
                "id=" + id +
                ", slotType=" + slotType +
                ", isParked=" + isParked +
                ", floorNumber=" + floorNumber +
                '}';
    }
}
