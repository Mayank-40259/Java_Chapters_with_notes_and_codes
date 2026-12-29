package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization;


// Full lecture about Synchronization.

// ##Program 1). :- Synchronized keyword,Synchronization.
//hm kisi method ko bhi bana sakte hain synchronized (lock lagana hai ki ek baar me ek hi thread chale ya execute kare ) toh ye possible hai through synchronized keywword ke through.
//hm block of code me bhi kar sakte hain iska use as synchronized block.
//


//Roughfly :- jb ek object share kiya jata hai (test.java file me constructors ke ander pass karke) in between multiple threads tb
// toh ho sakta hai ki incorrect result aa jaaye. kyu aa rahe hain incorrect results kyuki data share ho raha hai --> common data as resource. in b/w multiple threads.
//konsa part hai hamare program ka jahan shared resource access kiye ja rahe ho ya modified kiye ja rahe ho --> synchronize likha hua method hai . increment vala
// ushi part of program ko bolte hain --> critical section.
//


//raise condition se bachana hai toh --> synchronized keyword use karo --> critical section ban jayega vo part of program ka
//raise condition hata kr hmne kya achieve kiya --> ki ek thread hi access kr sakta ek baar me kisko critical section ko ush condition ko kya bolte hain hm --> mutual exclusion.


// #Mutual exclusion :-
//taaki multiple threads access na kr le simultaneously --> kisko critical section ko ye ensure karta hai hamara mutual exclusion.
//mutual(relation ki baat of multiple threads ke) explosion(rokna prevent karna) --> relation  ki baat ho rahi hai threads ke. jo ki access karna chahte hain critical section ko.
//example in screen shoots --> teen bachho ka as notebook ke saath vala. --> Locks. --> ushi ko balte hain Locking --> (synchronized karna) on resources.


//
// #Locks --> #Locking :-
//There are Two Types of Locks : -  1).Intrinsic and 2).Explicit
// #1).Intrinsic :- There are built into every object in Java. You don't see them,but they're there.
//                   When you use a synchronized keyword, you're using these automatic locks.
// --> hr ek object ke ander ye built-in hota hai hame dikhta nahi hai pr hota jarur hai.
// jb ham sychronized keyword ka istemaal karte hain basically hm unhi locks ka istemaal karte hain
// java ke hr ek object me lock hota hai. --> jb hm synchronized used karte hain tb unhi locks ka istemaal karte hain.
// intrinsic --> automatic hai. --> synchronized use karoge vese hi lock lag jaayega.
//


//
// #2).Explicit :- These are more advanced locks you can control yourself
//                 using the Lock class from java.util.concurrent.locks .
//                 You explicitly say when to lock and unlock, giving you more
//                  control over how and when people can write in the notebook.
//--> also known as manual locking.
// giving you more control people can write. pehle kon kr raha hai badd me kon
// likh raha hai and kitni der tak kon likh raha hai.
// --> isko kitni der tak notebook me likh wana hai wo control hame mil jayega.
//



//kyuki jab hmne synchronized use nahi kiya tha tab ulta sidha result aa raha tha kyuki thread ki relative timing pr depend kr raha tha outcome.
//kyuki threads conncurrently run kr rahe hain toh result jo hai vo unpredictable rahega.
//toh ish condition ko jb hm synchronized use nahi kr rahe the usko hm khte hain raise condition.
//



public class Counter {

    private int count = 0; //101

//    Part ko Program khte hain : -> Critical Section : - terminology hai ye ek.
//    increments usko bhadayenge
    public synchronized void increment(){ //synchronization --> synchronized keyword used karenge in method line me --> public synchronized void increment() .//jab synchronized block use karenge toh synchronized hata denge hm from increment method line se.

//        pura method synchonized nahi karna hai agar koi block of code hai toh hm use karenge --> synchronized block ka.
//        synchronized block ka use tab karenge jb yahan pr multiple cheeze ho rahi ho in increment method me.

//        or hm to ek hi ko chalate hain in synchronized method me. pehle t1 phir t1 khatam ho jaye toh t2 tab tak t2 wait karega t1 ke khatam hone ka.
//yahan pr multiple cheeze ho rahi hain or aapko ek block of code ko hi

//        Synchronized block : -
       // synchronized (this){
            count++; //jo bhi code synchronized karana hai use yahan likh dijiye.
//            code kuch bhi ho sakta hai yahan increment method tha toh count++ statement hai uske ander ka toh hmne vo likh diya.
//            this --> ka kya kaam hai yahan pr. ek instance ki baat kr raha hai --> ek baar me ek thread access kr paayega ye --> multiple threads access kr rahe ho increment method ko toh hm use karenge this ka kyuki hame ek hi thread karna hai --> through synchronization concept.
//            mere paas multiple objects hain counter ke toh independent kahani chalegi.
       // }
       // count++; //jab synchonized block use karenge tb ishe comment kr de. or count++ ko ander likh de synchronized block ke.
    }

//    get usko get karenge.
    public int getCount(){
        return count;
    }

}
