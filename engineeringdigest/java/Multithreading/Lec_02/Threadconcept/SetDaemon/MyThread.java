package com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept.SetDaemon;

//Daemon method --> Daemon thread.
//Program 5). Daemon method.

import com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept.SetPriority.java.MyThreads;

public class MyThread extends Thread{

    @Override
    public void run(){
        while(true){
            System.out.println("Hello world !");
//            for Daemon thread apply kiya hamne uske liy ye process hogi.
//            cpu ne chala bhi diye kuch statements
//            uske baad main thread aage badha --> main done print hua.
//            iske saath saath hello world print hoe jaa raha hai --> ishi ko multithreading khte hain.
//agar apne daemon thread set kar diya toh background me chega ye koi matlab nahi hai
//baaki ke threads bannd ho gaye hain toh me bhi ho jata hu.
//        |
//        |
//     fir hamne add kiya ek or thread t1 as user thread dono chalayenge ab hm ek saath toh print hote rahega hello world
//            pr dono chalenge sath hi saath.

        }
    }
//then hm band ho jaayenge.


//    ## Daemon-Thread:- jo background me chalte hain.
//    lagatar hello print ho raha hai ye processes back ground me chalte hain
//    jo thread back ground me chlte hain unko hm Daemon Thread kahte hain.
//e.g:- jaise java mein garbage collector.
//    main baat kya hai jvm daemon threads ke liye wait nahi karega.

//    agar koi daemon threads chal raha hai toh jvm intezaar nahi karta.
//    daemon threads hote hain jinka jvm intezaar nahi karta hai.
//main method khatam hogaya sabhi method khatam ho gaye toh JVM terminate ho jata hai matlab bannd ho jata hai.
//    koi daemon thread chal raha ho ya nahi chal raha ho.


    public static void main(String[] args) {
        MyThread myThread = new MyThread();
//        myThread.start(); //user thread

//        daemon thread.
        myThread.setDaemon(true); //ab bana thread daemon wala.

        MyThread t1 = new MyThread(); //t1-->user thread ko inittialize kiya
        t1.start(); //fir start kiya //jvm wait kr raha hai t1 thread ka. --> kab khatam horahe ho t1 tb jvm --> terminate and stop ho jayega ye.
// myThread --> daemon thread.
        myThread.start(); //start se daal diya jvm ne thread ko in runnable state me. <=why ka answer=//daemon method start ho gaya hai ab.
        System.out.println("Main done"); // <=why ka answer=//kara hai ye --> for setDaemon method or 2nd type thread.
//ish thread se ye lagatar print nahi hoga pehle main method chalega
//        print hogi maint method ki statements
//        phir run method chalega and kuch time baad band ho jayega hello world print hona

//        kyu --> why? --> infinite loop bhi toh lagaya hai while se.
// main reason --> hmne usko runnable state me daal diya hai.
//


//        main thread ne apna kaam khatam kr diya hai object bana kr
//        main thread --> MyThread
//        object --> myThread
//        lekin JVM kiska wait kr raha hai --> jvm wait kr raha hai run method ke band hone ka kyu ki vo bussiness logic hai.
//        jb hello world print hona band ho jayega tb me band ho jaunga.
//        1 crore baar print karaya hai utni hi baar print karayenga hm hello world ko tab jvm band ho jayega
// lekin abhi band ho jayega turant manually band karenge hm stop karenge run button se.--> click karke --> stop.
//



//      ## User-thread :- jo actual me kaam kr rahe hain.
//        jo hamara kaam kr raha hai,useful work --> jo hamara bussiness logic hai hello world print karana hai
//        vo kaam jo hmko diya gaya hai jin threads ki help se karate hai unko hm User-thread karte hain.
// --> jo aap kam kara rahe ho vo user threads se hi kara rahe ho.


    }
}


// start run sleep join setPriority (interrupt --> method) --> yield method. --> setDaemon method.

