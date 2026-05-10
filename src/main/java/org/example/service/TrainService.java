package org.example.service;

import org.example.model.Train;
import org.example.repository.TrainRepository;
import org.example.util.IdGenerator;

import java.util.List;

public class TrainService {
    private final TrainRepository trainRepository;
    public TrainService(TrainRepository trainRepository){
        this.trainRepository = trainRepository;
    }
    public Train addTrain(String name, int capacity){
        String id = IdGenerator.generateTrainId();
        Train train = new Train(id, name, capacity);
        trainRepository.add(id, train);
        return train;
    }
    public Train findById(String id){
        return trainRepository.findById(id);
    }
    public List<Train> findAll(){
        return trainRepository.findAll();
    }
    public boolean updateTrain(String id, String newName, int newCapacity){
        Train train = trainRepository.findById(id);
        if(train == null){
            return false;
        }
        train.setName(newName);
        train.setCapacity(newCapacity);
        trainRepository.update(id, train);
        return true;
    }
    public boolean deleteTrain(String id){
        if(!trainRepository.exists(id)){
            return false;
        }
        trainRepository.delete(id);
        return true;
    }
    public int getCapacity(String trainId){
        Train train = trainRepository.findById(trainId);
        if(train != null){
            return train.getCapacity();
        }
        return 0;
    }
}
