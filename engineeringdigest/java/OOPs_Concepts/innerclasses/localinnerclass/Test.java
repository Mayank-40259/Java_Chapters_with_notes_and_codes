package com.engineeringdigest.java.OOPs_Concepts.innerclasses.localinnerclass;

public class Test {

    public static void main(String[] args){
        Hotel hotel = new Hotel("Sunshine Hotel",10,5);
        //
        hotel.reserveRoom("Mayank Kumar",5);
        hotel.reserveRoom("Vipul Tyagi",-1);
        hotel.reserveRoom("",-1);

        //


    }

}
