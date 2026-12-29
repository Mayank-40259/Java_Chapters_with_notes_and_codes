package com.engineeringdigest.java.OOPs_Concepts;

public class Parametrized{

    //parametrized constructor.
    Parametrized(int x , int y){

        int z = x + y;
        System.out.println("your sum is : " +z);

    }

    public static void main(String[] args){
        Parametrized parameters = new Parametrized(10 , 20);

    }

}
