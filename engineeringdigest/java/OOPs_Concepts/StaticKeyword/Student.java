package com.engineeringdigest.java.OOPs_Concepts.StaticKeyword;


public class Student {

    public static int count = 0; //ye ek class ki property hai kisi instance(object) ki nahi hai. //static use access in to constructor count writes through class name not object name.
    //not use static so hr student ki copy ho jayegi or sb me ek hi padha hoga
//all things below is of not to class it is for instance ki hai.
    public int id;
    private String name = "Ram";
    public int age;
    public int salary;


    public Student(){
        count++;
    }

//    static{
//        System.out.println("Hello");
//    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static void getCount(){
        System.out.println("Total students: " + count);
    }

}
