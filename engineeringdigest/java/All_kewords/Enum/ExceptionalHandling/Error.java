package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;

public class Error {

    public static int divide(int a, int b){
        return b / a; //0.5 ---> 0 (expected).
    }

    public static int multiple(int a, int b){
        return a * b; //800
    }

    public static void main(String[] args){
        int a,b;
        a = 40;
        b = 20; //when we missing semi colon in it so error shown in code as read line --> //error name --> Syntax Error.
        //it is checked at the time of compilation of code. in intellijidea real time compile the code.
        //same code on notepad not shown error but shown error while running the code. //shown syntactic error.

        int c = a / b; // c = 40/20 --> 2 = c.

        System.out.println("result is c : " +c);
        System.out.println(divide(40,20));
        System.out.println(multiple(40,20));

    }

}
