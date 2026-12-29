package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization.Locking_Example;

public class Main {

    public static void main(String[] args){
        BankAccount sbi = new BankAccount();
        Runnable task = new Runnable() { //interface ka object nahi banega --> anonyms class ban gayi hai.
            @Override
            public void run() {
                try {
                    sbi.withdraw(50);
                } catch (InterruptedException e) {
                   throw new RuntimeException(e);
                }
            } // runnable interface ka object bana liya hai hmne. --> hmne ek seperate class na banake on the fly --> hmne banayi anonymous class.
        }; //thread class ka istemaal na kar ke hm Runnable use kar rahe hain.
        Thread t1 = new Thread(task,"Thread 1"); //thread constructor me runnable ka chala gaya object and or uska naam chala gaya --> task || Thread 1.
        Thread t2 = new Thread(task,"Thread 2");
        t1.start();
        t2.start(); // thread 2 ko tim ehi nahi mil pa raha hai agar dikkat sleep ke baad aa jaye tab.//jb tak withdraw method ek cycle pura na kr le tab tak t1 hi chalega. --> khatam ho jayega phit t2 start hoga,
//        basically do thread hain same kaam kr rahe hain --> 50rs nikalne hain.--> same bank account se. --> Apka bank account hai SBI ka. --> sbi.
//        aap kya kr rahe ho simultaneously do baar smae account se paise nikaal rahe ho.
    }
}
