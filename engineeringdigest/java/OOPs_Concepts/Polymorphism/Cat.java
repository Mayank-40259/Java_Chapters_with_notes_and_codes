package com.engineeringdigest.java.OOPs_Concepts.Polymorphism;

public class Cat extends Animal{

    @Override //override likhne se pata chalta hai ki error hai ya nahi override in mathod karne me.
    public void saysHello(){

        System.out.println(" Meow! ");

    }

    public void saysBye(){

        System.out.println("Meow Meow");

    }

}
