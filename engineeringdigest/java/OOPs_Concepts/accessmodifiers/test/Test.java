package com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.test;


import com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.zoo.Dog;

public class Test {

    public static void main(String[] args){
/*
//        1).public :
//        all are accessiable when write public in methods,fields,behaviours.
//        access from in differnt packages and classes.
//
//        Student student = new Student();
//        student.age = 12;
//        student.name = "Ram";
//        student.sayHello();
//        student.sayBye();
*/
      //  Principle.getInstance();
        Dog dog = new Dog("Bob");
        dog.makeSound();
        //dog.changeSound(); it is not accessable because of protected access not directly access in this class because of test class not extending Animal class but access in dog class because of extending Animal class.
        dog.setDogSound("Woof - Woof!");
        dog.makeSound();
        dog.wagTail();

        //public: access anywhere.
        //private: access within class.
        //protected: wahi access kr sakta hai jo extends karta hai class ko dusri class se.
        //default: no keyword used in accessmodifiers public,private,protected.
    }

}
