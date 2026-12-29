package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization.Locking_Example.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccounting {

    private int balance = 100;

//    isko change na karein log -->  isko final bana de.
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
        //if(lock.tryLock())
    }

}
