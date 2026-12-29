package com.engineeringdigest.java.All_kewords.Enum;

public class Maining {

    public enum Months{  //static kyu hataya --> inbuilt static feature hai ye.
        //static redundant hai yaha pr --> means hatane yogya.

        JANUARY, FEBRUARY, MARCH, APRIL, MAY, JUNE, JULY, AUGUST, SEPTEMBER, OCTOBER, NOVEMBER, DECEMBER;
    }
    public static void main(String[] args){
        Day day = Day.SATURDAY; //change the name of day --> Day.SUNDAY --> Day.MONDAY --> DAY.TUESDAY .... --> DAY.SATURDAY.
        //using switch case;
        String s = "Today is ";
        //new switch case in java 12 me tha ye .
        //switch ka naya syntax hai jisme hm arrow use kr rahe hain.

        switch (day){
            case SUNDAY -> {
                System.out.println(s + "Sunday....!");
                break;
            }
            case TUESDAY -> {
                System.out.println(s + "Tuesday....@");
                break;
            }
            case  WEDNESDAY -> {
                System.out.println(s + "Wednesday....#");
                break;
            }
            case  THURSDAY -> {
                System.out.println(s + "Thursday....$");
                break;
            }
            case  FRIDAY -> {
                System.out.println(s + "Friday....%");
                break;
            }
//            case  SATURDAY -> {
//                System.out.println(s + "Saturday....&");
//                break;
//            }
            default -> {
                System.out.println("Weekend !! --> Restart new Week !! @-1-2-3 ");
            }
        }
        System.out.println(Months.JANUARY); //-->abhi toh ek hi class hai dono ki 1). weeks ke--> days ki. 2). year ke--> months ki.
        //as nested class --> (class insided another class) hm ne use kiya hai months me.
        //agar dusri class hoti toh likh te main.Months at constructor line me jahan likha hain --> Day day = Day.SUNDAY.--> Month month = Month.JANUARY.


    }
}
