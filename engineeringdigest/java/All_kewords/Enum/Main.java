package com.engineeringdigest.java.All_kewords.Enum;


public class Main{

    //Introduction of Enum to Enumeration :-
    //jb ek hi string baar baar use hoti hai toh hm ushe constant bana dete hain.

    public static void main(String[] args){
        Day monday = Day.SUNDAY;
       // System.out.println(monday);
        System.out.println(monday.getLower());
        System.out.println(monday.getHindi());

        //methods ko off kr denge abhi
        //instance of day --> MONDAY --> monday.
 //       monday.display(); // display se hm enum class ke under ka method chalayenge.
//       int ordinal = monday.ordinal();// having methods also in enum.// monday is an object of Monday instance of day class ka
//       System.out.println(ordinal); //print index position of monday in list of file or class --> day.java // enum.java ke under ordinal method pehle se hai jo ki ordinal return karta hai.
        //Enum.java ko Day.java internally extends karta hai.
        //we access this as method with day_name.method_name_ordinal.
//        monday.name(); // name me naam likha hai --> Monday,Tuesday,Wednesday,Thursday,Friday,Saturday --> string as name hi ayega.
        //photo wale code me do cheeze hai name or ordinal jo ki call kr rahi hai. --> super ko --> constructor ko call kr raha hai.
//        System.out.println(monday.name().toUpperCase()); //Monday//name print hoga.
//        Day enumDay = Day.valueOf("MONDAY"); //valueof me di gayi string match hogi from list wali days ki table se.--> ho gaya toh thik hai return kr dijiye or agar nahi hua toh error aayegi. //string converted into enum.
//        System.out.println(enumDay);  // return kar dena valueOf ki string ko match karega list se match ho gayi to return karega.

        //Applying Exception handling.
//        try {
//            Day enumDay1 = Day.valueOf("TUesDAY");
//            System.out.println(enumDay1); // return karega agar match hua list se // nahi hua toh error dega.
//        }catch(Exception e) {
//            System.out.println(e + "IllegalArgumentException");
//        }

//        //error ayega --> as Exception --> IllegalArgumentException.<-- Enum.java.
//        Day[] values = Day.values(); //ye array dega of values ki
//        //loop lagayege for each.
//        for(Day i : values ){  // as --> : . //Day i as class of days in i for every time of iteration.
//            System.out.println(i); //print hoga index wise as i name from 0 to 6 index name of days --> Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Saturday.
//
//        }



//        System.out.println("Sunday");
//        System.out.println("Monday");  //monday written in many times.
        //Define a constant instead of duplicating this literal "Monday" 10 times.


//        System.out.println("Monday");
//        System.out.println("Monday");
//        System.out.println("Monday");
//        System.out.println("Monday");


        //galti hone ke chances nahi hain future main.
        //kitni baar bhi likho ab monday access from Dayclass.java as --> Dayclass._Day_Name.
        //future me hm kya karenge --> frequently used data (jo change nahi hoga) use karenge code me toh ush se badiya hai --> constant bana lo final keyword or static used in Dayclass.java.
        //class me interface bhi bana sakte ho aap by using interface keyword from class to interface.


//        System.out.println(Day.TUESDAY);
//        System.out.println(Day.MONDAY);
//        System.out.println(Day.WEDNESDAY); //ye hua kaise --> internal working.


        System.out.println(Dayclass.MONDAY);
        System.out.println(Dayclass.MONDAY);
        System.out.println(Dayclass.MONDAY);
        System.out.println(Dayclass.MONDAY);
        System.out.println(Dayclass.MONDAY);


        System.out.println(Dayclass.TUESDAY);
        System.out.println(Dayclass.WEDNESDAY);
        System.out.println(Dayclass.THURSDAY);


        System.out.println(Dayclass.SATURDAY);
        System.out.println(Dayclass.SATURDAY);
        System.out.println(Dayclass.SATURDAY);
        System.out.println(Dayclass.SATURDAY);
        System.out.println(Dayclass.SATURDAY);


    }
}
