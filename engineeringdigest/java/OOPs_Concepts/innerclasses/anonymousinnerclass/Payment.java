package com.engineeringdigest.java.OOPs_Concepts.innerclasses.anonymousinnerclass;

public interface Payment {

    //koi dusri class isko implement karegi.
    //interface wali class me se property access another class_name implements Interface_class_name. //-->Interface to use implements //ex. use in multiple inheritance.
    //interface class multiple class ki property access kr pati hai.
    //or simple class me se property access karenge another class_name extends class_name. //--> access property or field class to use extends words. //extends yani inherits or property access karna.
    //abstract class ek hi class ki propert extend karti hai.


    void pay(double amount);
 //ye jo payment hai iske liye ek class chahiye. or ush class ka object to access the class_interface ka object. property pay method.


}
