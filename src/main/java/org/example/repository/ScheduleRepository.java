package org.example.repository;

import org.example.model.Schedule;
import org.example.model.ScheduleStop;
import org.example.util.DataPersistenceService;

import javax.xml.crypto.Data;
import java.nio.channels.DatagramChannel;
import java.util.ArrayList;
import java.util.List;

public class ScheduleRepository extends GenericRepository<Schedule> {
    public ScheduleRepository(DataPersistenceService persistenceService){
        super("data/schedule.dat", persistenceService);
    }
    public List<Schedule> findByStation(String stationId){
        List<Schedule> result = new ArrayList<>();
        for(Schedule s : findAll()){
            if(s.containsStation(stationId)){
                result.add(s);
            }
        }
        return result;
    }
    public List<Schedule> findByTrain(String trainId){
        List<Schedule> result = new ArrayList<>();
        for(Schedule s : findAll()){
            if(s.getTrainId().equals(trainId)){
                result.add(s);
            }
        }
        return result;
    }
}
