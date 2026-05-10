package org.example.repository;

import org.example.model.Station;
import org.example.util.DataPersistenceService;

import javax.xml.crypto.Data;

public class StationRepository extends GenericRepository<Station>{
    public StationRepository(DataPersistenceService persistenceService){
        super("data/stations.dat", persistenceService);
    }
    public Station findByName(String name){
        for(Station s : findAll()){
            if(s.getName().equalsIgnoreCase(name)){
                return s;
            }
        }
        return null;
    }
}
