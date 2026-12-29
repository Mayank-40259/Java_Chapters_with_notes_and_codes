package com.engineeringdigest.java.OOPs_Concepts.Interface.animal;

public class Dog implements Animal {
    //Animal ke jitne bhi constant hai vo aa jayenge sabhi dog ke ander through implements abstract method or static constant also or overrideing property.
    //Class 'Dog' must either be declared abstract or implement abstract method 'eat()' in 'Animal'.
 //ya toh abstract kr do ya implements kr do.

    @Override
    public void eat() {
        System.out.println("Dog is eating.");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping.");
    }

}
