package com.engineeringdigest.java.OOPs_Concepts.StaticKeyword;


public class Test {

    public static void main() { //main function me static kyu hai because jvm calls him(static) call without any object of test class.

        Student student1 = new Student();
        student1.setAge(12);
        student1.setName("Mayank Kumar");
        student1.setId(2402969);
        student1.setSalary(25000);
        Student student2 = new Student();
        Student student3 = new Student();
        Student student4 = new Student();
        Student student5 = new Student();
        Student.getCount();
        System.out.println(Utils.max(1,22));
        System.out.println(Utils.min(1,22));
        System.out.println(Utils.trimAndUppercase(" edufjk uuigeigijgi  "));
        School.getInstance();
        //Utils.PI = 2.32;
        System.out.println(Utils.PI);

        //1st call class and then  reference of class,instance,
        System.out.println(Student.count);//class ki property hai count toh hm static use kr lete hai as class name -> Student.count//for use in static count wale case me.
      //  System.out.println(student5.count);//1//how we access all 5 students at same time to the constructor student.

        //2).static member : note:Static method can not use non-static data members or call non-static method directly.
        /*similarly this and super cannot be used in static context.
         */
       //1).static variables initialize ho jate hai sabse phle without creating object but writing static keyword.
        //3).static block jo ki execute hoti hai jb class load hoti hai memory ke ander.
        //uska syntax kya hota hai : static { //block //statements; use kaha hota hai static variables ke initialization ke liye.or logical if else or for loop...
        //                            } class load kaise hogi window me as test class classname.getcount method call karoge. toh vo phle hi call ho jayega memory se.
        //static ka use: for utility of clases as utils class
      //  student1.setAge(12);

        System.out.println(student1.getName());
        Test test = new Test();
        int a = 1, b = 2;
        int c = test.sum(1,2);//without made test class object not calls so we made class test object to called method or behaviours of sum.
        System.out.println("sum of two numbers "+ a +" & "+ b +" is : " + c);

    }

    public static int sum(int a, int b){ //static likhna padega calls through test class reference or object se.
        return a + b;
    }

}

