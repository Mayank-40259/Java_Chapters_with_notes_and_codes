package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Test {


    //Checked or Unchecked Exceptions :-
    //toh ye hai keyword throws
    //2).throw keyword.
    public static void main(String[] args) throws IOException {  //throws IOException --> nahi likhenge toh error aayegi --> exceptions aane wali jo thi code ke ander vo throws nahi kr payega program.

        method2();  //output me saare exceptions --> stacktrace hai hi sir.
        System.out.println(" Hello ");  //hello print nahi hoga toh kahi na kahi toh aapko try-catch lagana hi chahiye na.

    }

    public static void method2() throws FileNotFoundException { //toh dekho yaha se error chali gayi hai. <--//ab method2 ki responsiblity hai ya toh try-catch lagayiye ya fir throws caller ko batayiye.
        //agar hata de throws with exception_name toh error aa jayegi.
        method1();  //responsiblity hai iski.
        //jaise hi call karaya vese hi error aane lagi.
        //ye ek dusre ko bata rahe hai ki handle kr lena --> koi na koi toh handle kr lega kisi ek me se.

    }

    //method 1 --> exception throws karta hai . responsiblity hai --> method2 ki kyuki call vahi kara raha hai.
    public static void method1() throws FileNotFoundException {  //ya toh try-catch or ya fir method throws me daal dijiye.
        FileReader fileReader = new FileReader("a.txt"); //jo ish method ko call karega uski responsiblity hai.
        //file not found hai hi nahi file a.txt --> naam ki toh usne exception throw kr diya hai. by method2 to method1.
        //method2 calls to method1 excecute code of filereader constructor.

    }

}
