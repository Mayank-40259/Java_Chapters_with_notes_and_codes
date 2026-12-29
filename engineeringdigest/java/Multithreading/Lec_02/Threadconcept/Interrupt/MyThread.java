package com.engineeringdigest.java.Multithreading.Lec_02.Threadconcept.Interrupt;

//Interrupt - method
//Program 3). :- Interrupt --> method.

public class MyThread extends Thread{


    @Override
    public void run() {
        try {

            Thread.sleep(1000); //1s ka  time lega chalne me ye.

            System.out.println("Thread is running......");
        } catch (InterruptedException e) {

            System.out.println("Thread Interrupted: " + e);//exception kya hain sleep interrupted || sleep ho raha tha ye thread-->t1.

        }
    }


    public static void main(String[] args) throws InterruptedException {
            MyThread t1 = new MyThread();
            t1.start(); // ek 1 sec baad print hoga.
            t1.interrupt(); // interrupt ho jayega hamara thread.
//        interrupt : - ya toh ye thread soo raha hai isko utha do ya jis bhi method ko aap
//         call kr rahe ho usko vahi ki vahi rook do.

    }

}





// start run sleep join setPriority (interrupt --> method)


