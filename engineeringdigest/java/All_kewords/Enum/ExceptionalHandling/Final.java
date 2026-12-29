package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;

public class Final {

    //finally keyword :-
    //every time / always chalega hi chalega with exception try-catch block.
    // try-catch na bhi ho tab bhi chalega ye.
    // return karwane ke baad bhi apko kuch karana hai toh use kare finally ka
    //kyuki ek baar return likhne se method ke under vahi se return ho jata hai. agar aage kuch or execute karana hai koi message/operation to use finally keyword.
    //ex.1 --> Final.java
    //ex.2 --> Finally.java .
    //ex.3 --> Reader.java
    public static void main(String[] args){
        System.out.println(divide(8,0));

    }

    public static int divide(int a, int b){
        try{
            return a / b; // b = 0 and a != 0; ---> java.lang.ArithmeticException: / by zero
                                                    // -1
        }catch(Exception e){
            System.out.println(e); //in term toString ko overcome kara lega. --> getMessage() ko call karta hai.
            return -1;
        }finally {  //finally ka kaam --> chahe--> try chale.chahe --> catch chale. lekin finally everytime chalega hi chalega.
            System.out.println("Bye"); //exception ke sath bye bhi print hoga.
        }
        //niche kuch kaam karana hai.---> solution hain finally likh do.
      //  System.out.println("Exception"); ---> error aa rahi hai chale ga hi nahi.
    }

}
