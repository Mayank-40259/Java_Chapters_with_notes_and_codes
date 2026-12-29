package com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept.SetPriority.java;


//for setpriority : explained konsa thread state pehle chalega.
//Program 2). : - SetPriority of the Thread
//


public class MyThreads extends Thread{


//    constructor name = class name.
    public MyThreads(String name){
       super(name); // super(); --> super(name);ab jo ush thread ka constructor hai usme name pass karenge hm.
    }


    @Override
    public void run(){
//        for(int i = 0; i < 5; i++){
//            System.out.println(Thread.currentThread().getName() + " -Prority: " + Thread.currentThread().getPriority()+ "- count: " + i);
//        }
//        try{
//            Thread.sleep(100);
//        }catch (Exception e){
//
//        }

//        ab kuch tagda kaam karte hain hm.
        for(int i = 0; i < 5; i++){
            String a = " ";
            for(int j = 0; j < 1000000; j++){
                a = a + ""; //gap aa sake.
            }
            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " - count: " +i);
        }
        try{
            Thread.sleep(10);
        }catch (Exception e){

/* ye hints hain pr real nahi hai bilkul strict rule nahi hain ye.
ek level samajh aa gaya hai hame ki high leve - low -med --> priority jaisa kuch hota hai.

Medium Priority Thread - Priority: 5 - count: 0
High Priority Thread - Priority: 10 - count: 0
Low Priority Thread - Priority: 1 - count: 0
High Priority Thread - Priority: 10 - count: 1
Medium Priority Thread - Priority: 5 - count: 1
Low Priority Thread - Priority: 1 - count: 1
Medium Priority Thread - Priority: 5 - count: 2
High Priority Thread - Priority: 10 - count: 2
Low Priority Thread - Priority: 1 - count: 2
Medium Priority Thread - Priority: 5 - count: 3
High Priority Thread - Priority: 10 - count: 3
Low Priority Thread - Priority: 1 - count: 3
High Priority Thread - Priority: 10 - count: 4
Medium Priority Thread - Priority: 5 - count: 4
Low Priority Thread - Priority: 1 - count: 4

* */
        }
    }


    public static void main(String[] args) {

//        constructor call karenge same as function name.
//        l --> low | m --> medium/normal | h --> high

        MyThreads l = new MyThreads("Low Priority Thread");
        MyThreads m = new MyThreads("Medium Priority Thread");
        MyThreads h = new MyThreads("High Priority Thread");

//        Priority set kr di hai hmne.
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);

//        to start the thread.
        l.start();
        m.start();
        h.start();

        System.out.println("start() --> run() --> sleep() --> join() --> setPriority().");
        System.out.println();
        /*Thread_name.MAX_PRIORITY( = 10)
            Thread_name.MIN_PRIORITY( = 1)
            Thread_name.NORM_PRIORITY( = 5)
            # --> full-form of
            ## --> Norm --> normal
            ## --> max --> maximum
            ## --> min --> minimum
## --> kaafi saare threads chal rahe hain maan lo toh cpu kaise decide karega ki kisko pehle chalana hai to uske liye hm priorty set karte hain
## --> ki ish thread ki priority jyada hai toh isse time jya do jisa statement me likha ho.
hm decide karwa sakte hain cpu ko apne hisab se.
        */

    }
}

// start run sleep join setPriority
//SetPriority wale me aaya tha ek hi thread jiski priority 5 thi.
/*

#Output me yahi aaya tha : -

Thread-0 -Prority: 5- count: 0
Thread-0 -Prority: 5- count: 1
Thread-0 -Prority: 5- count: 2
Thread-0 -Prority: 5- count: 3
Thread-0 -Prority: 5- count: 4

mere ko thread 0 achha nahi lag raha naam denge isko toh constructor banayenge hm jisme string pass karenge hm
naam rakh sake hm thread ka koi.

* */