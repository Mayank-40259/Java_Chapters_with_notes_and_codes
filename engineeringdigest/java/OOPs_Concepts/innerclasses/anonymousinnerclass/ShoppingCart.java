package com.engineeringdigest.java.OOPs_Concepts.innerclasses.anonymousinnerclass;

public class ShoppingCart {


    //fields or property
    private double totalAmount;


    //constructor
    public ShoppingCart(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    //payment ka object accept karta hai kyuki interface ka object nahi banta hai.
    public void processPayment(Payment paymentMethod){
        paymentMethod.pay(totalAmount);
    }


//    //regular method of Shopping Cart class .
//    void displayInfo(){
//
//        System.out.println(" Total Amount is : " +totalAmount );
//
//    }


}
