package org.example.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Schedule implements Serializable {
    private static final long serivalVersionUID = 1L;
    private final String id;
    private String trainId;
    private List<ScheduleStop> stops;

    public Schedule(String id, String trainId, List<ScheduleStop> stops){
        this.id = id;
        this.trainId = trainId;
        this.stops = new ArrayList<>(stops);
    }

    public String getId() {
        return id;
    }

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public List<ScheduleStop> getStops() {
        return stops;
    }

    public void setStops(List<ScheduleStop> stops) {
        this.stops = stops;
    }

    public int getStopIndex(String stationId){
        for(int i=0;i<stops.size();i++){
            if(stops.get(i).getStationId().equals(stationId)){
                return i;
            }
        }
        return -1;
    }
    public boolean containsStation(String stationId){
        return getStopIndex(stationId) >= 0;
    }

    @Override
    public String toString(){
        return "Schedule{id='" + id + "', trainId='" + trainId + "', stops=" + stops.size() + " stops}";
    }
}
