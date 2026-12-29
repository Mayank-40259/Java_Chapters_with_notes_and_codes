package com.engineeringdigest.java.Finalkeyword.vehicles;

public class EVCar{ //EVCar not extending class Car.
    //Cannot inherit from final class 'com.engineeringdigest.corejava.Finalkeyword.vehicles.Car.'
    //overriden method of class car ka vo final hai ish override car ke liye.
// //safety first hai toh no compromise in case of safety use 4 air bags car.
//    @Override
//    public void airBags() { //final naa likhe toh kya hoga --> airBags methods ko overide nahi kr payegi ye class. kyuki car class airbag method using final keyword.//company chatur hai usne yaha pe final likh diya.
//        System.out.println("2 Air Bags !"); //taki sales bad jaye ev cars ki.
//
//    }
    public static void main() {
        System.out.println(" Hello World ");
    }

}
