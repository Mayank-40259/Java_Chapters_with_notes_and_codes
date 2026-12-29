package com.engineeringdigest.java.AnimalOOPs;

import java.lang.*;


public class Animal { //Animal --> Parent class(super class/base class).
    //Animal properties :
    //Single Inheritance :
    private String name;
    private int age;

    public String getName() {

        return name;
    }

    public int getAge() {

        return age;
    }

    public void setAge(int age) {

        this.age = age;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void eat(){

        System.out.println("This animal eats food.");
    }

    public void saysHello(){

        System.out.println("Pata nahi konsa janwar hai");

    }

}
