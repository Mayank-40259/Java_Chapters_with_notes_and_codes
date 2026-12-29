package com.engineeringdigest.java.OOPs_Concepts.Polymorphism;

public class Animal {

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

    public String getEat(){

        return name;

    }

    public void setEat(String name) {

        this.name = name;

    }

    public void saysHello() {

        System.out.println("Pata nahi konsa janwar hai");

    }

    public void saysBye(){

        System.out.println("...");

    }

}
