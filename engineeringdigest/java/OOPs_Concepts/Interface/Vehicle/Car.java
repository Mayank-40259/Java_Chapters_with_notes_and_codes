package com.engineeringdigest.java.OOPs_Concepts.Interface.Vehicle;

public class Car extends Vehicle {

    private final int speedlimit = 200;

    public Car(){
        //speedLimit = 200;
    }

    public int getSpeedlimit() {
        return speedlimit;
    }

    @Override
    public void accelerate(){

    }

    @Override
    public void decelerate(){

    }

    public final void airBags(){
        System.out.println("4 Air Bags");

    }


}
