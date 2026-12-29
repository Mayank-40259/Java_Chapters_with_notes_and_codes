package com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.test;

public class Principle {

    private static Principle instance;
    private Principle(){

    }

    public static Principle getInstance(){
        if(instance == null){
            instance = new Principle();
        }
        return instance;
    }


}
