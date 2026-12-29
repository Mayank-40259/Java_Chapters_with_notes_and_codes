package com.engineeringdigest.java.OOPs_Concepts.StaticKeyword;

public class School {

    //defination and declaratiion and initialization of school class object.
    private static School school = new School();
    private School(){ //private its constructor.

    }

    public static School getInstance(){
        return school;
    }
}
