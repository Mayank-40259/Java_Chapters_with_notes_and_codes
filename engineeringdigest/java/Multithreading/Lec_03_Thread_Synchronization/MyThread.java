package com.engineeringdigest.java.Multithreading.Lec_03_Thread_Synchronization;

//Program 2). :-

public class MyThread extends Thread{

//    mythread ek class baanayi hai hm uska hm thread banayenge
//   -->n ish liye thread se extend karaya hai hmne.
// counter ek field le li hai usko hm set karayenge with the help of
// constructor.


    @Override
    public void run() {
        for(int i = 0; i < 1000; i++){
            counter.increment(); //after synchronized keyword likh kar hmne isko in increment method me hmne isko synchronized bana diya hai.
        }
    }

//
//    count 2000 nahi aa raha hai kyu -- why ??
//    --> counter 0 se start horaha hai 1000 tak chalana hai mujhe toh chalega 1000 baar loop
//    -->kyuki maine do threads banaye hain t1 and t2 --> field and property ya resource same hai dono ka --> counter. passed kiya gaya hai.
//    -->kyuki dono threads simultaneously chal rahe hain. ki maan lete hain ki count ki initial value 101 hai toh dono threads usko read kr lenge and increment kr denge.
//    -->toh ek hi time pr dono threads ka counter.increment() --> chal gaya.
//    --> 101 ka 102 hua or dono threads chal gaye.
//    toh kuch cases aise ho gaye hain jiski vajah se 2000 nahi aa raha hai.
// ho sakta hai 2000 aa bhi jaye pr surerity nahi hai ki aaye hi aaye.
// Note :- kyuki hm ek object ko share kr rahe hain into multiple threads t1 and t2.


//    #Synchronized :-
//    agar mere ko make sure karna hai ki ek baar me isko ek hi method access kare.
// jb ek access kr raha hoga toh dusra wait kr raha hoga ushi ko khte hain --> Synchronized keyword laga dena hai in increment method.
//    ex:-
//    fir har baar getcount 2000 hi aayega jo ki real hai.
//    object ek hi hai abhi counter --> lekin use dono use kr rahe hain isko --> t1 run karega toh t2 wait karega and vice-versa. through count increment hoga from --> increment method.
// increment ko hmne synchronized bana diya hai hmne --> counter.increment se acces karega vo synchronized ko. --> work karega ek ko rokega dusra run hoga and vice versa.
//    pehle pehla thread chalayega isko fir dusra thread.
// ho sakta hai ki aapko pura method synchronized nahi karna
//    pr aapko ek block of code hi synchronized karna hai.
//ushi ko aapko banana hai as synchronized block.
//



    private Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;

    }
}
