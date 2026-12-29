package com.engineeringdigest.java.OOPs_Concepts.Interface.animal;

public  class Cat implements Animal {
    //static method ke fayde se implementation class me error nahi aayegi.
    //Animal ke jitne bhi constant hai vo aa jayenge sabhi cat ke ander through implements abstract method or static constant also or overriding property.
    @Override
    public void eat() {
        System.out.println("Cat is eating.");
    }

    @Override
    public void sleep() {
        System.out.println("Cat is sleeping.");
    }

}
