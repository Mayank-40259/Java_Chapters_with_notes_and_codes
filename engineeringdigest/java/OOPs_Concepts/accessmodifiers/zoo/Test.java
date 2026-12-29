package com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.zoo;

public class Test {

    public static void main(String[] args){

        Dog dog = new Dog("Bob");
        dog.makeSound();
        dog.changeSound();//but accessable in same package not in different package. not extending test class with Animal class still we use change sound method in same package.// it is not accessable because of protected access not directly access in this class because of test class not extending Animal class but access in dog class because of extending Animal class.
        dog.setDogSound("Woof - Woof!");
        dog.makeSound();
        dog.wagTail();

    }

}
