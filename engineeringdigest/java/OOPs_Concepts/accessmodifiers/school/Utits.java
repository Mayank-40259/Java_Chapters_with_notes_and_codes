package com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.school;

public class Utits{


    //these are fields --> behaviours and data,properties.
    public String name;
    public int age;

    //private constructor: access in same class because of test class having constructor call to student class with student object.
   //before constructor use private <-- public.
    private Utits(){

    }
    //private access in same class not in different class.
    //
    private String address;


    //methods
    public static void sayHello(){

        System.out.println("Hello");

    }

    public static void sayBye(){

        System.out.println("Bye....");

    }

}
