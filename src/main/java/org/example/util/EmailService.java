package org.example.util;

import org.example.model.Ticket;
import org.example.model.TicketPart;

import java.util.List;

public class EmailService {
    public void sendConfirmation(String customerEmail, String customerName, Ticket ticket, List<String> stationNames, List<String> trainNames){
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("  EMAIL NOTIFICATION (Simulated)");
        System.out.println("==============================================================");
        System.out.println("  To:      " + customerEmail);
        System.out.println("  Subject: Booking Confirmation - Ticket " + ticket.getId());
        System.out.println("--------------------------------------------------------------");
        System.out.println("  Dear " + customerName + ",");
        System.out.println();
        System.out.println("  Your ticket has been booked successfully!");
        System.out.println("  Ticket ID: " + ticket.getId());
        System.out.println("  Booking Time: " + ticket.getBookingTime());
        System.out.println();

        List<TicketPart> segments = ticket.getParts();
        for (int i = 0; i < segments.size(); i++) {
            TicketPart seg = segments.get(i);
            System.out.println("  Segment " + (i + 1) + ":");
            System.out.println("    Train: " + trainNames.get(i));
            System.out.println("    From:  " + stationNames.get(i * 2) + " at " + seg.getDepartureTime());
            System.out.println("    To:    " + stationNames.get(i * 2 + 1) + " at " + seg.getArrivalTime());
            System.out.println();
        }

        System.out.println("  Have a pleasant journey!");
        System.out.println("==============================================================");
        System.out.println();
    }

    public void sendDelayNotification(String customerEmail, String customerName, String trainName, String scheduleId){
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("  EMAIL NOTIFICATION (Simulated)");
        System.out.println("==============================================================");
        System.out.println("  To:      " + customerEmail);
        System.out.println("  Subject: Train Delay Alert - " + trainName);
        System.out.println("--------------------------------------------------------------");
        System.out.println("  Dear " + customerName + ",");
        System.out.println();
        System.out.println("  We regret to inform you that train " + trainName);
        System.out.println("  (Schedule: " + scheduleId + ") is experiencing delays.");
        System.out.println();
        System.out.println("  We apologize for the inconvenience.");
        System.out.println("  Please check the station boards for updated departure times.");
        System.out.println("==============================================================");
        System.out.println();
    }
}
