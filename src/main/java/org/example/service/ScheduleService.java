package org.example.service;

import org.example.model.Schedule;
import org.example.model.ScheduleStop;
import org.example.model.Station;
import org.example.repository.ScheduleRepository;
import org.example.repository.StationRepository;
import org.example.util.IdGenerator;

import java.util.List;

public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final StationRepository stationRepository;
    public ScheduleService(ScheduleRepository scheduleRepository, StationRepository stationRepository){
        this.scheduleRepository = scheduleRepository;
        this.stationRepository = stationRepository;
    }
    public Schedule addSchedule(String trainId, List<ScheduleStop> stops){
        String id = IdGenerator.generateScheduleId();
        Schedule schedule = new Schedule(id, trainId, stops);
        scheduleRepository.add(id, schedule);
        return schedule;
    }
    public Schedule findById(String id){
        return scheduleRepository.findById(id);
    }
    public List<Schedule> findAll(){
        return scheduleRepository.findAll();
    }
    public List<Schedule> findByTrain(String trainId){
        return scheduleRepository.findByTrain(trainId);
    }
    public boolean updateSchedule(String id, String trainId, List<ScheduleStop> stops){
        Schedule schedule = scheduleRepository.findById(id);
        if(schedule == null){
            return false;
        }
        schedule.setTrainId(trainId);
        schedule.setStops(stops);
        scheduleRepository.update(id, schedule);
        return true;
    }

    public boolean deleteSchedule(String id){
        if(!scheduleRepository.exists(id)){
            return false;
        }
        scheduleRepository.delete(id);
        return true;
    }
    public Station addStation(String name){
        String id = IdGenerator.generateStationId();
        Station station = new Station(id, name);
        stationRepository.add(id, station);
        return station;
    }

    public Station findStationById(String id){
        return stationRepository.findById(id);
    }

    public Station findStationByName(String name){
        return stationRepository.findByName(name);
    }
    public List<Station> findAllStations(){
        return stationRepository.findAll();
    }
    public String getStationName(String stationId){
        Station station = stationRepository.findById(stationId);
        if(station != null){
            return station.getName();
        }
        return stationId;
    }
}
