package com.engineeringdigest.java.OOPs_Concepts.Polymorphism;

public class Test {

    public static void main(String[] args){


        Animal myAnimal = new Animal();  //call to Animal class.
        myAnimal.saysHello();



        //we change the reference of class dog --> class animal because of dog class extends Animal class properties.
       // Dog(Dog --> Animal)(reference) dog(object variable of dog class) = new Dog()(dog class properties and behaviours and constructor call);
        // call to Dog class. same as with cat.
        Animal bob = new Dog(); //upcasting.and downcasting //new keyword dynamically memory allocated for Dog ke liye or jo Dog ka object create hu hai vo ish dog ke ander daal diya jata hai ki referance Animal ka hai.
        bob.saysHello(); //jb hm run karenge isko tb actual me dog object jo hai jo sub class hai child/derieved class hai or jo uske ander jo method hai vo call hoga.
        bob.saysBye();//dog --> bob. dono reference the Animal ke pr change kiye hai dog --> to bob.//jo jo animal me method honge vahi call kara sakte ho.//this is not possible with Dog JVM //dog.saysBye() method to Animal is calls with override.



        //kyuki jvm ko pata hai ki aapne dog ka object banaya hai toh me Dog ke ander dekhunga saysHello method ko call karunga or ki defination kya hai.
        //same as cat.
        //that is called run time polymorphism.
        //run time se pata chal raha hai ki konsa method chal raha hai.
        //run time pr decide ho ki konsa method chal raha hai.
        //dynamically dispatch ho raha hai method.



        //Cat --> Animal. cat is also extends the properties and behaviours of Animal class.
        //Cat cat = new Cat();
        Animal cat = new Cat();  //call to Cat class.
        cat.saysHello(); //ye kish se achieve ho raha hai method overriding se.



        double d = 2.323223;
        int e = (int)d;
        System.out.println(e);



        //Dog mydog = dog; --> means ishme reference new Dog ka hi hai. matlab Dog mydog = new Dog(); but isko cast kr sakte hai ishme Dog mydog = (Dog) dog;
       // Dog mydog = (Dog) dog; // downcasting.


    }

}
