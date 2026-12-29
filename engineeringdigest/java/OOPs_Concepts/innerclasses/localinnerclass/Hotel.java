package com.engineeringdigest.java.OOPs_Concepts.innerclasses.localinnerclass;

public class Hotel {

    //-->Hotel kya hai hotel ek class hai jaha pe rooms hai or kuch currentlybooked rooms.
    //-->

    //properties and fields.
    private String name;
    private int totalRooms;
    private int reservedRooms;


    //constructor :
    public Hotel(String name,int totalRooms, int reservedRooms){


        this.name = name;
        this.totalRooms = totalRooms;
        this.reservedRooms = reservedRooms;


    }

    //
    //regular methods :ek hi method hai yaha class hotel ka.

    //jo reserveRoom hai voh attempt karta hai a given number of rooms.
    public void reserveRoom(String guestName, int numOfRooms){
        //hm ne reserveRoom or totalRooms nahi diye hai in parametrize constructor mein. diye hai --> guestname or numOfRooms diye hai. --> ye easily access ho rahe hai kish method se validate wale se or voh kaha likha hai --> ishi method (reserveRoom()) hi likha hai hm ne.
        //ish method ki class (class ReservationValidator) me sab likh diya hai logic ke hisaab se totalRooms,numOfRoom and reserveRoom.
        //that class is known as Local Inner Class.

        //written a class in regular method no error shown why ??? --> shocking me again and again ???.
        //method ke under me class likh paa raha hu --> or class ke under toh method likh hi sakte hai.

        //class ko minimize bhi kr sakte hai.

        //Ye ReservationValidator class hai jo ye ek ---> local inner class hai.
        //jo ki hm ne reserveRoom method mein daali hai. --> kyu daali hai ????.
        //taaki hm encapsulate kr paaye validation ke logic ko.
        //validation logic hai vo tightly coupled hai Reservation process se.
        //by placing the validation logic inside reserveRoom. hum kya kar rahe hai.
        //hum context set kar de rahe hai. iska istemaal bs hm yahi karenge or kahi nahi karenge.or kahi hoga hai nahi
        //ish method ke under hi likh do baahar toh jaoge hi nahi --> koi matlab hi nahi banta.
        //ishi liye hm ne ish class ko ish method me daal diya hai.
        class ReservationValidator{ //logics to run the hotel or roombooking to guest name and roombooked or availablity sab yahi daal di as Logic.


            //method hai ye but boolean result dega ek ek condition ke hisaab se return (false or true).
            boolean validate(){

                //guest name hoga hi naki (null --> empty) or String --> use isBlank() --> " isBlank hogi string " <-- aapki.

                if(guestName == null || guestName.isBlank()){
                    System.out.println("Guest name can not be empty !");
                    return false;
                }

                //numOfRooms are less than 0 means negative shown message rooms should be positive.

                if(numOfRooms < 0){
                    System.out.println("Number of rooms should be positive");
                    return false;
                }

                //booked rooms + numOfRooms are more than totalRooms available in Hotel.

                if(reservedRooms + numOfRooms > totalRooms){
                    System.out.println("Not enough rooms available.");
                    return false;
                }
                //agar in sabhi conditions me se kuch bhi nahi chala toh sab thik hai.---> return true.---> kr dijiye.
                return true;

            }

        }

        ReservationValidator validator = new ReservationValidator();
        //hm object bhi bana paa rahe hai validator of Reservedvalidator class ka <-- Local class hai ye hamari.


        //validator object jo banaya tha Reservationvalidator se ush se hm ne validator method ko chlaya in if condition.
        //-->wrong.//-->future me bhi agar me ish me kuch banaunga toh check karunga ki validate hai ki nahi.

        //agar validate ho jata hai toh reserved room ko numOfRooms se add karwa dijiye.
        if(validator.validate()){ //faayda kya hai hame just jarurat padegi ki validate ki jarurat padegi
            //because yeh validate method can access enclossing class.
            //(ye bahar wali hotel wali class ki fields or properties ko bhi access kr paa raha hai).

           // reservedRooms = reservedRooms + numOfRooms //or use assignment operators.
            reservedRooms += numOfRooms;
            //jitne numOfRooms unko book karne hai unko reserved room me daal dijiye ga.
            //for further reservation.
            //and print reservedRooms.

            System.out.println("Reservation confirmed for " + guestName + " for " + numOfRooms + " rooms.");

        }
        else{ //if validation is failed so print else condition by default.

            System.out.println("Reservation failed");

        }

    }

}
