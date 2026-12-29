package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;


public class InsufficientFundsException extends Exception{

    public InsufficientFundsException(){ //double amount as parameter used in paranthesis.
        super("What do you want ? You don't have money");
    }

//    @Override
//    public String toString() {
//        return "You don't have enough money";
//    }

//    public double getAmount(){
//        return amount;
//    }
}
