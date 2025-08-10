
import controller.EntryController;
import controller.EntryController.EntryResult;
import domain.Vehicle;
import repository.SlothRepository;
import repository.TicketRepository;
import services.SlothService;
import services.TicketService;

public class Main {

    public static void main(String[] args) {
        // Initialize repositories
        SlothRepository slothRepository = new SlothRepository();
        TicketRepository ticketRepository = new TicketRepository();
        
        // Add some parking slots
        slothRepository.addSlot(Vehicle.VehicleType.CAR);
        slothRepository.addSlot(Vehicle.VehicleType.CAR);
        slothRepository.addSlot(Vehicle.VehicleType.BIKE);
        slothRepository.addSlot(Vehicle.VehicleType.BIKE);
        slothRepository.addSlot(Vehicle.VehicleType.JEEP);
        
        // Initialize services
        SlothService slothService = new SlothService(slothRepository);
        TicketService ticketService = new TicketService(ticketRepository);
        
        // Initialize controller
        EntryController entryController = new EntryController(slothService, ticketService);
        
        // Test entryVehicle function
        System.out.println("=== Testing Entry Vehicle Function ===");
        
        // Test 1: Car entry
        EntryResult result1 = entryController.entryVehicle("ABC123", Vehicle.VehicleType.CAR);
        System.out.println("Result 1: " + result1);
        
        // Test 2: Bike entry
        EntryResult result2 = entryController.entryVehicle("XYZ789", Vehicle.VehicleType.BIKE);
        System.out.println("Result 2: " + result2);
        
        // Test 3: Another car entry
        EntryResult result3 = entryController.entryVehicle("DEF456", Vehicle.VehicleType.CAR);
        System.out.println("Result 3: " + result3);
        
        // Test 4: Try to enter when no slots available for bus
        EntryResult result4 = entryController.entryVehicle("BUS001", Vehicle.VehicleType.BUS);
        System.out.println("Result 4: " + result4);
    }
}
