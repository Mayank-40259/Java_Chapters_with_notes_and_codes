package com.engineeringdigest.java.OOPs_Concepts.humans;


public class Child extends Parent{


    //child interits some property from parent.

    public String name;
    public int age;


    public Child(int age, String name){

        //it can be used to invoke super class constructor/method/fields.
       //super keyword used/prefered karta hai immediate parent ko.
        super(age , name);//not requirement of explicitly call //constructor call of parent class.//child class through constructor with super keywords calles to parent class(super class).
        System.out.println("Child constructor called ");

    }

    public void childMethod(){

        super.parentMethod(); //see in parentMethod.
        System.out.println("Child Method called ");

    }

    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name; //this keyword --> is used for current instance(object / as variables).

    }

    public int getAge(){

        return age;

    }

    public void setAge(int age){

        this.age = age;

    }

}
