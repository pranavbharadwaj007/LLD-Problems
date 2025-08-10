package domain;


import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID ticketId;
    private UUID vechileId;
    private ParkingSlot parkingSlot;
    private boolean isActive;
    private LocalDateTime entryTime;
    public Ticket(UUID vechileId, ParkingSlot parkingSlot, boolean isActive) {
        this.ticketId = UUID.randomUUID();
        this.vechileId = vechileId;
        this.parkingSlot = parkingSlot;
        this.isActive = isActive;
        this.entryTime = LocalDateTime.now();
    }
    public UUID getTicketId() {
        return ticketId;
    }
    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }
    public UUID getVechileId() {
        return vechileId;
    }
    public void setVechileId(UUID vechileId) {
        this.vechileId = vechileId;
    }
    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }
    public void setParkingSlot(ParkingSlot parkingSlot) {
        this.parkingSlot = parkingSlot;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    @Override
    public String toString() {
        return "Ticket [ticketId=" + ticketId + ", vechileId=" + vechileId + ", parkingSlot=" + parkingSlot
                + ", isActive=" + isActive + ", entryTime=" + entryTime + "]";
    }
    
}
