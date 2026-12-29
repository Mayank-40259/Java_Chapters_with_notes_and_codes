package com.engineeringdigest.java.OOPs_Concepts.WrapperClasses;

import com.engineeringdigest.java.OOPs_Concepts.StaticKeyword.Student;

public class Task {

    //Question related to wrapper classes.
    public static void main(String[] args){
          //student --> x.
        Student student = new Student(); //Student 1 create.
        student.id = 1;
        fun(student);
        System.out.println(student.id); // --> 1 hogi.

    }

 //dono ko combine or conclude kare toh --> object change nahi ho raha yaha pr.
    //student1 ka obj1 --> passed and (copy value obj1 to obj2) to student2 ka obj2. ko point kr raha hai.

    private static void fun(Student a){
        a.id = 2; //sout(student.id) --> 1 se ab 2 print hoga. //ab object change ho raha hai variable point kr raha hai --> pr object thodi na change hua hai.
//        Student student = new Student(); //Student 2 create.
//        student.id = 2;
//        a = student; //dono ke refrence variable ko equal kr diya
        //student1 ka obj1 ka reference keeps rakha or patka diya obj2 me student2 me.

    }
}
