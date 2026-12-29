package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization.Locking_Example;

//
//Program 4). :-
//

import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private int balance = 100;

//jab synchronized nahi lagayenge tb dono chal jayega . --> t1 and t2 threads.

    //private final Lock lock = new ReentrantLock(); //ek class hai jo re-entrant kr rahi hai lock interface ko.
//    lock class ka ek implementation hai ye. --> onject bana diya hai ish ka Lock class hai and --> lock object hai.
//chahe toh aap isko final bhi bna sakte hain. --> ish class ka code --> Lock package me hai --> #Locks implementation and methods.

//    dono access na kr le t1 and t2 --> use karenge synchronized keyword ka.
//    jb hmne synchronized use kiya hai toh t1 access karega isko ush time t2 nahi karega ek ek karke thread chalte hain through synchronized keyword.
// jb ye code khatam ho jayega --> t1 tb suru hoga dusra t2.

//   1). synchronized use kiya hmne for implicit locking ke liye
//    2).Explicit lock ka use karenge yahan pr hm lock creat karenge.

    public void  withdraw(int amount) throws InterruptedException { //automatic lock achieved through synchronized lock. --> implicit lock laga hai dikkat ko fix karenge --> explicit by manual.
//        explicit karna hai toh hm synchronized hata dete hain
//        hm lock ka usekarenge as lock ka object banayenge hm aap kahenge ki lock toh object hai
//        Lock lock = new implementation_class_likenge  || lock --> ek object hai ye.

        System.out.println(Thread.currentThread().getName() + "attempting to withdraw " + amount);

        if(balance >= amount){ // amount >= balance (self) || balance >= amount (in tutorial)

            System.out.println(Thread.currentThread().getName() + "proceeding with withdrawal");

            try {
//                maal lo hamara system slow hai 10000ms --> 10s ka time lag raha hai hame --> kuch pnga hogaya ho process hone me and kaam karne me database ka , ..etc.
//                toh t1 toh yahi ruk jaayega and time jyada lag jaye ruk jaye. time bahut lag raha ho and toh fir hamra t2 wait karega der tak. t2 wait kre ja raha hai.
//                yahi toh dikkat hai. 3s ki jagah yahan pr 10s lag gaye.


                Thread.sleep(3000);  //kuch kaam kr rahe hain hm.  //-->sleep kty kiya --> //kuch transaction chal raha hai and database me halchal ho rahi hai
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }

            balance -= amount;
            System.out.println(Thread.currentThread().getName() + "completed withdrawal. Remaining balance: " + balance);

        }else{

            System.out.println(Thread.currentThread().getName() + " insufficient balance ");

        }

    }


}
