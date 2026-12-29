package com.engineeringdigest.java.OOPs_Concepts;

import java.lang.*;


public abstract class Animal { //ishi ko khte hai abstract class <--//abstract keyword likheye. b/w accessspecifier and class.
                          //abstract class me regular method ho sakte hai kya.--> yes hote hai.
                          // koi bhi method ko abstract karna hai toh class ko abstract karna hoga.but ush class me regular method bhi hone chahiye.
    //hm animal ke object ko create nahi kr sakte but constructor likh sakte hai.

    private int age;
    private String name;
    private boolean hasSuperPowers;

    //public : ushi same package ke ander accessible hai/
    //protected : use karenge tb jb ush field or method ko access karaenge jo Animal class ko extend karegi.

    protected Animal(){ //public (error generated)--> protected.


        this.hasSuperPowers = false;

    }

    public int getAge() {

        return age;

    }

    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name;

    }

    public void setAge(int age) {

        this.age = age;

    }
    //apko class ko public rakhna hoga ya protected in Animal to access from anywhere in package and another package class access to animal class through extend keyword package respectively. to use abstract keyword.
    //protected and public keyword class me use kare to override with another class in same package like.Abstraction.
    //private in Animal se access nahi kr sakte ushi package ki or classes me or another package ki class se to animal class through extend keyword.



    public abstract void sayHello();//public access by
    //iski body or defination kon dalega child class(Dog). //abstract method <-- jinbhi method ki body nahi hoti unko abstract method khte hai. //{
//        System.out.println("....");
//    } ya toh body likhiye method ki ya abstract keyword ka use kigiye in between accessspecifier and returntype.
//apko koi method aise likhna hai ki koi defination nahi deni hai but declare karna hai. to use --> abstract. in method show error.
    //for error free code abstract ko class and accessspecifier ke beech me likheye --> in class also write.
    //case1).abstract method na bhi ho toh bhi kuch nahi hota.--> Yes. & case2).abstract class nahi hai pr abstract method hai --> No.

    public void sleep(){ //concrete method.

        System.out.println("zzz....");

    }


}
