package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization;

import static com.engineeringdigest.java.OOPs_Concepts.StaticKeyword.Student.getCount;

//Program 3). :-

public class Test {
    public static void main(String[] args){
         Counter counter = new Counter();
//         counter as shared resource hia yahan pr.
//        t1 and t2 threads hain do.
         MyThread t1 = new MyThread(counter);
         MyThread t2 = new MyThread(counter);
         t1.start();
         t2.start();

//         pehle hame t1 and t2 khatam karne hain uske baad karenge hm
//        counter get count print eg. hmne kaha ki 1000 1000 chal rahe hain toh count 2000 aana chahiye mana ya suppose kiya esaa hmne.
//

         try{
             t1.join();
             t2.join();
         }catch (Exception e){

         }
        System.out.println(counter.getCount());

//         t1 ki property hai ek counter vo set ho gayi hai as counter.
// do threads hain t1 and t2(counter --> as resource and object) and common object hain or resource hai --> counter same hai dono me.
//
//

    }
}
