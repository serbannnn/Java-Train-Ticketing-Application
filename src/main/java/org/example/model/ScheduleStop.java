package org.example.model;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.List;

public class ScheduleStop implements Serializable {
    private static final long serialVersionUID = 1L;
    private String stationId;
    private LocalTime arrivalTime;
    private LocalTime departureTime;

    public ScheduleStop(String stationId, LocalTime arrivalTime, LocalTime departureTime){
        this.stationId = stationId;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }

    public String getStationId() {
        return stationId;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setStationId(String stationId) {
        this.stationId = stationId;
    }

    @Override
    public String toString(){
        String arrival, departure;
        if(arrivalTime != null){
            arrival = arrivalTime.toString();
        }
        else{
            arrival = "--:--";
        }
        if(departureTime != null){
            departure = departureTime.toString();
        }
        else{
            departure = "--:--";
        }
        return "ScheduleStop{stationId=" + stationId + ", arrival=" + arrival + ", departure=" + departure + "}";
    }
}
