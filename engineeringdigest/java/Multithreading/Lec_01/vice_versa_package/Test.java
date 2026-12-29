package com.engineeringdigest.java.Multithreading.Lec_01.vice_versa_package;

public class Test {

//    konse threads hote hain and kaise kaam karte hain working.
//    Program. 3). : -

    public static void main(String[] args){

        World t1 = new World(); //NEW STATE : THREAD KI, //NEW --> JAB hm object banayenge .

        t1.start();  // Start method of THREAD. // RUNNABLE (jab start method call hota hai.). --> (RUNNING). jaise hi cpu ko time milega vese hi turant chal jayega ye ji.
//Runnable --> ya toh thread chal raha hai AND ready to run hai.


        System.out.println(Thread.currentThread().getName());

//        for(; ; ){
//            System.out.println("Hello");
//        }

    }

}
