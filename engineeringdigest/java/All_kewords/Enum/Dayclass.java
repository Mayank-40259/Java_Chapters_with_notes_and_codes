package com.engineeringdigest.java.All_kewords.Enum;

public interface Dayclass { //class --> interface (freed out ho jayega public static final ).

//not write main function in enum code but write this :-
//class me interface bhi bana sakte ho aap by using interface keyword from class to interface.
    //freed out ho gaya public static final.
    //cheeze bahut jyada likhni pad rahi hai bahut bada code hai toh ab hm enum ka use karenge ish me.new class --> class with class_name as enum with enum_name.


    //photo or screenshoot hai yaha pr ek.
    //public final class Day extends java.lang.Enum<Day> .
    //koi extend nahi kr sakta isko final class ban gaya hai ye.(final banna matlab --> koi extend nahi kr sakta isko.)
    //kyu nahi karwana java ko isko extend agar hm enum(day.java enum wala class) bana rahe hain koi toh kyu nahi karwana extend.
    //agar aap extend karwa loge toh ye constant kaise rahe.
    //days in one week mein 7-seven days hi toh hote hain fixed hain na vo toh.
    //toh extend karwake karna hi kya hai alag se 8th day add karna hai kya aapko.
    //java chatur hai usne final laga diya at compile time. or ushe class bana diya or vo extends kr raha hai pre-defined enum ko(package--> java.lang.Enum<Day> <_?_> --> generics lecture me dekhenge hm. Enum class ko extend kr raha hai.).




    public static final String SUNDAY = "SUNDAY";

    public static final String MONDAY = "MONDAY";

    public static final String TUESDAY = "TUESDAY";

    public static final String WEDNESDAY = "WEDNESDAY";

    public static final String THURSDAY = "THURSDAY";

    public static final String FRIDAY = "FRIDAY";

    public static final String SATURDAY = "SATURDAY";

//    public static void main(String[] args) {
//    }

}
