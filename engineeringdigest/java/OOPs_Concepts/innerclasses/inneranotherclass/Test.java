package com.engineeringdigest.java.OOPs_Concepts.innerclasses.inneranotherclass;

public class Test {

    public static void main(String[] args) {

        Car car = new Car("Toyota ki Fortuner");
        Engine engine = new Engine(car);
        //change to old method of (insided another inner class) or way.
        //new version java25 --> Car.Engine engine = car.new Engine(); --> splited into two line.
        //Car.Engine engine;
        //engine = car.new Engine();

        //car class hai uske under ek nested or insided class hai.
//        Car.Engine engine = car.new Engine();
        engine.start();
        engine.stop();


        Car car1 = new Car("Lamborgini");
         Engine engine1 = new Engine(car1);
         engine1.start();
         engine1.stop();


    }

}
