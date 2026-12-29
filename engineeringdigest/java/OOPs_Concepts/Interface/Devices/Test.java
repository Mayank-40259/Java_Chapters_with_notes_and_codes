package com.engineeringdigest.java.OOPs_Concepts.Interface.Devices;

public class Test {

    public static void main(String[] args){
//
//        Smartphone smartphone = new Smartphone();
//        smartphone.clickPhoto();
//        smartphone.powerOn(); //confusion create ho raha hai konsa powerOn call karaye kish class ka.//ambiguity aa jayegi because of konsa power on karna hai class call ye kon batayega smartphone --> cant possible multiple properties inherits in it.

        Smartphone Sm = new Smartphone(3,6);

        //Phone interface class ke methods hai ye.
        Sm.makeCall("7464837505");
        Sm.endCall();

        //Cameras interface class ke methods hai ye.
        Sm.takePhoto();
        Sm.recordVideo();

        //Music Player interface class ke method hai ye.
        Sm.playMusic();
        Sm.stopMusic();

        //ishi tarah se achieve hoti hai multiple inheritance in java ke ander.

    }

}
