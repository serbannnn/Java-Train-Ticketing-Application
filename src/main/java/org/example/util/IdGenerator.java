package org.example.util;

public class IdGenerator {
    private static int customerCounter = 0;
    private static int trainCounter = 0;
    private static int stationCounter = 0;
    private static int scheduleCounter = 0;
    private static int ticketCounter = 0;

    public static String generatrCustomerId(){
        customerCounter++;
        return String.format("Customer-%03d", customerCounter);
    }
    public static String generateTrainId(){
        trainCounter++;
        return String.format("Train-%03d", trainCounter);
    }
    public static String generateStationId(){
        stationCounter++;
        return String.format("Station-%03d", stationCounter);
    }
    public static String generateScheduleId(){
        scheduleCounter++;
        return String.format("Schedule-%03d", scheduleCounter);
    }
    public static String generateTicketId(){
        ticketCounter++;
        return String.format("Ticket-%03d", ticketCounter);
    }

    public static void initialize(int customers, int trains, int stations, int schedules, int tickets){
        customerCounter = customers;
        trainCounter = trains;
        stationCounter = stations;
        scheduleCounter = schedules;
        ticketCounter = tickets;
    }
}
