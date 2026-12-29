package com.engineeringdigest.java.OOPs_Concepts.StaticKeyword;


//frequently used methods are dropped in utils class.use case of static is big.
//or singleton design pattern.


public interface Utils {
//declare pi variable
    //jb class ki jagah interface likh denge toh error aayega new version of java ka feature hai public toh likho ya mt pr final or static hata do vaha se.
    //yahi fayda hai static method dalne ka in interface mein.


     double PI = 3.14159; // public static final double PI = 3.14159;//not double write acche banne ki kosis mt karo ek baar kr toh diya static block me initialize.//not changeable but final,fixed and constant.


//    static{
//        //initialization ke liye hota hai static block.
//        PI = 3.14159;
//    }

    public static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }


    public static int min(int a, int b) {
        if (a < b) {
            return a;
        }
        return b;
    }


    public static String trimAndUppercase(String str) {
        String result = " ";
        if (str != null) {
            str.trim().toUpperCase();
        }
        // return str;
            return result;
        }

}