package com.engineeringdigest.java.OOPs_Concepts.test;


public class Student {

    //properties/fields/instance variable & behaviour.
    private String name; //instance variable
    private int age; //instance variable
    private int rollNumber; //instance variable
    //variables ko set karna and get karna.

//    public Student(){
//        this.age = 10; //default constructor.
//    }

    public Student(String name, int rollNumber, int age){
        this.age = age;
        this.name = name;
        this.rollNumber = rollNumber;

    }
    //overloading.
//    public Student(String name){
//        this.name = name;
//    }
//    public Student(int rollNumber){
//        this.rollNumber = rollNumber;
//    }
//    public Student(int age){
//        this.age = age;
//    }

    public String getName() {

        return name;
    }

    public int getRollNumber() {

        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {

        this.rollNumber = rollNumber;
    }

    public void setName(String name) {

        this.name = name;
    }

//    public void setAge(int age) { //instance variable ko set kar raha hai.
//        if (age < 0) {
//            System.out.println("Invalid age");
//        } else {
//            this.age = age; //confusion create --> this keyword. jish pr bhi this ko call karaoge ush instance ki baat ho rahi hai.
//        }
//
//    }

//    public int getAge(){ //instance variable ko get kar raha hai.
//        return age;
//
//    }
//    //har ek instance variable ke liye getter setter function ka istmaal karenge.
//    //hm ne fields ka access private kr diya ishi leye hme getter setter methods banane pade.
//    //private se hm ushi class me access kr sakte hai apni property.


    public static void main(String[] args){
        Student student = new Student("Ram & Ghanshyam",21,19); //passed as arguments.//error in case of parametized or custumised constructor. //default constructor.//set and get already.
        System.out.println(student.getName());
        System.out.println(student.getRollNumber());
        System.out.println(student.getAge());
       // Student student1 = new Student("Shyam");


        //koi bhi aake kuch bhi kr sakta hai || --> || hm boundation lagana chahte hai.
       // System.out.println(student.Student());
        student.name = "Ram";
        student.age = 15;
        student.rollNumber = -1;
        System.out.println(student.name);
        System.out.println(student.age);
        System.out.println(student.rollNumber);
       // System.out.println(student.setAge(50)); //student kis student ki baat kar rahe hai ish student ki baat kar rahe hai --> this.age = age;

    }

    private int getAge() {
        age = 10;
        return age ;
    }

}
