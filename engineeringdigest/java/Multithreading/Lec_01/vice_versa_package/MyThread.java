package com.engineeringdigest.java.Multithreading.Lec_01.vice_versa_package;

public class MyThread extends Thread{

//    Program. 5). :-

//    States of the thread : -


    @Override
    public void run() { //t1 ka execution pause kara diya hai maine.
        System.out.println("RUNNING");
        try {
            Thread.sleep(2000); // ish thread ka matlab main thread nahi t1 wala hai.
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
//        kon execute kr raha hai in cheezo ko  --> main.
        MyThread t1 = new MyThread(); //New
        System.out.println(t1.getState());
        t1.start(); //Runnable
        System.out.println(t1.getState()); //Running.
//enum me kaise gaaye --> startmethod -->ek nahi file khulegi side me click on box usme enum hai karib 2020. line me.
//        Enum me run hota hi nahi hai.
//        System.out.println(Thread.currentThread().getState()); //RUNNABLE KYU aaya jb ki running aana chahiye.
//        main method ko sleep kr dijiye 100ms ke liye taaki CPU run method ko chala sake.
        Thread.sleep(100); //Unhandled exception ( aaya hai click on sleep.): java.lang.InterruptedException
//        yahan pr ruk jaayega main Thread.

        //after run method chalne ke dauran ki state hai ye.
        System.out.println(t1.getState()); //Time_waiting.

//        jab kaam khatam ho jayega jo aap kara rahe ho tabhi continue karega apka main thread --> t1.
        t1.join(); //terminate baad me aayega wait karega thoda pehle uske baad me aayega ye. --> kyuki t1 2000ms wait kar raha hai in run method.
        System.out.println(t1.getState());//Terminated aayega iska.

    }
}
