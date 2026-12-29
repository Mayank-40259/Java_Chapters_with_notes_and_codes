package com.engineeringdigest.java.Multithreading.Lec_01;

public class Test {

//    Thread initialization and its working
//     Program 1). :-
//    Lec.01 on intellij-idea.

//    inside computer me browser and Intellij-idea. --> kaam karega as multitasking.
// Process finished with exit code 0 --> process chal rahi hai inside ide --> multithreading

//    When a Java Program starts, one thread begins running immediately,
//     which is called the main thread. This thread is responsible for
//    executing the main method of a program.

//    main thread running ho raha hai.

//    To create a new thread in Java, you can either extend
//    the Thread class or implement the Runnable interface.

//lekin hame toh multiple - threads chalane hain --> ishi ko khte hain Multiplethreading.

    public static void main(String[] args){

//        World class se kya ho sakta hai ye kya cheez hai.

//        thread 2 from dusri class -> World.
        World world = new World();
//        error aayegi yahan pr --> start method ki --> cannot find symbol method start().
//        world.start();
//        pehle kya karte the hm --> jb extends karke karte the hm -->
        Thread t1 = new Thread(world); //ye tarika hai thread start karne ka.--> jb hm karte hain implements karke --> tb Thread initialize karte hain and t1.start(); karenge thread ko hm.
//        Thread ka instance bhi banana padega hame --> t1.
        t1.start();


//      execution iska random order me hoga.

//     for(; ; ){
//        System.out.println(Thread.currentThread().getName()); //Unreachable statement error dega compiler.
//        }

//     infinite loop ka syntax for(; ; ){
//        sout("Hello");
//     }

/*
        for(int i = 0; i < 10000; i++){
            System.out.println("Hello");
        }

 */

/*        randomly chalenge yahan loops and statements alternate specific no order follow ek thred ke baad dusra thred uske pehla wala. .....
        ye toh independent kaam ho gaya fir
        thread 1

 */
        for(; ; ){
            System.out.println("Hello"); //Hello. or Thread.currentThread().getName().
        }
//        System.out.println(Thread.currentThread().getName()); // name aayega jonsa thread running ho raha hoga uska. --> main wala hai.
    }

}


/*

1).A new class World is created that extends Thread.
  2). The run method is overridden to define the code that consitutes the new thread.
  3).start method is called to initiate the new thread.

  After use of implements

 1). A new class World is created that implements Runnable.
 2). The run method is overridden to define the code that consitutes the new thread.
 3). A Thread object is created by passing an instance of MyRunnable.
 4). start method is called on the Thread object to initiate the new thread.


 #Conclusion : -
  --> In Both cases, the run method contains the code that
      will be executed in the new thread.

* */