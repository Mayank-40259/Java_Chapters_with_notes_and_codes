package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;


public class Throws {


    //throw keyword.
    //ka use tb karte hai jb forcefully exception aaya hai tb use kr sakte hai
    //throw keyword ka.
    //as in ex: code last throw with new keyword.
    public static void main(String[] args)  {
        method2();
        System.out.println(" Hello ");
    }

    public static void method2() {
        method1();
    }

    public static void method1() {


//        try {
//
//            FileReader fileReader = new FileReader("a.txt");
//            //use of intellij idea error lightbulb option se set kiya hai try-catch ko.
//
//        } catch (FileNotFoundException e) {//try-catch lag gaya hai toh me apna kuch kr deta hu.-->apna message likh deta hu.
//            //yaha pr autometic object create hota hai, --> e.getmessage(). --> khud message print hota hai manually nahi karna padhta.
//            //e.getmessage();
//            System.out.println("File NOT FOUND");
//            // message likh do or throw keyword ko hata do.ya fir or --> throw keyword ko use karo.
//           // throw new RuntimeException(e); //use of throw keyword hua hai.
//            //use karenge throw keyword ka new keyword ke saath with exception name or ye forcefully use karenge throw keyword ka hm
//            //with message passed ke saath. or method calling mein manually set karenge throws keyword ko with exception name ke saath.
//
//            throw new FileNotFoundException(" oops "); //object_name.getmessage("kuch message de sakte hain."). --> yaha sayad manually na dena pade message <-- passed.
//            // throw new FileNotFoundException(" oops "). //yaha pr manually de rahe hai message hm. kyuki force kr rahe hain throw keyword se.


        //bina file reader ka example hai ye.

        //throw new FileNotFoundException();
        //throw new Exception();
        throw new ArithmeticException();//used karte hai hm Exception as superclass.tb bhi error hai or ArithmeticException hai-->unchecked exception tb error nahi aayegi.//<--//filenotfound --> checked exception hai ish liye error aa rahi hai. or hm throw bhi kr rahe hai <-- forcefully. //error ayega ishe likhne ke baad pr <-- (add method through signature). matlab --> throws keyword lagao with exception_name ke saath.
        //unchecked likhne ke baad manually set kiye the method callings me vo sab throws exception name ke saath sab hatane padenge.


       // }

    }

}


