package com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept.yield;

//yield method
//Program 4). yield method.

public class MyThread extends Thread{

    public MyThread(String name){
        super(name);
    }
    @Override
    public void run(){
       for(int i = 0; i < 5; i++){
           System.out.println(Thread.currentThread().getName() + " is running");
           Thread.yield();
           //ye method yahi bolta hai, --> dusre thread ko bhi toh chance do bhai .
       }
    }

    public static void main(String[] args) throws InterruptedException{
        MyThread t1 = new MyThread("t1");
        MyThread t2 = new MyThread("t2");
        t1.start();
        t2.start();
       // t1.interrupt();
    }

}


//  start run sleep join setPriority (interrupt --> method) --> yield method. --> setDaemon method.



//bina yield method use kare. comment kiya Thread.yield();
/*
t1 is running
t1 is running
t1 is running
t1 is running
t1 is running
t2 is running
t2 is running
t2 is running
t2 is running
t2 is running
* */

//yield method ka use karein. comment hatayenge Thread.yield();
//yield use karna hai dusre thread ko moka dena hai.
/*
t2 is running
t1 is running
t1 is running
t1 is running
t1 is running
t1 is running
t2 is running
t2 is running
t2 is running
t2 is running
* */


