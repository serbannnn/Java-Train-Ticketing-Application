package org.example.app;

import org.example.model.*;
import org.example.service.*;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AdminMenu {
    private static final String ADMIN_PASSWORD = "admin123";
    private final ConsoleUI ui;
    private final TrainService trainService;
    private final ScheduleService scheduleService;
    private final BookingService bookingService;
    private final NotificationService notificationService;

    public AdminMenu(ConsoleUI ui, TrainService trainService, ScheduleService scheduleService, BookingService bookingService, NotificationService notificationService) {
        this.ui = ui;
        this.trainService = trainService;
        this.scheduleService = scheduleService;
        this.bookingService = bookingService;
        this.notificationService = notificationService;
    }

    public void run() {
        if (!login()) {
            return;
        }
        boolean running = true;
        while (running) {
            ui.printHeader("Admin Menu");
            ui.printOption(1, "Manage trains");
            ui.printOption(2, "Manage schedules and stations");
            ui.printOption(3, "View bookings by train");
            ui.printOption(4, "Report delay");
            ui.printOption(0, "Back");
            int choice = ui.readChoice("Your choice: ");
            switch (choice) {
                case 1:
                    manageTrains();
                    break;
                case 2:
                    manageSchedules();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    reportDelay();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.printError("Invalid option.");
            }
        }
    }

    private boolean login() {
        String password = ui.readPassword("Admin password: ");
        if (ADMIN_PASSWORD.equals(password)) {
            ui.printSuccess("Login successful.");
            return true;
        }
        ui.printError("Wrong password.");
        return false;
    }

    private void manageTrains() {
        boolean running = true;
        while (running) {
            ui.printHeader("Train Management");
            ui.printOption(1, "List trains");
            ui.printOption(2, "Add train");
            ui.printOption(3, "Update train");
            ui.printOption(4, "Delete train");
            ui.printOption(0, "Back");
            int choice = ui.readChoice("Your choice: ");
            switch (choice) {
                case 1:
                    listTrains();
                    break;
                case 2:
                    addTrain();
                    break;
                case 3:
                    updateTrain();
                    break;
                case 4:
                    deleteTrain();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.printError("Invalid option.");
            }
        }
    }

    private void listTrains() {
        List<Train> trains = trainService.findAll();
        if (trains.isEmpty()) {
            ui.printInfo("No trains found.");
            return;
        }
        for (Train train : trains) {
            System.out.println(train.getId() + " - " + train.getName() + " - capacity: " + train.getCapacity());
        }
    }

    private void addTrain() {
        String name = ui.readLine("Train name: ");
        int capacity = ui.readChoice("Capacity: ");
        Train train = trainService.addTrain(name, capacity);
        ui.printSuccess("Train added: " + train.getId());
    }

    private void updateTrain() {
        listTrains();
        String id = ui.readLine("Train ID: ");
        Train train = trainService.findById(id);
        if (train == null) {
            ui.printError("Train not found.");
            return;
        }

        String name = ui.readLine("New name: ");
        int capacity = ui.readChoice("New capacity: ");
        if (trainService.updateTrain(id, name, capacity)) {
            ui.printSuccess("Train updated.");
        } else {
            ui.printError("Train could not be updated.");
        }
    }

    private void deleteTrain() {
        listTrains();
        String id = ui.readLine("Train ID: ");
        if (trainService.deleteTrain(id)) {
            ui.printSuccess("Train deleted.");
        } else {
            ui.printError("Train not found.");
        }
    }

    private void manageSchedules() {
        boolean running = true;
        while (running) {
            ui.printHeader("Schedule and Station Management");
            ui.printOption(1, "List schedules");
            ui.printOption(2, "Add schedule");
            ui.printOption(3, "Update schedule");
            ui.printOption(4, "Delete schedule");
            ui.printOption(5, "List stations");
            ui.printOption(6, "Add station");
            ui.printOption(0, "Back");
            int choice = ui.readChoice("Your choice: ");
            switch (choice) {
                case 1:
                    listSchedules();
                    break;
                case 2:
                    addSchedule();
                    break;
                case 3:
                    updateSchedule();
                    break;
                case 4:
                    deleteSchedule();
                    break;
                case 5:
                    listStations();
                    break;
                case 6:
                    addStation();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.printError("Invalid option.");
            }
        }
    }

    private void listStations() {
        List<Station> stations = scheduleService.findAllStations();
        if (stations.isEmpty()) {
            ui.printInfo("No stations found.");
            return;
        }
        for (Station station : stations) {
            System.out.println(station.getId() + " - " + station.getName());
        }
    }

    private void addStation() {
        String name = ui.readLine("Station name: ");
        Station station = scheduleService.addStation(name);
        ui.printSuccess("Station added: " + station.getId());
    }

    private void listSchedules() {
        List<Schedule> schedules = scheduleService.findAll();
        if (schedules.isEmpty()) {
            ui.printInfo("No schedules found.");
            return;
        }

        for (Schedule schedule : schedules) {
            Train train = trainService.findById(schedule.getTrainId());
            String trainName = train != null ? train.getName() : schedule.getTrainId();
            System.out.println();
            System.out.println("Schedule: " + schedule.getId());
            System.out.println("Train: " + trainName);

            for (ScheduleStop stop : schedule.getStops()) {
                String stationName = scheduleService.getStationName(stop.getStationId());
                String arrival = stop.getArrivalTime() != null ? stop.getArrivalTime().toString() : "-";
                String departure = stop.getDepartureTime() != null ? stop.getDepartureTime().toString() : "-";
                System.out.println(stationName + " | arrival: " + arrival + " | departure: " + departure);
            }
        }
    }

    private void addSchedule() {
        listTrains();
        String trainId = ui.readLine("Train ID: ");
        if (trainService.findById(trainId) == null) {
            ui.printError("Train not found.");
            return;
        }

        List<ScheduleStop> stops = readStops();
        if (stops.size() < 2) {
            ui.printError("A schedule needs at least 2 stops.");
            return;
        }
        Schedule schedule = scheduleService.addSchedule(trainId, stops);
        ui.printSuccess("Schedule added: " + schedule.getId());
    }

    private void updateSchedule() {
        listSchedules();
        String id = ui.readLine("Schedule ID: ");
        Schedule schedule = scheduleService.findById(id);
        if (schedule == null) {
            ui.printError("Schedule not found.");
            return;
        }
        listTrains();

        String trainId = ui.readLine("New train ID: ");
        if (trainService.findById(trainId) == null) {
            ui.printError("Train not found.");
            return;
        }
        List<ScheduleStop> stops = readStops();
        if (stops.size() < 2) {
            ui.printError("A schedule needs at least 2 stops.");
            return;
        }
        if (scheduleService.updateSchedule(id, trainId, stops)) {
            ui.printSuccess("Schedule updated.");
        } else {
            ui.printError("Schedule could not be updated.");
        }
    }

    private void deleteSchedule() {
        listSchedules();
        String id = ui.readLine("Schedule ID: ");
        if (scheduleService.deleteSchedule(id)) {
            ui.printSuccess("Schedule deleted.");
        } else {
            ui.printError("Schedule not found.");
        }
    }

    private List<ScheduleStop> readStops() {
        List<ScheduleStop> stops = new java.util.ArrayList<>();
        listStations();
        int count = ui.readChoice("Number of stops: ");
        for (int i = 0; i < count; i++) {
            String stationId = ui.readLine("Station ID: ");
            if (scheduleService.findStationById(stationId) == null) {
                ui.printError("Station not found.");
                i--;
                continue;
            }
            LocalTime arrivalTime = null;
            LocalTime departureTime = null;
            if (i > 0) {
                arrivalTime = readTime("Arrival time (HH:MM): ");
            }
            if (i < count - 1) {
                departureTime = readTime("Departure time (HH:MM): ");
            }
            stops.add(new ScheduleStop(stationId, arrivalTime, departureTime));
        }
        return stops;
    }

    private LocalTime readTime(String message) {
        while (true) {
            String input = ui.readLine(message);
            try {
                return LocalTime.parse(input);
            } catch (DateTimeParseException e) {
                ui.printError("Invalid time. Example: 08:30");
            }
        }
    }

    private void viewBookings() {
        listTrains();
        String trainId = ui.readLine("Train ID: ");
        Train train = trainService.findById(trainId);
        if (train == null) {
            ui.printError("Train not found.");
            return;
        }
        List<Schedule> schedules = scheduleService.findByTrain(trainId);
        if (schedules.isEmpty()) {
            ui.printInfo("No schedules for this train.");
            return;
        }

        for (Schedule schedule : schedules) {
            System.out.println();
            System.out.println("Schedule: " + schedule.getId());
            System.out.println("Train: " + train.getName());
            int[] occupancy = bookingService.getOccupLeg(schedule.getId());
            List<ScheduleStop> stops = schedule.getStops();
            for (int i = 0; i < occupancy.length; i++) {
                String from = scheduleService.getStationName(stops.get(i).getStationId());
                String to = scheduleService.getStationName(stops.get(i + 1).getStationId());
                System.out.println(from + " -> " + to + ": " + occupancy[i] + "/" + train.getCapacity() + " seats booked");
            }
            List<Ticket> tickets =
                    bookingService.getTicketRepository().findBySchedule(schedule.getId());

            for (Ticket ticket : tickets) {
                System.out.println("Ticket " + ticket.getId() + " | Customer: " + ticket.getCustomerId());
            }
        }
    }

    private void reportDelay() {
        listSchedules();
        String scheduleId = ui.readLine("Delayed schedule ID: ");
        Schedule schedule = scheduleService.findById(scheduleId);
        if (schedule == null) {
            ui.printError("Schedule not found.");
            return;
        }
        int notifiedCustomers =
                notificationService.sendDelayNotifications(scheduleId);
        ui.printSuccess("Customers notified: " + notifiedCustomers);
    }
}