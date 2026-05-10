package org.example.app;

import org.example.model.*;
import org.example.repository.*;
import org.example.service.*;
import org.example.util.*;

import java.time.LocalTime;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        DataPersistenceService persistenceService = new DataPersistenceService();

        CustomerRepository customerRepo = new CustomerRepository(persistenceService);
        TrainRepository trainRepo = new TrainRepository(persistenceService);
        StationRepository stationRepo = new StationRepository(persistenceService);
        ScheduleRepository scheduleRepo = new ScheduleRepository(persistenceService);
        TicketRepository ticketRepo = new TicketRepository(persistenceService);

        if (stationRepo.size() == 0) {
            seedData(stationRepo, trainRepo, scheduleRepo);
        }

        IdGenerator.initialize(customerRepo.size(), trainRepo.size(), stationRepo.size(), scheduleRepo.size(), ticketRepo.size());
        EmailService emailService = new EmailService();
        CustomerService customerService = new CustomerService(customerRepo);
        TrainService trainService = new TrainService(trainRepo);
        ScheduleService scheduleService = new ScheduleService(scheduleRepo, stationRepo);
        RouteFinderService routeFinderService = new RouteFinderService(scheduleRepo);
        BookingService bookingService = new BookingService(ticketRepo, scheduleRepo, trainService);
        NotificationService notificationService = new NotificationService(emailService, ticketRepo, scheduleService, trainService, customerService);

        ConsoleUI ui = new ConsoleUI();
        CustomerMenu customerMenu = new CustomerMenu(ui, customerService, scheduleService, trainService, routeFinderService, bookingService, notificationService);
        AdminMenu adminMenu = new AdminMenu(ui, trainService, scheduleService, bookingService, notificationService);

        boolean running = true;
        while (running) {
            ui.printHeader("Train Ticketing System");
            ui.printOption(1, "Customer");
            ui.printOption(2, "Administrator");
            ui.printOption(0, "Exit");
            int choice = ui.readChoice("Your choice: ");
            switch (choice) {
                case 1:
                    customerMenu.run();
                    break;
                case 2:
                    adminMenu.run();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.printError("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void seedData(StationRepository stationRepo, TrainRepository trainRepo, ScheduleRepository scheduleRepo) {
        stationRepo.add("S-001", new Station("S-001", "Bucuresti Nord"));
        stationRepo.add("S-002", new Station("S-002", "Ploiesti"));
        stationRepo.add("S-003", new Station("S-003", "Brasov"));
        stationRepo.add("S-004", new Station("S-004", "Sighisoara"));
        stationRepo.add("S-005", new Station("S-005", "Sibiu"));
        stationRepo.add("S-006", new Station("S-006", "Cluj-Napoca"));
        stationRepo.add("S-007", new Station("S-007", "Timisoara"));
        stationRepo.add("S-008", new Station("S-008", "Iasi"));
        stationRepo.add("S-009", new Station("S-009", "Constanta"));
        stationRepo.add("S-010", new Station("S-010", "Craiova"));

        trainRepo.add("TR-001", new Train("TR-001", "IR 1531", 200));
        trainRepo.add("TR-002", new Train("TR-002", "IR 1632", 200));
        trainRepo.add("TR-003", new Train("TR-003", "R 3001", 80));
        trainRepo.add("TR-004", new Train("TR-004", "R 4021", 80));
        trainRepo.add("TR-005", new Train("TR-005", "IR 1741", 150));
        trainRepo.add("TR-006", new Train("TR-006", "R 5032", 100));
        trainRepo.add("TR-007", new Train("TR-007", "IR 1842", 180));
        trainRepo.add("TR-008", new Train("TR-008", "R 9999 Test", 2));

        scheduleRepo.add("SCH-001", new Schedule("SCH-001", "TR-001", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(6, 0)),
                new ScheduleStop("S-002", LocalTime.of(6, 50), LocalTime.of(6, 55)),
                new ScheduleStop("S-003", LocalTime.of(9, 0), LocalTime.of(9, 10)),
                new ScheduleStop("S-004", LocalTime.of(11, 0), LocalTime.of(11, 10)),
                new ScheduleStop("S-006", LocalTime.of(14, 0), null)
        )));

        scheduleRepo.add("SCH-002", new Schedule("SCH-002", "TR-002", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(8, 0)),
                new ScheduleStop("S-002", LocalTime.of(8, 50), LocalTime.of(8, 55)),
                new ScheduleStop("S-003", LocalTime.of(11, 0), null)
        )));

        scheduleRepo.add("SCH-003", new Schedule("SCH-003", "TR-003", Arrays.asList(
                new ScheduleStop("S-003", null, LocalTime.of(12, 0)),
                new ScheduleStop("S-005", LocalTime.of(14, 30), null)
        )));

        scheduleRepo.add("SCH-004", new Schedule("SCH-004", "TR-004", Arrays.asList(
                new ScheduleStop("S-005", null, LocalTime.of(15, 0)),
                new ScheduleStop("S-006", LocalTime.of(17, 30), LocalTime.of(17, 40)),
                new ScheduleStop("S-007", LocalTime.of(20, 0), null)
        )));

        scheduleRepo.add("SCH-005", new Schedule("SCH-005", "TR-005", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(7, 30)),
                new ScheduleStop("S-009", LocalTime.of(10, 0), null)
        )));

        scheduleRepo.add("SCH-006", new Schedule("SCH-006", "TR-006", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(9, 0)),
                new ScheduleStop("S-010", LocalTime.of(13, 0), null)
        )));

        scheduleRepo.add("SCH-007", new Schedule("SCH-007", "TR-007", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(6, 30)),
                new ScheduleStop("S-008", LocalTime.of(13, 0), null)
        )));

        scheduleRepo.add("SCH-008", new Schedule("SCH-008", "TR-008", Arrays.asList(
                new ScheduleStop("S-001", null, LocalTime.of(7, 0)),
                new ScheduleStop("S-002", LocalTime.of(7, 50), LocalTime.of(7, 55)),
                new ScheduleStop("S-003", LocalTime.of(10, 0), null)
        )));
    }
}