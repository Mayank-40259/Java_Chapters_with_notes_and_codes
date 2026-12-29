package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Resource {


    //Try-with-resources :-
    //use karenge agar hm toh finally ke block ho hata denge
    //
     //
     //example of try-with-resources.

    public static void main(String[] args) {
        //all below resources handled by java 7 version me aaya --> Try-With-Resources. --> Resource.java.
       // BufferedReader reader = null;
        //try block me paranthesis ke under maine reader ka object banaya tha hm ne.
        //jo bhi object aap create karoge with in these parantesis voh automatically close ho jaaega.
        //voh kaise close ho jayega --> jvm dekhega try-with resource use kr rakha hai code me ish bande(user) ne.
        //agar me try ke ander ush class(BufferedReader) ka object likhta hu (reader) hai jo ki implement kr rahi hai autocloseable ko.
        //autoclosable interface ko --> toh voh automatically close ho jaate hain.
        //

        try (BufferedReader reader = new BufferedReader(new FileReader("example.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("IOException caught : " + e.getMessage());

        }

    }

}
