package com.engineeringdigest.java.OOPs_Concepts.WrapperClasses;

public class Testing {

    //example of autoboxing and unboxing using methods as string.
    public static void main(String[] args){
        Integer a = 1;
        Integer b = 2;
        System.out.println(a + b);
        System.out.println(Integer.max(1,2));
        System.out.println(Integer.toBinaryString(10));
        System.out.println(Integer.min(1,2));

            String str = "123"; // " 123" --> any gap between string to double codes" str " ---> error or exception show Number format Exception.
        //Applying exceptional handling.
//        try{
//            Integer i = Integer.valueOf(str);
//            System.out.println(i);
//        }catch(java.lang.Exception e){
//            System.out.println(e + " is a Number Format Exception."); //--> catches the exception from this code.
//        }

        Integer i = Integer.valueOf(str); //where Integer --> class and i is an object of class Integer //object--> reference variable.
        System.out.println(i);

    }
}
