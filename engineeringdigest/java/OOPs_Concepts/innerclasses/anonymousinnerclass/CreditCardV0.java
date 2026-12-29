package com.engineeringdigest.java.OOPs_Concepts.innerclasses.anonymousinnerclass;

public class CreditCardV0 implements Payment{

//CreditCard --> CreditCardV0. iska naam change kiya cheeze dekhne ke liye kiya.

    private String creditCardNumber;
    //object banayege iska taki number daal sake apne credit card ka bhi.


    public CreditCardV0(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    //ye wala ovverride method or test ke ander interface wala.
    //ish class ka paid sout ko test class ke ander method override hua hai interface class ka
    //sout copy kr ke chipka do aap test class(interface class ke method ) ke ander.
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
    //CreditCard implements or inherits or access the properties of payment_interface to this CreditCard class.
    //so implement methods of this class error in implements class property accessing line.

}
