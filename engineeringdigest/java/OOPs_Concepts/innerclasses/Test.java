package com.engineeringdigest.java.OOPs_Concepts.innerclasses;

public class Test {

    //main function nahi likha toh test class me run ka option nahi aata.
    public static void main(String[] args) {

        Car car = new Car("Tata Safari");
        //Engine class (member hogi car class ki) ki outer class kya hai vo --> Car hai.
         Car.Engine engine = car.new Engine();//ye kya hai. //maine ek naya engine create kiya with the help of instance(object) of outer class(Car).
        engine.start();
        engine.stop();

    }
}
