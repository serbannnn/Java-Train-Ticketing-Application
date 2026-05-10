package org.example.repository;

import org.example.model.Ticket;
import org.example.model.TicketPart;
import org.example.util.DataPersistenceService;

import java.util.ArrayList;
import java.util.List;

public class TicketRepository extends GenericRepository<Ticket>{
    public TicketRepository(DataPersistenceService persistenceService){
        super("data/tickets.dat", persistenceService);
    }
    public List<Ticket> findByCustomer(String customerId){
        List<Ticket> result = new ArrayList<>();
        for(Ticket t : findAll()){
            if(t.getCustomerId().equals(customerId)){
                result.add(t);
            }
        }
        return result;
    }
    public List<Ticket> findBySchedule(String scheduleId){
        List<Ticket> result = new ArrayList<>();
        for(Ticket t : findAll()){
            for(TicketPart part : t.getParts()) {
                if (part.getScheduleId().equals(scheduleId)) {
                    result.add(t);
                    break;
                }
            }
        }
        return result;
    }

}
