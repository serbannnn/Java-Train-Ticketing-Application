package org.example.app;

import org.example.model.*;
import org.example.service.*;

import java.util.ArrayList;
import java.util.List;

public class CustomerMenu {
    private final ConsoleUI ui;
    private final CustomerService customerService;
    private final ScheduleService scheduleService;
    private final TrainService trainService;
    private final RouteFinderService routeFinderService;
    private final BookingService bookingService;
    private final NotificationService notificationService;
    private Customer currentCustomer;

    public CustomerMenu(ConsoleUI ui,
                        CustomerService customerService,
                        ScheduleService scheduleService,
                        TrainService trainService,
                        RouteFinderService routeFinderService,
                        BookingService bookingService,
                        NotificationService notificationService) {

        this.ui = ui;
        this.customerService = customerService;
        this.scheduleService = scheduleService;
        this.trainService = trainService;
        this.routeFinderService = routeFinderService;
        this.bookingService = bookingService;
        this.notificationService = notificationService;
    }

    public void run() {
        if (!loginOrRegister()) {
            return;
        }

        boolean running = true;

        while (running) {
            ui.printHeader("Customer Menu - " + currentCustomer.getName());
            ui.printOption(1, "Search routes");
            ui.printOption(2, "Book ticket");
            ui.printOption(3, "View my tickets");
            ui.printOption(0, "Back");

            int choice = ui.readChoice("Your choice: ");

            switch (choice) {
                case 1:
                    searchRoutes();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    viewMyTickets();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.printError("Invalid option.");
            }
        }
    }

    private boolean loginOrRegister() {
        ui.printHeader("Customer Login");
        ui.printOption(1, "Login");
        ui.printOption(2, "Register");
        ui.printOption(0, "Back");

        int choice = ui.readChoice("Your choice: ");

        if (choice == 1) {
            String email = ui.readLine("Email: ");
            currentCustomer = customerService.findByEmail(email);

            if (currentCustomer == null) {
                ui.printError("Customer not found.");
                return false;
            }

            ui.printSuccess("Welcome, " + currentCustomer.getName() + "!");
            return true;
        }

        if (choice == 2) {
            String name = ui.readLine("Name: ");
            String email = ui.readLine("Email: ");

            currentCustomer = customerService.registerCustomer(name, email);
            ui.printSuccess("Customer registered. ID: " + currentCustomer.getId());

            return true;
        }

        return false;
    }

    private void searchRoutes() {
        Station fromStation = readStation("Departure station: ");
        if (fromStation == null) {
            return;
        }

        Station toStation = readStation("Arrival station: ");
        if (toStation == null) {
            return;
        }

        List<List<TicketPart>> routes =
                routeFinderService.findRoutes(fromStation.getId(), toStation.getId());

        displayRoutes(routes);
    }

    private void bookTicket() {
        Station fromStation = readStation("Departure station: ");
        if (fromStation == null) {
            return;
        }

        Station toStation = readStation("Arrival station: ");
        if (toStation == null) {
            return;
        }

        List<List<TicketPart>> routes =
                routeFinderService.findRoutes(fromStation.getId(), toStation.getId());

        if (routes.isEmpty()) {
            ui.printError("No route found.");
            return;
        }

        displayRoutes(routes);

        int routeNumber = ui.readChoice("Select route number: ");

        if (routeNumber < 1 || routeNumber > routes.size()) {
            ui.printError("Invalid route.");
            return;
        }

        List<TicketPart> selectedRoute = routes.get(routeNumber - 1);

        Ticket ticket = bookingService.bookTicket(
                currentCustomer.getId(),
                selectedRoute
        );

        if (ticket == null) {
            ui.printError("Booking failed. No available seats.");
            return;
        }

        ui.printSuccess("Ticket booked. ID: " + ticket.getId());
        notificationService.sendBookingConfirmation(ticket, currentCustomer);
    }

    private void viewMyTickets() {
        List<Ticket> myTickets = new ArrayList<>();

        for (Ticket ticket : bookingService.getTicketRepository().findAll()) {
            if (ticket.getCustomerId().equals(currentCustomer.getId())) {
                myTickets.add(ticket);
            }
        }

        if (myTickets.isEmpty()) {
            ui.printInfo("You have no tickets.");
            return;
        }

        for (Ticket ticket : myTickets) {
            System.out.println();
            System.out.println("Ticket: " + ticket.getId());
            System.out.println("Booked at: " + ticket.getBookingTime());

            for (TicketPart part : ticket.getParts()) {
                printTicketPart(part);
            }
        }
    }

    private Station readStation(String message) {
        showStations();

        String stationName = ui.readLine(message);
        Station station = scheduleService.findStationByName(stationName);

        if (station == null) {
            ui.printError("Station not found.");
        }

        return station;
    }

    private void showStations() {
        System.out.println();
        System.out.println("Available stations:");

        for (Station station : scheduleService.findAllStations()) {
            System.out.println("- " + station.getName());
        }

        System.out.println();
    }

    private void displayRoutes(List<List<TicketPart>> routes) {
        if (routes.isEmpty()) {
            ui.printError("No routes found.");
            return;
        }

        System.out.println();
        System.out.println("Found routes:");

        for (int i = 0; i < routes.size(); i++) {
            List<TicketPart> route = routes.get(i);

            System.out.println();
            System.out.println("Route " + (i + 1) + ":");

            for (TicketPart part : route) {
                printTicketPart(part);
            }
        }
    }

    private void printTicketPart(TicketPart part) {
        Schedule schedule = scheduleService.findById(part.getScheduleId());

        String trainName = "Unknown train";

        if (schedule != null) {
            Train train = trainService.findById(schedule.getTrainId());

            if (train != null) {
                trainName = train.getName();
            }
        }

        String fromName = scheduleService.getStationName(part.getDepartureStationId());
        String toName = scheduleService.getStationName(part.getArrivalStationId());
        System.out.println(trainName + ": " + fromName + " (" + part.getDepartureTime() + ")" + " -> " + toName + " (" + part.getArrivalTime() + ")"
        );
    }
}