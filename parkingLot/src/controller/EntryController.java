package controller;
import java.util.Optional;
import java.util.UUID;

import domain.ParkingSlot;
import domain.Ticket;
import domain.Vehicle;
import services.SlothService;
import services.TicketService;
public class EntryController {
     private SlothService slothService;
     private TicketService ticketService;

     public EntryController(SlothService slothService, TicketService ticketService){
        this.slothService=slothService;
        this.ticketService=ticketService;
     };
     public EntryResult entryVehicle(String numberPlate, Vehicle.VehicleType vehicleType){
        System.out.println("Entry requested for vehicle: "+ numberPlate+ " "+vehicleType);
        EntryResult entryResult;
        Vehicle newVehicle=new Vehicle(vehicleType, numberPlate);
        System.out.println("Vechicle Created: "+newVehicle.toString());
        Optional<ParkingSlot> sloth=slothService.bookSloth(vehicleType);
        System.out.println(sloth.toString());
        if(sloth.isPresent()){
         Ticket ticket=ticketService.generateTicket(sloth.get(),newVehicle);
         entryResult=new EntryResult( ticket.getTicketId(),sloth.get().getId() , numberPlate, "success");
         return entryResult;
         
        }else{
         System.out.println("Sloth is full");
        }

        
      return null;
     };

     public class EntryResult{
        private UUID TicketId;
        private UUID SlotId;
        private String numberPlate;
        private String Message;
        public EntryResult(UUID TicketId, UUID SlotId,String numberPlate, String Message){
            this.Message=Message;
            this.SlotId=SlotId;
            this.numberPlate=numberPlate;
            this.TicketId=TicketId;
        }
        @Override
        public String toString() {
         return "EntryResult [TicketId=" + TicketId + ", SlotId=" + SlotId + ", numberPlate=" + numberPlate
               + ", Message=" + Message + "]";
        }
     };
};
