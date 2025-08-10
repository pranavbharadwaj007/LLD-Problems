package domain;

import java.util.List;
import java.util.UUID;

public class Floor{
    
    public Floor(UUID id, int floorNumber, List<ParkingSlot> slots) {
        this.id = id;
        this.floorNumber = floorNumber;
        this.slots = slots;
    }
    @Override
    public String toString() {
        return "Floor [id=" + id + ", floorNumber=" + floorNumber + ", slots=" + slots + "]";
    }
    private UUID id;
    private int floorNumber;
    private List<ParkingSlot> slots;
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public int getFloorNumber() {
        return floorNumber;
    }
    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }
    public List<ParkingSlot> getSlots() {
        return slots;
    }
    public void setSlots(List<ParkingSlot> slots) {
        this.slots = slots;
    }
}