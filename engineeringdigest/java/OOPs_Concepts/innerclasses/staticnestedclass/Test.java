package com.engineeringdigest.java.OOPs_Concepts.innerclasses.staticnestedclass;

public class Test {

    public static void main(String[] args) {

        Computer computer = new Computer(" Dell "," Latitude 3410 "," Windows ");
        //computer.new OperatingSystem(); //private access hai ye inner class (Operating system) insided Computer class.//private kr do ge toh vahi or ushi class me access kr sakte ho.


//        computer.getBrand().displayInfo();
//        computer.getModel().displayInfo();
        computer.getOs().displayInfo();
        //kl ko maan lete hai hm ko usb ka object bana na hai.
        //yahi link hongi static or inner class ek dusre se.
        //hme pata hai ki dono alag cheeze hai.
        //computer ka instance banne se static class ka instance pr koi asar nahi padega.
        //khne ka matlab hai memory jo hai vo bachh rahi hai.
        //computer instance -->|ban raha hai uski wajah se| --> Operating System ka bhi instance banega. toh fir usb toh kisi instance se attach hona chahiye.
        //usb toh kissi se attach hona chahiye na. --> //part of the class hai ye.

        //instance as object hota hai oops me.
        //instance hajaron ban jaaye computer ke.
        //Computer ke ander static class join ki USB ka instance => relate kiya hai => new keyword to computer se static class (USB). or fir String pass ki hai.
        Computer.USB usb = new Computer.USB(" TYPE-C ");
        // 1).computer class |-->| 2).static class (USB) |-->| 3). instance of usb class to computer.USb(string "passed").
     //   Computer.USB usb2 = new Computer.USB(" TYPE-V ");
        //usb ke instance toh alag hi banenge jb hm aise likhenge.

        Computer.DVD dvd = new Computer.DVD("Rounded");
       // Computer.DVD dvd1 = new Computer.DVD("Chip-Formate");


        //in sab static class USB,DVD,CD And Outer class Computer ko ikkatta karne ke liye likha hai static ko.




    }

}
