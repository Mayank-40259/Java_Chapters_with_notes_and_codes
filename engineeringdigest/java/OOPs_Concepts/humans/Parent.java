package com.engineeringdigest.java.OOPs_Concepts.humans;

public class Parent extends Grandparent{
    //parent inherits some properties from Grandparents.
    private String name;
    private int age;


    public Parent(int age , String name){

        super(age, name);
        System.out.println("Parent constructor called ");
        //super(); it ia always a first statement in constructor.

    }

    public void parentMethod(){

        System.out.println("Parent Method called ");
        super.grandparentMethod();

    }


    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name;

    }

    public int getAge(){

        return age;

    }

    public void setAge(int age){

        this.age = age;

    }

}
