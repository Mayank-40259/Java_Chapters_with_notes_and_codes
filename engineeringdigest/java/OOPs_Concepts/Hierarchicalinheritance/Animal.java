package com.engineeringdigest.java.OOPs_Concepts.Hierarchicalinheritance;

public class Animal {

    //Hierrarchical inheritance.
    //dog --> animal <-- cat.
    //Animal --> Parent class(super class/base class).
    //Animal properties :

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

}
