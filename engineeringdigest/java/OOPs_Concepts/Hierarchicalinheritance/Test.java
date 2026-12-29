package com.engineeringdigest.java.OOPs_Concepts.Hierarchicalinheritance;

public class Test {

    //3).Hierrachical inheritance :
    public static void main(String[] args){
        Dog dog = new Dog();
        Cat cat = new Cat();

        dog.setName("Cameo");
        System.out.println(dog.getName());
        dog.setAge(14);
        System.out.println(dog.getAge());
        dog.setEat("Protien Buscuits");
        System.out.println(dog.getEat());
        dog.saysHello();


        System.out.println();
        System.out.println();


        cat.setName("Kitty");
        System.out.println(cat.getName());
        cat.setAge(5);
        System.out.println(cat.getAge());
        cat.setEat("Milk");
        System.out.println(cat.getEat());
        cat.saysHello();

    }

}
