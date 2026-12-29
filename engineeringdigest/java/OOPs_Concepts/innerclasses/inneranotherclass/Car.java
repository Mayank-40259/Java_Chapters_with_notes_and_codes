package com.engineeringdigest.java.OOPs_Concepts.innerclasses.inneranotherclass;

public class Car {
    //car ka ek engine hoga jo ki ek seperate hoga as class banaenge dusri hm.


    private String model;
    private boolean isEngineOn;


    public Car(String model){
        this.model = model;
        this.isEngineOn = false;

    }

    public boolean isEngineOn() {
        return isEngineOn;
    }

    public void setEngineOn(boolean engineOn) {
        isEngineOn = engineOn;
    }

//    public void setModel(String model) {
//        this.model = model;
//    }

    public String getModel() {
        return model;
    }

}
