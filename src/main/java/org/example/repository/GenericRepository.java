package org.example.repository;

import org.example.util.DataPersistenceService;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenericRepository<T extends  Serializable>{ protected Map<String, T> data = new HashMap<>();
   private final String filePath;
   private final DataPersistenceService persistenceService;
   @SuppressWarnings("unchecked")
   public GenericRepository(String filePath, DataPersistenceService persistenceService){
       this.filePath = filePath;
       this.persistenceService = persistenceService;
       Map<String, T> loadedData = (Map<String, T>)persistenceService.load(filePath);
       if(loadedData != null){
           data = loadedData;
       }
   }
   public void add(String id, T entity){
       data.put(id, entity);
       save();
   }
   public T findById(String id){
        return data.get(id);
   }
   public List<T> findAll(){
       return new ArrayList<>(data.values());
   }
   public void update(String id, T entity){
       data.put(id, entity);
       save();
   }
   public void delete(String id){
       data.remove(id);
       save();
   }
   public boolean exists(String id){
       return data.containsKey(id);
   }
   public int size(){
       return data.size();
   }
   private void save(){
       persistenceService.save(filePath, data);
   }
}
