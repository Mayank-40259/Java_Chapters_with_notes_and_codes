package com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept;

//kaise kaam karta hai thread.
//Program 1) : - Thread vs Runnable and Thread Concept.

public class MyThread extends Thread{

//    1).run chalya tha from start.
//    @Override
//    public void run(){
//        System.out.println("Thread is running.....");
//    }


// 2).sleep chalaya tha after run.
//    @Override
//    public void run(){
//        for(int i = 1; i <= 5; i++){
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            System.out.println(i);
//        }
//    }


//    3).join ka chalega after sleep.
    @Override
    public void run(){
        try{
            Thread.sleep(5000); //5000ms --> 5s ke baad aayegi aage ki statement.
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        t1.start();
        t1.join();

        System.out.println("Hello"); //ab ye print hoga after sleep ke baad --> 5s khatam hone ke baad.

    }

}

// start --> run --> sleep --> join --> setPriority. ->(in setpriority). --> interrupt method.--> setDaemon Thread.
