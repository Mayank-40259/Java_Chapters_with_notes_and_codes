package com.engineeringdigest.java.OOPs_Concepts.accessmodifiers.zoo;


public class Animal {
    private String name;
    protected String sound;


    public Animal(String name, String sound){
        this.name = name;
        this.sound = sound;
    }


    public void makeSound(){
        System.out.println(name + " make a sound : " + sound);
    }


//protected use : vahi class call kara sake changeSound method ko jo animal class ko extend kr rahi hogi.jaise dog extends Animal class.
    protected void changeSound(){
        this.sound = sound;
        System.out.println(this.sound);
    }

}
