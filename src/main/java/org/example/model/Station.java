package org.example.model;

import java.io.Serializable;

public class Station implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name;

    public Station(String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString(){
        return "Station{id=" + id + ", name=" + name + "}";
    }
}
