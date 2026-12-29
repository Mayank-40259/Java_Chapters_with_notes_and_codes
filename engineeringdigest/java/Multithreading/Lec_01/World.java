package com.engineeringdigest.java.Multithreading.Lec_01;

//Program 2.
//1) method : World extends Thread.
//2). method : World implements Runnable.

public class World implements Runnable{

    @Override
    public void run() {
        for(; ; ){
            System.out.println("World"); //World. or Thread.currentThread().getName().

        }
//        super.run();
    }

}
