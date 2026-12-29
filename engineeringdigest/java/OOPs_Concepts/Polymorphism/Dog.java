package com.engineeringdigest.java.OOPs_Concepts.Polymorphism;

public class Dog extends Animal {

    @Override //its annotation is : @Override. //@Override to detect an error in methods(behaviours). // @ means annotation lag jata hai @Override batati hai information kisi method ki.
    public void saysHello(){

        System.out.println(" Woof! ");

    }

    public void saysBye(){

        System.out.println("Woof Woof");

    }

}
