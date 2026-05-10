package org.example.repository;

import org.example.model.Train;
import org.example.util.DataPersistenceService;

import javax.xml.crypto.Data;

public class TrainRepository extends GenericRepository<Train> {
    public TrainRepository(DataPersistenceService persistenceService){
        super("data/trains.dat", persistenceService);
    }
}
