package com.engineeringdigest.java.Finalkeyword.vehicles;


public final class Car extends Vehicle {
//final keyword laga de class pr to vo class not extends by another class --> koi car hai jo premium car hai vo chahti hi nahi hai ki koi car banaye.ki koi extend kr le ish car ko jaise evcar ni kiya tha.


    private int speedLimit;//final variable : be it connected to its instance of car class. ya static wale jo class ke sath se hote hai as Student.count().//same thing repeate as static keyword for final keyword ke liye.//final
   //final : means constant value ban gayi hai uski final ho gaya hai not changeable fixed value.


    public  Car(){  //Constructor.
        speedLimit = 200;
    }

    public int getSpeedLimit() {
        return speedLimit;
    }

    public void setSpeedLimit(int speedLimit) {
        this.speedLimit = speedLimit;
    }

    @Override
    public void accelerate(){

    }

    @Override
    public void decelerate(){

    }

    public final void airBags(){ //final keyword ko method pr bhi use kr sakte hai.
        System.out.println(" 4 Air bags  opens to -> protection provides to the driver  ");
    }

}
