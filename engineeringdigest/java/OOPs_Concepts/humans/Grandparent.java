package com.engineeringdigest.java.OOPs_Concepts.humans;


public class Grandparent{
    //example of multilevel inheritence. humans package.
    //family me sahi dikhega inheritance Grandparent-->||Parent-->||Child.


    private String name;
    private int age;
    private boolean hasSuperPowers;


    public boolean hasSuperPowers() {

        return hasSuperPowers;

    }


//    public void hasSuperPowers(boolean hasSuperPowers) {
//        this.hasSuperPowers = hasSuperPowers;
//    }


    public Grandparent(int age , String name){
        this.age = age; //this as child object.
        this.name = name;
        hasSuperPowers  = false;
        System.out.println("Grandparent constructor called ");

    }


    public void grandparentMethod() {

        System.out.println("Grandparent Method called ");

    }


    public String getName() {

        return name;

    }


    public void setName(String name) {

        this.name = name;

    }


    public int getAge() {

        return age;

    }


    public void setAge(int age){

        this.age = age;

    }


}
