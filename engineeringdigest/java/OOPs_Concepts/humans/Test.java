package com.engineeringdigest.java.OOPs_Concepts.humans;

public class Test{


    //example multilevel inheritance --> Grandparent-->Parent-->Child.


    public static void main(String[] args){


        //constructor : constructor ka kaam hai intial setup karna.


        Child child = new Child(10,"Rahul");
        // super(age,name)child calls --> parent(int age,String name)->super(age,name) calls ---> Grandparent(int age,String name)-->this.age=age;this.name=name;//this as childclass object child.
        //Note ://dynamic memory allocation through new keyword in heap memory. //(1).at compile time (javac classname.java) --> code  object child is not created. //(2).at run time (java classname) --> code object child is created.   //constructor called.
       // System.out.println(child.getAge());
        //System.out.println(child.getName());
        //System.out.println(child.childMethod());
        System.out.println(child.hasSuperPowers()); //child constructor --> parent extends --> grandparents.
        child.setName("Ram");
        System.out.println(child.getName());
        child.setAge(8);
        System.out.println(child.getAge());
        child.childMethod();


        Parent parent = new Parent(20,"Ram");
        parent.setName("Shyam");
        System.out.println(parent.getName());
        parent.setAge(35);
        System.out.println(parent.getAge());


        Grandparent grandparent = new Grandparent(35,"Shyam");
        grandparent.setName("Ghanshyam");
        System.out.println(grandparent.getName());
        grandparent.setAge(60);
        System.out.println(grandparent.getAge());


    }


}
