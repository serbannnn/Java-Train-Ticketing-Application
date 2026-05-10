package org.example.util;

import org.example.model.Station;

import java.io.*;
import java.io.Serializable;

public class DataPersistenceService {
    public void save(String filePath, Object data){
        File file = new File(filePath);
        file.getParentFile().mkdirs();
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))){
            out.writeObject(data);
        } catch(IOException e){
            System.out.println("Error saving file:" + filePath);
        }
    }
    @SuppressWarnings("unchecked")
    public<T> T load(String filePath){
        File file = new File(filePath);
        if(!file.exists()){
            return null;
        }
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))){
            return (T)in.readObject();
        } catch(IOException | ClassNotFoundException e){
            System.out.println("Error loading file:" + filePath);
            return null;
        }
    }
}
