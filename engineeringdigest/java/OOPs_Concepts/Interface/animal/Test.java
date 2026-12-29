package com.engineeringdigest.java.OOPs_Concepts.Interface.animal;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.eat();
        dog.sleep();
        //static hai age in animal interface class --> toh dog ke ander bhi aa gaya hoga.
        System.out.println(Dog.MAX_AGE);//Max age is static or constant or fixed data variable. //accessed by via instance reference.

        System.out.println(Animal.MAX_AGE); //via accessed by interface(Animal).

        Animal.info(); //go to static keyword class utils. to check the use of static keyword.
       // Dog.info();//Static method may only be called on its containing interface.
       // Animal.run(); //run method show hi nahi hua because of static method nahi hai default hai (run ek concrete method hai).
        //but we call run mehod through implementation classes dog and cat.

        //dog.run(); //in interface or animal class me run method ke ander dog.run chalega toh this.run ka matlab dog.run hoga.
       // cat.run();
        cat.eat();
        cat.sleep();
        dog.run(1,2);
        cat.run(4,5);
        //System.out.println();
    }

}
