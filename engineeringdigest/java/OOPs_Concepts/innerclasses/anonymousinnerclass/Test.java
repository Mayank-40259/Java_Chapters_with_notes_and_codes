package com.engineeringdigest.java.OOPs_Concepts.innerclasses.anonymousinnerclass;

public class Test {

    public static void main(String[] args){


        ShoppingCart shoppingCart = new ShoppingCart(25000);
        //shopping ki hai hm ne moll me 25000 rupee ki.

        System.out.println();
        //payment -->|payment ka method hai ye|--> processPayment(as regular payment).



        //CreditCard creditCard = new CreditCard("7163");
        //shoppingCart.processPayment(creditCard); //error aayi thi naam change karne se.

        shoppingCart.processPayment(new Payment() {


            //Make this anonymous inner class a lambda.
            //Anonymous new Payment() can be replaced with lambda.
            //ye ek payment type ka object paas hai. ek instanced passed hai yaaha pr ek implemented class ka.(kisko implement kr rahi hai payment ko kr rahi hai.)
            //hme seperatedly (Creditcard class ki jarurat nahi padi)iski jarurat nahi padi hm ne on the fly yahi pr implementation likh di payment ki.
            //or yahi pr uska object bhi bana diya or pass bhi kr diya process payment me. //-->payment interface class ka.


            //intelli j samajh daar hai ki aap object nahi mana sakte hai interface class ka to usne pay method ko ovverride karwa diya.
            //define or intenciate bhi yahi kr di gayi hai cheeze.
            //hm ne directly access kr liya payment interface class ki property ko on the fly implementation yahi pr likh di. //--> Anonymous inner class.


            //-->//1).payment gatways ke options hai use hote hai ye programs in mools or shopping supermarket.

            @Override
            public void pay(double amount) {
                System.out.println("Paid " + amount + " using Paypal.");
            }
        }); //likh toh kuch bhi sakte hai hm yaha pr //pr ne payment likhta hu yaha pr me.

        shoppingCart.processPayment(new Payment(){
            //java 8 ke baad se hm lamda expression padenge.
            @Override
            public void pay(double amount){
                System.out.println("Paid " + amount + " using Credit Card.");
            }
        });

        //shoppingCart ne access kiya regular payment ke method ke under credit card se pay kiya hai amount hm ne.
        //mere ko ye payment process karni thi toh maine creditCard ka object banaya uske liye seperate class banani padi CreditCard (vaha pr katha likhi).
        //uske liye mere ko ek seperate class banani padi CreditCard ki
        //me cha hta hu ki implementation class create naa kr ke me on the fly yahi pe create kr du class.
        //toh iske liye aata hai anonymous inner class.
        //ab dekhiye.
        //CreditCard class ka name refactor or change kiya maine CreditCardV0. toh usse error aane lagi test class me.

    }

}
