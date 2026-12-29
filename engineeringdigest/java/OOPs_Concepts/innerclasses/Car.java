package com.engineeringdigest.java.OOPs_Concepts.innerclasses;

public class Car {

    //fields or methods and properties.
    private String model;//property
    private boolean isEngineOn;//property

    public Car(String model){ //methods as constructors.

        this.model = model;
        this.isEngineOn = false;

    }
    //class Engine is as a member.
    //inner class engine wali ke method started or stopped wale engine class ke method ke help se me access kr paa raha hu outer class ki property ko.
    //dono cheeze associated or judi hui hai ek dusre se.
    //access in test class by making inner class object Engine_class_name engine_object_name ----> Car.Engine engine = car.new Engine();
    //engine.start();
    //engine.stop();
    //so we can say inner class behave karegi as member of outer class.
    //

    class Engine{
        void start(){ //method is of engine start.
            if(!isEngineOn){
                isEngineOn = true;
                System.out.println(model + " engine started.");
            }
            else{
                System.out.println(model + " engine is already On");
            }
        }
        void stop(){  //method is of engine stop.
            if(isEngineOn){
                isEngineOn = false;
                System.out.println(model + " engine stopped.");
            }
            else{
                System.out.println(model + " engine is already off.");
            }
        }
    }

}
