package com.engineeringdigest.java.AnimalOOPs;

public class Dog extends Animal {
    //all methods defined in Animal are goes into dog class dog inherits(copy kr liya) properties,behaviour,and methods of Animal class.
    //Dog properties:
    public String name;
    public int age;

    //hm apni property bhi override kr sakte hai
    //override : papa eye --> black || meri eye --> blue. toh me override karunga property ko at the papa eye prperty ki jagah apni aakho ka rang likhunga.
    //animal --> konsa ?? aawaj me || dog --> woof.
    public void saysHello(){ //override ---> methodoverriding .
        System.out.println("Woof");

    }

}
