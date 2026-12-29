package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;

public class Custom {

    //Custom Exceptions class :-
    // it is used for custom messages dene ke liye other than manually exception ka use karke
    //jaise try-with resources,finally and custom exceptions ka.
    //exception kisi custom class ke ander usko kisi funds naam ki class --> exception class ko custom message likh kr jodna with exception of custom class se that is called custom exceptions.
    //ex1.BankAccount in Custom class with InsufficientFundsExceptions .
    // it provide flexiblity aap kuch bhi likh lijiye apka jo man kare jaise koi business logic.
    //
    private double amount,balance;



    public Custom(double amount){
        this.balance = amount;
    }

    public void withdraw(double amount) throws Exception {  //error aa raha tha Unhandled exception manually throws lagakar exception handeled kiya hm ne.
        if(amount > balance){
            throw new InsufficientFundsException(); //Exception("Insufficient balance") ko change kiya --> InsufficientFundsException.class
        }
        balance -= amount;
    }

    public static void main(String[] args){
        Custom bankAccount = new Custom(10);
        try{
            bankAccount.withdraw(11);
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
