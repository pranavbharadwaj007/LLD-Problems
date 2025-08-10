package services;
import java.util.Optional;
import java.util.UUID;

import domain.ParkingSlot;
import domain.Ticket;
import domain.Vehicle;
import repository.TicketRepository;
public class TicketService {
    TicketRepository ticketRepository;
    public TicketService(TicketRepository ticketRepository){
        this.ticketRepository=ticketRepository;
    }
    public Ticket generateTicket(ParkingSlot parkingSlot, Vehicle vehicle){
        System.out.println("Ticket Generating:");
        Ticket ticket=new Ticket( vehicle.getId(), parkingSlot, true);
        ticketRepository.save(ticket);
        return ticket;
    }
    public Optional<Ticket> getTicket(UUID ticketId){
        System.out.println("Tryig to fetch result for ticket"+ticketId);
        return ticketRepository.findById(ticketId);
    }

    
}
