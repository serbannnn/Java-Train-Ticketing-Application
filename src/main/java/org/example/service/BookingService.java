package org.example.service;

import org.example.model.Schedule;
import org.example.model.Ticket;
import org.example.model.TicketPart;
import org.example.model.Train;
import org.example.repository.ScheduleRepository;
import org.example.repository.TicketRepository;
import org.example.util.IdGenerator;

import java.awt.print.Book;
import java.util.List;

public class BookingService {
    private final TicketRepository ticketRepository;
    private final ScheduleRepository scheduleRepository;
    private final TrainService trainService;

    public BookingService(TicketRepository ticketRepository, ScheduleRepository scheduleRepository, TrainService trainService){
        this.ticketRepository = ticketRepository;
        this.scheduleRepository = scheduleRepository;
        this.trainService = trainService;
    }
    public Ticket bookTicket(String customerId, List<TicketPart> parts){
        for(TicketPart part : parts){
            if(!hasAvailableSeats(part)){
                return null;
            }
        }
        String ticketId = IdGenerator.generateTicketId();
        Ticket ticket = new Ticket(ticketId, customerId, parts);
        ticketRepository.add(ticketId, ticket);
        return ticket;
    }
    private boolean hasAvailableSeats(TicketPart part){
        Schedule schedule = scheduleRepository.findById(part.getScheduleId());
        if(schedule == null){
            return false;
        }
        Train train = trainService.findById(schedule.getTrainId());
        if(train == null){
            return false;
        }
        int capacity = train.getCapacity();
        int departureIndex = schedule.getStopIndex(part.getDepartureStationId());
        int arrivalIndex = schedule.getStopIndex(part.getArrivalStationId());
        if(departureIndex < 0 || arrivalIndex < 0 || departureIndex >= arrivalIndex){
            return false;
        }
        List<Ticket> existingTickets = ticketRepository.findBySchedule(schedule.getId());
        for(int legIndex = departureIndex;legIndex<arrivalIndex;legIndex++){
            int occupied = countOccupied(existingTickets, schedule, legIndex);
            if(occupied >= capacity){
                return false;
            }
        }
        return true;
    }
    private int countOccupied(List<Ticket> tickets, Schedule schedule, int legIndex){
        int count = 0;
        for(Ticket ticket : tickets){
            for(TicketPart part : ticket.getParts()){
                if(!part.getScheduleId().equals(schedule.getId())){
                    continue;
                }
                int departureIndex = schedule.getStopIndex(part.getDepartureStationId());
                int arrivalIndex = schedule.getStopIndex(part.getArrivalStationId());
                if(departureIndex <= legIndex && legIndex < arrivalIndex){
                    count++;
                }
            }
        }
        return count;
    }
    public int[] getOccupLeg(String scheduleId){
        Schedule schedule = scheduleRepository.findById(scheduleId);
        if(schedule == null || schedule.getStops().size() < 2){
            return new int[0];
        }
        int legCount = schedule.getStops().size() - 1;
        int[] occup = new int[legCount];
        List<Ticket> tickets = ticketRepository.findBySchedule(scheduleId);
        for(int i=0; i < legCount; i++){
            occup[i] = countOccupied(tickets, schedule, i);
        }
        return occup;
    }
    public TicketRepository getTicketRepository() {
        return ticketRepository;
    }
}
