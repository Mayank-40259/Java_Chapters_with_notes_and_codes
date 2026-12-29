package com.engineeringdigest.java.OOPs_Concepts.innerclasses.staticnestedclass;


public class Computer {

    //ek computer ka ek apna os hoga bhai tabhi ek or class create ki hamne Operating system.
    //ish liye hamne member inner class banate hai Computer ki jaise OperatingSystem.


    //these are fields or properties of Computer class.
    private String brand;
    private String model;


    //os --> operating system is the part of computer.
    private OperatingSystem os;

    //kl ko maine cd or dvd or pen drive ki bhi static class bana kr daal di toh
    //kuch dikkat nahi aayegi me sab ko access kr lunga computer class (Outer class se).
    //memory management (faltu ki memory loss nahi hogi.)bhi loss or km use hogi ish se.

    //eg:
    static class DVD{

        //fields or property.
        public String shape;

        //constructor hai dvd class ka.
        public DVD(String shape) {
            this.shape = shape;
        }

        //method hai regular message printing ke liye use kiya hai.
        public void displayInfo(){
            System.out.println(" DVD Shape : " +shape);
        }

    }


    //ikkatta karne ke liye aisa kiya hai hm ne.
    static class USB{


        //field or property.
        public String type;


        //constructor.
        public USB(String type){
            this.type = type;
        }


        //regular method.
        void displayInfo(){
            System.out.println(" USB Type : " + type);

        }

    }


    public Computer(String brand, String model, String osName){

        this.brand = brand;
        this.model = model;
        this.os = new OperatingSystem(osName);// same model walon ki tarah kyu nahi likha because of
        //osName as variable of string datatype passes parametrized constructor //Operating system toh ek class hai hi hai hamare paas.
        // toh ush class ko link karne ke liye os --> new OperatingSystem().--> set kiya hai.


    }

    public OperatingSystem getOs() {
        return os;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }


    //cheeze ek dusre se associated or judi hui (dependent hai) hai. computer(outer ya static class) ---> operatingsystem(inner/insided computer class).
    //ye reference mil jayega isse ki kab static or inner member karna hai.
    //inner class of Computer class is Operatingsystem access through os as referance in operating system.
     class OperatingSystem{ //iski hame koi jarurat nahi hai to ishe public se private bana sakte hai because of yahi sab kr diya computer ke constructor mein.
        //by default public apne app access ho jata hai bina public likhe in Operatingsystem. but private is not it must be written private.


        private String osName;


        //Setter function of OsName ka.
//        public void setOsName(String osName) {
//            this.osName = osName;
//        }

        public OperatingSystem(String osName) {
            this.osName = osName;
        }

        //to run the regular method of insided/inner class so to made getter or setter function.


        //os ke liye hi kyo getter banaya hmne pehle because of instance hai vo OperatingSystem class ka.
        //ushi ke ander hi displayInfo() method hai tabhi toh chala paaoge.

        //for osName --> getOs().displayInfo(); in Computer class or static class(Computer class).
        //for model --> getModel().displayInfo(); in Computer class or static class(Computer class).
        //for brand --> getBrand().displayInfo(); in Computer class or static class(Computer class).

        //display wale ko chalane ke liye hame private Operatingsystem inner class public / by default OperatingSystem kr do. from test class run error when not. --> yes done to run the test class code.
        public void displayInfo(){
            System.out.println("Computer brand : " + brand + " And model : " +model+ " And OS : " +osName);

        }

    }

}
