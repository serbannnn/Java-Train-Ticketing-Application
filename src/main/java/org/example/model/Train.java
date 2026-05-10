package org.example.model;

import java.io.Serializable;

public class Train implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name;
    private int capacity;

    public Train(String id, String name, int capacity){
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString(){
        return "Train=\n{id=" + id + ", name=" + name + ", capacity=" + capacity + "}";
    }
}
