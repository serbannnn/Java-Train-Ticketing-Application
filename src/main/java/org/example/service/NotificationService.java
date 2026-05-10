package org.example.service;

import org.example.model.*;
import org.example.repository.TicketRepository;
import org.example.util.EmailService;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final EmailService emailService;
    private final TicketRepository ticketRepository;
    private final ScheduleService scheduleService;
    private final TrainService trainService;
    private final CustomerService customerService;

    public NotificationService(EmailService emailService,
                               TicketRepository ticketRepository,
                               ScheduleService scheduleService,
                               TrainService trainService,
                               CustomerService customerService) {

        this.emailService = emailService;
        this.ticketRepository = ticketRepository;
        this.scheduleService = scheduleService;
        this.trainService = trainService;
        this.customerService = customerService;
    }

    public void sendBookingConfirmation(Ticket ticket, Customer customer) {
        List<String> stationNames = new ArrayList<>();
        List<String> trainNames = new ArrayList<>();

        for (TicketPart part : ticket.getParts()) {
            stationNames.add(scheduleService.getStationName(part.getDepartureStationId()));
            stationNames.add(scheduleService.getStationName(part.getArrivalStationId()));

            Schedule schedule = scheduleService.findById(part.getScheduleId());

            if (schedule != null) {
                Train train = trainService.findById(schedule.getTrainId());
                trainNames.add(train != null ? train.getName() : schedule.getTrainId());
            } else {
                trainNames.add("Unknown train");
            }
        }

        emailService.sendConfirmation(
                customer.getEmail(),
                customer.getName(),
                ticket,
                stationNames,
                trainNames
        );
    }

    public int sendDelayNotifications(String scheduleId) {
        Schedule schedule = scheduleService.findById(scheduleId);

        if (schedule == null) {
            return 0;
        }

        Train train = trainService.findById(schedule.getTrainId());
        String trainName = train != null ? train.getName() : schedule.getTrainId();

        List<Ticket> delayedTickets = ticketRepository.findBySchedule(scheduleId);
        List<String> notifiedCustomers = new ArrayList<>();

        int count = 0;

        for (Ticket ticket : delayedTickets) {
            String customerId = ticket.getCustomerId();

            if (notifiedCustomers.contains(customerId)) {
                continue;
            }

            Customer customer = customerService.findById(customerId);

            if (customer != null) {
                emailService.sendDelayNotification(
                        customer.getEmail(),
                        customer.getName(),
                        trainName,
                        scheduleId
                );

                notifiedCustomers.add(customerId);
                count++;
            }
        }

        return count;
    }
}