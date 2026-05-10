package org.example.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String customerId;
    private List<TicketPart> parts;
    private LocalDateTime bookingTime;

    public Ticket(String id, String customerId, List<TicketPart> parts){
        this.id = id;
        this.customerId = customerId;
        this.parts = new ArrayList<>(parts);
        this.bookingTime = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<TicketPart> getParts() {
        return parts;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public String getFirstStationId(){
        return parts.getFirst().getDepartureStationId();
    }

    public String getLastStationId(){
        return parts.getLast().getArrivalStationId();
    }

    @Override
    public String toString() {
        return "Ticket{id='" + id + "', customerId='" + customerId +
                "', segments=" + parts.size() + ", booked=" + bookingTime + "}";
    }
}
