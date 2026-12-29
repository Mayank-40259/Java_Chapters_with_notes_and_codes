package com.engineeringdigest.java.OOPs_Concepts.Hierarchicalinheritance;

public class Dog extends Animal{
    //derieved class and child class.

    @Override //its annotation is : @Override. //@Override to detect an error in methods(behaviours). // @ means annotation lag jata hai @Override batati hai information kisi method ki.
    public void saysHello(){

        System.out.println(" Woof! - Woof! ");

    }

}
