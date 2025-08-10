package repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import domain.Ticket;
public class TicketRepository {
    Map<UUID,Ticket>tickets;
    public  TicketRepository(){
        tickets=new HashMap<>();
    }
    public void save(Ticket ticket){
        UUID key= UUID.randomUUID();
        tickets.put(key, ticket);
        System.out.println("Ticket Saved successs");
    }
    public Optional<Ticket> findById(UUID ticketId){
        return Optional.of(tickets.get(ticketId));
    }
}
