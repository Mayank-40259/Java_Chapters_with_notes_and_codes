package com.engineeringdigest.java.OOPs_Concepts.Interface.Devices;

public interface Abc {

    //3).Main method in interface.
    public static void main(String... args){ //in (String[] args) String[] --> String... same meaning hai dono ka.
        System.out.println("Hello World");

        //kya interface ki class ABC me main method hoga ya nahi hoga to kaise use or kon use karega code execution karane ke liye.
        //ye code run kyu ho gaya because of 1)static method likh sakte hai interface me.
        //JVM ko toh main method chahiye code chalane ke liye. object banane ki koi jarurat nahi hoti hai in interface mein jvm ko.


    }

}
