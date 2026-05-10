package org.example.model;

import java.io.Serializable;
import java.time.LocalTime;

public class TicketPart implements Serializable {
    private static final long serialVersionUID = 1L;
    private String scheduleId;
    private String departureStationId;
    private String arrivalStationId;
    private LocalTime departureTime;
    private LocalTime arrivalTime;

    public TicketPart(String scheduleId, String departureStationId, String arrivalStationId, LocalTime departureTime, LocalTime arrivalTime){
        this.scheduleId = scheduleId;
        this.departureStationId = departureStationId;
        this.arrivalStationId = arrivalStationId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public String getDepartureStationId() {
        return departureStationId;
    }

    public String getArrivalStationId() {
        return arrivalStationId;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }
    @Override
    public String toString() {
        return "TicketSegment{scheduleId='" + scheduleId + "', from='" + departureStationId +
                "', to='" + arrivalStationId + "', dep=" + departureTime + ", arr=" + arrivalTime + "}";
    }
}
