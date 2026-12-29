package com.engineeringdigest.java.Collection_Frameworks.Lecture_01;

import java.util.ArrayList; // child class hai List ki.
import java.util.List; //Parent class Collection Interface ki. -->

public class Main {
    public static void main(String[] args){
        // int[] arr = new int[10];
//        Syntax of ArrayList :-
       // List<Integer> arrayList = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
//
//
        ArrayList<Integer> list1 = new ArrayList<>(11); //after method read.// internal arraylist ka size kya hai.
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        System.out.println(list1);



//        add method - 01 :-
        list.add(1); // 0
        list.add(5); // 1
        list.add(80); // 2
//      method-02    get(index) --> for print exact element from arraylist
        System.out.println(list.get(0)); //1
        System.out.println(list.get(1)); // 5
        System.out.println(list.get(2)); // 80

//       method-03  arraylist size method.
        System.out.println("ArrayList Size --> " + list.size());

//        iterate kiya hmne in loop me arraylist ko.
        for(int i = 0; i < list.size(); i++){  // i work kr raha hai ek pointer ki tarah
            System.out.print(list.get(i) + " ");
        }

        System.out.println();

//        simple tarike se iterate kiya hmne loop ko.
        for(int x: list){ // x align hua hai yahan pr as a variable not pointer.
            System.out.println(x);
        }

//       method-04 check kiya ki ye elements arraylist me hain --> true ki nahi --> false.
        System.out.println(list.contains(5)); //true
        System.out.println(list.contains(15)); //true
        System.out.println(list.contains(40)); //false

//        method-05 remove element from arraylist.
        list.remove(2); //remove element from arraylist at index 2.
//       iterate karke dekte hai 2 index wala element remove hua ki nahi.
        for(int x: list){
            System.out.println(x); // 1 and 5 not 15 --> remove ho gya.
        }
        System.out.println();
//        dobaara se add karunga agar me element with index vo bhi kr  sakta hu
//       method-06  beech me kisi index ko with value assign kr bhi karna hai.
        list.add(2,50);
        list.add(1,40);
        for(int x : list){
            System.out.println(x); // 1 40 5 50
        }
//        indexing bhi change ho gayi hai --> 1(0)->40(1)->5(2)->50(3).
//        method-07 set() --> change kr raha hai 3 index pe 60 kardega 50 ---> 60.

        list.set(3, 60);
        for(int x : list){
            System.out.println(x); // 1 40 5 60. yaha pr replace hoga vo element jise hm set method se set karenge.
        }
        System.out.println(list);//full list print hogi.

    }
}
