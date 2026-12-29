package com.engineeringdigest.java.AnimalOOPs;

import java.lang.*;


public class Test {

    public static void main(String[] args){
        Dog dog = new Dog(); //dog ki property age inherits from animal class.
        dog.setAge(2);
        System.out.println(dog.getAge());
        dog.setName("Bruno");
        System.out.println(dog.getName());
        dog.eat();
        dog.saysHello();//dog says woof.

    }

}
