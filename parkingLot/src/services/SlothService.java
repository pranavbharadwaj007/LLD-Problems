package services;

import java.util.Optional;

import domain.ParkingSlot;
import domain.Vehicle;
import repository.SlothRepository;
public class SlothService {
    SlothRepository slothRepository;
    public SlothService(SlothRepository slothRepository){
        this.slothRepository=slothRepository;
    }
    public Optional<ParkingSlot> bookSloth(Vehicle.VehicleType vehicleType){
        System.out.println("Inside Sloth services");
        Optional<ParkingSlot> slot=slothRepository.bookSloth(vehicleType);
        System.out.println("Slot has booked");
        return slot;
        
    }
    
}
