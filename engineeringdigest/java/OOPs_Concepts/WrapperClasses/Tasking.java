package com.engineeringdigest.java.OOPs_Concepts.WrapperClasses;


public class Tasking {

    public static void main(String[] args) {
        Integer b = 2;
        Integer c = 2;
        int x = 2;
        int y = 2;
        System.out.println(b == c);
        //or check equals through method. --> b.equals(c) --> b == c
        System.out.println(b.equals(c));
     //   System.out.println(x.equals(y)); //error because equal method not applied with primitive datatype variable int x and y.
        // but applied with Integer class or Wrapper class to object.
    }
//    public static void main(String[] args){
//        Integer b = 1;
//        fun(b);
//        System.out.println(b);
//    }
//
//    private static void fun(Integer a){
//        a = 2;
//    }
}
