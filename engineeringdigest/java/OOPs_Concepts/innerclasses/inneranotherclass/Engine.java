package com.engineeringdigest.java.OOPs_Concepts.innerclasses.inneranotherclass;

public class Engine {

//class alag se banayi hai hm ne tb inner thi Car-->Engine. or ab seperate hai pr instance of car(Car class). se acces karengi private isEngineOn() as you can see
    //car.isEngineOn(true/false);
    private Car car;//car is an instance or object of Car class(outer class of engine class --> inner class)

    public Engine(Car car){
        //attach ek engine class ko Car car instance engine class se.
        //Car -> instance --> car. //Engine -> instance --> access through car instance se attach karenge.
        this.car = car;

    }


    //yaha hm nahi access kr sakte hai isEngineOn property or field ko so we create in Engine class Reference of Car class car to access the isEngineOn property(private hai property in Car class) from outer class.
    public void start(){

        if(car.isEngineOn()){
            car.setEngineOn(true);
            System.out.println(car.getModel() + " engine started.");

        }

        else{
            System.out.println(car.getModel() + " engine is already on.");

        }

    }
    public void stop(){
        if(car.isEngineOn()){
            car.setEngineOn(false);
            System.out.println(car.getModel() + " engine stopped.");

        }
        else{
            System.out.println(car.getModel() + " engine is already off.");
        }
    }

}
