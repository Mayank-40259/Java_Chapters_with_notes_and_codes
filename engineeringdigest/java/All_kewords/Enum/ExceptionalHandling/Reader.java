package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Reader {
    public static void main(String[] args){
        //all below resources handled by java 7 version me aaya --> Try-With-Resources. --> Resource.java.
        BufferedReader reader = null;
        try{
            reader = new BufferedReader(new FileReader("example.txt"));
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (IOException e){
            System.out.println("IOException caught : " + e.getMessage());

        }finally {
            try{
                if (reader != null){
                    reader.close();

                }

            }catch (IOException e){
                System.out.println("Error closing reader : " + e.getMessage());
            }

        }

    }

}
