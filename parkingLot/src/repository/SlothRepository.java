package repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import domain.ParkingSlot;
import domain.Vehicle;
public class SlothRepository {
    Map<UUID, ParkingSlot> slots;

    public SlothRepository(){
        this.slots=new HashMap<>();
    }
    public Optional<ParkingSlot> bookSloth(Vehicle.VehicleType vehicleType){
      return slots.values().stream()
        .filter(slot -> !slot.isParked() && slot.getSlotType() == vehicleType)
        .findFirst()
        .map(slot -> {
            slot.setParked(true);
            return slot;
        });
    }

    public void addSlot(Vehicle.VehicleType vehicleType){
        ParkingSlot slot=new ParkingSlot( vehicleType, false, 0);
        UUID key=slot.getId();
        slots.put(key, slot);
        System.out.println("Slot added successfully: "+key+" "+slot.toString());
    }
}
