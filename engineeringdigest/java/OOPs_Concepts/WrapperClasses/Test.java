package com.engineeringdigest.java.OOPs_Concepts.WrapperClasses;

public class Test {

    //Introduction of Wrapper classes example.
    public static void main(String[] args){

        int a = 1;
       // Integer b = Integer.valueOf(1); //boxing (box me value dalna as arguments and data inside paranthesis. --> java do this automatically --> known as autoboxing. --> directly likh do java(jvm) ne kaha hm khud kr denge.
        //method llikhoge kisi object ke sath toh data as argument dalne ke liye paranthesis aa jayega.
        Integer b = 1; //directly hai --> autoboxing.
        int c = b;  // b.intValue(); --> intValue() na lagaye toh bhi kaam ho jayega b likh do kewal bs. --> autounboxing.
       // b.intValue(); //unboxing --> error : Unnecessary unboxing.

        //a is primitive variable data 1 is stored in stack --> memory.    //a is not used as with method because of it is primitive datatype --> int
      //  a.              // int changed to Integer . primitive datatype --> Wrapper classes.

        //The Integer class is the wrapper class for values of the primitive type int.

        //Integer b = 2; //b is object of Wrapper class Integer data 2 is stored in Heap Memory. //methods used hote hain classes ko modified karne me jaise String ke or classes.
       // b.            // method access by b as object of Wrapper class Integer.
        boolean hasGraphicCard = true;
        Boolean isAdult = true; // Boolean ek --> wrapper class hai primitive datatype ke liye --> boolean.
        Float f = 1.2f;
        Double d = 1.2;
        Character ch = 'c';
        Byte bb = 1;
        Short s = 2;
        Long l = 123l;

    }
}
