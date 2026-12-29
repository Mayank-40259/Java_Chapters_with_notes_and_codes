package com.engineeringdigest.java.OOPs_Concepts;

public class Test {

    public static void main(){

       // Animal animal = new Animal(); //nahi create hoga sir object of abstract class.
        //but reference de sakte hai.
        Animal dog = new Dog();//object create kr rahe hai abstract class(Animal se) --> Dog(sub class). //abstract class ka reference bhi le sakte ho.Dog extends-->Animal(abstract class).
        dog.sayHello();


        Animal animal = new Cat();
        animal.sayHello();


    }

}
