package com.engineeringdigest.java.OOPs_Concepts.Interface.animal;

public interface Animal {

    //in java8+ interfaces can have static or default methods

    //(animal) interface --> bina object ki class hoti hai
    //or bina object ki class me static method use hota hai for instance variable declaration.
    //1).Static Methods in interface. (from java8+).
    //2).Default Methods in Interface. (from java8+).

    //no object made of interface type class Animal.
    //because of implementation nahi hai iski toh kya soch kr banaoge
    //jb implementation nahi hai toh constructor bhi nahi hoga isme.
    //but made object of dog class because of dog class implements to Animal class.
    //abstract method and static constants.
    //we use implements to joined or related to another class or interface in interface program.
    //as abstract,final,static,extends,...et

    public static final int MAX_AGE = 150;

    //public likha freedout ho gaya or static likha vo bhi freedout ho gaya or final bhi ho gaya freedout.
    //because of freedout why?? --> because of static constant exists in interface program or class.constant --> final.final or static --> koi matlab hota nahi hai or public method me dekha hi hai.
    //same cheez hai jitna freedout ho gaya hai ushe hata do ya fir likha rhne do koii fark nahi hai.


    //agar apko instance me kuch add karana hai agal koi method without breaking something.
    //jaise void runmethod(); karaya hai niche.
   // void runMethod();//lekin hame pata hai ki dog class or cat class ke under runmethod ki implementation likhni padegi mujhe. with overiding method tab chalega ya access hoga ye dog or cat se.
    //jb hamne default method likha in interface(animal class) ke ander tb koi error nahi aayi. vajaye dog or cat class me aayi thi void runmethod() ke liye.
    //ye implement class jo hai ye inko inherit kr legi default ke regular method ko .--> Animal class.
    //access kaise karenge inko regular method default ko object banake implented classes ka jaise dog.run(),dog.eat(),dog.sleep(); or cat.run(),cat.sleep(),cat.eat();
    //ye fayda hai default method ka.
    //exam.man lo ek class hai interface ki pr 100 classes ushe inherit(implements kr rahi hai) jaise dog or cat ish animal interface class ko kr rahi hai.
    //toh 100 jagah implementation(dog cat jaisi classes me 100 classes hongi unme likhoge ye aap) karni hogi void runmethod ki agar issh 100 jagah likne se bachna hai toh default method likh dunga mein.
    //jaruri naahi ek hi method implement karu abstract wale bhi ho sakte hai.

    public abstract void eat(); //Modifier 'abstract' is redundant for interface methods.
    // as dog or cat(use kiya this keyword ko in default method mein) instance inko implement karayega dono method(upar or niche wale dono ko).
    //this ko nahi likh sakte hai in static method mein.
    void sleep();


    //public abstract void information();//if we create abstract keyword method with information regular method error shown in dog and cat implements(inherits property of animal class) animal class.


    //1).static method from java8+.
    //static hata do error aayegi because interface ka koi object nahi hota.
    //static hata diya toh jvm interface class ke ish regular method ko abstract maan leta hai.
    //or static hata ke body bhi lag jati hai.
    //this method is called from test class through Animal.info(); --> interface_name.method_name();
    //static method kyu aaye yaha pr fayde ke liye ki hame in utilsfile me public final or static nahi likhna padega.instance variable ke liye jb interface likh de class ki jagah.

    public static void info(){
        //static called by interface class.(interface ki help se call karaoge static ko).
        //static method only be accessed by interface class.
        System.out.println("This is an Animal interface.");

    }

     //ye call karaoge instance pe as object_name.method_name  --> dog.run();
    public default void run(int a, int b){
        //default keyword: 2 two uses in java
        //1).to studies switch cases
        //2).in interfaces it is a concrete method. run method kaise call karaoge.
        //default se koi error nahi aayi jaise abstact information wale method se aa rahi thi.or void runMethod se bhi nahi aayi. error.
        //ye fayda hai default method ka.
        //100 classes implements interface wali class ko toh hm use karenge default ka in regular or abstract method me.error or aayegi 100 classes me.
        //because of nahi toh 100 classes me likho vo regular method ko. fir access kr paaoge text class me. ya fir use karo default ka in interface class me or access to text class by implement class constructor object_name.method_name.
        //use this keyword in default method me.
        this.eat();//this ka instance hoga dono cat and dog chalega with respect to text class obj_name.eat_methodname.
        this.sleep();
        //ye implement class hai jo inko inherit kr legi.
        System.out.println("Animal is running");
        int c = a + b;
        System.out.println("sum of " + a + " and " + b + " is : " + c);

        //disturbance create nahi hoga default method se.
    }

}
