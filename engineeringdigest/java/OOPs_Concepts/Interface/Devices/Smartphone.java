package com.engineeringdigest.java.OOPs_Concepts.Interface.Devices;

public class Smartphone implements Cameras, Musicplayer, Phone {
    //Class 'Smartphone' must either be declared abstract or implement abstract method 'takePhoto()' in 'Cameras'
    //upar line wali error methods sets wali hai
    //bhai intelii j samajh dar hai usni implements kr diye methods in multiple inheritance wali class me.
    //in smartphone ki class me override kr diye all implements classes(Phone,Musicplayer,Cameras). access property by object or interface
    //yaha pr inheritance effectively archive ho rahi hai. --> yes.
    //na hi purely archive ho rahi hai --> not.
    //intellij samajh gaya ki aap implements karana chah rahe ho smartphone se phone,musicplayer,camera ko.
    //ovveride kiya hai method ko.

    //public class Smartphone extends Cameras,Musicplayer{

    //class ko interface ke sabhi methods ko khud likhkr define karke(statements likh kr sout.message) pura karna padhta hai.
    //ek class(smartphone) bahut sari interfaces classes(phone,musicplayer,cameras) ko implement kr sakti hai.


    public Smartphone(int a, int b){

        int c = a + b;
        System.out.println("Addition is of " + a + " & " + b + " is : " + c);

    }

    //sabhi implemented class ki properties hai smartphone wali class me.
    //through access all classes in one class is called multiple inheritance.
    //phone,camera,musicplayer all property aceess by smartphone class through using interface or implements (keyword) in class of smartphone wali me respectively.


    @Override
    public void takePhoto() {
        System.out.println("Take photo from smartphone");
    }

    @Override
    public void recordVideo() {
        System.out.println("recording video with smartphone");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing Music on smartphone.");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stopping music on smartphone");
    }

    @Override
    public void makeCall(String number) {
        System.out.println("Calling " + number + " from smartphone");
    }

    @Override
    public void endCall() {
        System.out.println("End calling on smartphone");
    }


    //Musicplayer,Phone {
    // not possible in java multiple inheritance smartphone extends phone,musicplayer,cameras.
    //smartphone work as all three phone,camera and musicplayer.
    //we can solve this approach in java through interfaces.
    //Class cannot extend multiple classes.
    //to use interface for thik karna of this problem.
    //to interface of class all extends to cameras,musicplayer or phone.
    //multiple inheritance achieve hoga interface use karke in java ke under.
    //vahi classes jo related hoti hai ek class se as smartphone implements Cameras,Musicplayer,Phone.
    //Smartphone,phone,Musicplayer interface word lagauga.


}
