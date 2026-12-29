package com.engineeringdigest.java.All_kewords.Enum;

public enum Day{

    // private String lower;
   // SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;

    //These are pre-defined enum constants.

    //1).all enum constants first to end. with last semicolon(;) and between its commas(,).
    SUNDAY("Sunday","itvar"),  //Cannot resolve constructor 'Day(String). error aayegi.

    MONDAY("Monday","somvar"),


//set nahi karayenge yaha pr kyu ki hm constants ki baat kr rahe hain hm yahan pr.



    TUESDAY("Tuesday","mangalvar"),

    WEDNESDAY("Wednesday","budhvar"),

    THURSDAY("Thursday","bhraspativar"),

    FRIDAY("Friday","sukrvar"),

    SATURDAY("Saturday","sanivar");


    //2).fields ko likhe aap :-
    private String lower;
    private String hindi;


    //custom constructor call hoga.
    //the constructor must be private (implicit).

    //3).to access all parameters in all constants of enum.
     private Day(String lower,String hindi){
        System.out.println("our constructor called");
        this.lower = lower;
        this.hindi = hindi;
    }

    //4).Getter Methods :-
    public String getHindi() {
        return hindi;
    }

    public String getLower() {
        return lower;
    }
//enum finally ek class hi banti hai or iske ander me method bana hi sakta hu.
    //hr instanc ke sath me ye method chla sakta hu.
    //enum ke inside me aap constructor ko private ya default rakh sakte ho.
    //as jo hmne fields ka use kiya hai after list toh hm usse ek constructor banyenge day class(enum) ka
    //with passing arguments passed in list variables.


    //Example custom method to display values.
    public void display(){ //error ayega return statement missing ka toh hm. string hata kr --> void daal denge.
        System.out.println("Today is " + this.name() + " in Hindi is " + this.hindi()); //return na kara ke hm --> sout karwate hain.
        //aap normal methods likh paa rahe ho or aap fields bhi bana loge.


    }

    private String hindi() {
          return hindi;
    }
    //fields lagayege likhenge after list ke niche lagayenge naahi toh error ayegi upar likhne se.
    //ushi ko khte hain constant lagana --> nahi likho fields ko upar list ke and likho fields ko after list .

    //sabse pehle hm enum constant dalenge in enum class --> day me.
    //; --> end of list isko lagakr karte hain.
    //kya ye arrays hai --> nahi toh --> ???? why??? --> hmne cheeze list kr di hain.
    //as Sunday is a day, Monday is a day,......, Saturday is a day. same as for month,department,..etc.
    //enum better option hai jb hame cheeze list hi karni hai tb ke liye. in Dayclass.java ke interface under bakwaas hai but sahi hai Day.java enum me.
    //jitni bhi cheeze yaha likhi hai wo sabhi instance hai day enum ka as Monday is the instance of day(enum),.....,Saturday is the instance of the day(enum).
    //hm aaye the dayclass or interface class se vahan pr hm kya likh rahe the static final cheeze likh rahe the.
    //toh me bol sakta hu ki sunday,monday,...,saturday is the final instances of day class enum ke.
    //

//    public void setLower(String lower) {
//        this.lower = lower;
//    }
}
