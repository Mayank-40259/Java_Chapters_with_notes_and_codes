package com.engineeringdigest.java.All_kewords.Enum.ExceptionalHandling;


import java.io.FileReader;

public class Classic {


    //Stack Trace : -
    //it provides detailed  information about method calls that led to exception.
    //all understand --> ki flow kya hai kaha or kish line mein aaya hai exception.
    //in array ex. propogate hua hain level wise into main function mein. || main() <-- level1() <-- level2() <-- level3() ||.
    //ex --> insided try-catch block stack trace array implement karayi hai hm ne.


    //hm ne jitne bhi methods or exceptions padhe hai tb se ab tk exceptional handling ke lecture mein.
    //tb tk koi dikkat nahi aayi compiler ko. --> that exception is called
    //Checked or Unchecked Exceptions :
    //


    public static void main(String[] args){ //ye kya naya aa gaya throws se -->
        //lekin ye kya hai method ke signature main //-->Throws keyword hai -->throws. //fileNotFound ki jagah hm exception bhi likh sakte hai.
        //lekin hai kya ye throws --> means of throws --> 1).yaa toh aap try-catch karte ho ya fir aap --> 2).iske caller ko responsible kr dete ho.
        //ki sir dhayan rakhna ki yeh exception throw kr sakta hain. ex as --> mainfunction() --> l1() --> l2() --> l3() (uper ki exception handle kr li).
        //hm kisi bhi method main try catch kr sakte hain.--> koi dikkat nahi hai.
        //ya fir hm aware karwa sakte hai to the caller ye jo method hai ye exception throws kar sakta hai.

        //ya toh try-catch lagayiye --> ya iske method me jahan bhi ye call ho raha hai.-->uske method me likhiye throw with s --> throws likhiye.
        //ki suniye ye FileNotException->exception ko throws karta hai.
        //toh aap handle kr ligiye. --> aap kon hain jvm me daal dijiye.






     //   Classic a = null;
      //  a.setId(1234); //in se compiler ko koi dikkat nahi ho rahi toh inko bolte hai Unchecked Exceptions <-- ye compiler ke duwara ye check nahi ho rahe.
        //not being checked at compiled time. that are called unchecked exception --> nullpointer,arrayIndexoutofbounds,arithmetic exception are example of unchecked exceptions.

        //lekin kuch aise hote hain jo compile time pr check kiye jaate hain unko khte hain
        //Checked Exception : checked at compiled time that is called checked exception.
        //ex. FileReader exception. --> file ko set karna in our code --> read,write, and --> that concept is called File Handling.
        //Example of file handling. vo sab baad ki baat hai file reader se file kaise read karte hain.
        //ek error aa rahi hai or exception aa rahi hai --> Unhandled exception: java.io.FileNotFoundException.
      //   FileReader fileReader = new FileReader("a.txt");

         //use of try-catch :- or multiple try-catch ho sakte hain insided it as nested try-catch block ho sakte hain.
        try{
            FileReader fileReader = new FileReader("a.txt");//yaha do raaste hai ya toh file honi chahiye ya fir exception to signature method ko likh dijiye --> that is known as handling the error/exceptions.
            //abhi bhi error aa rahi hai (ArithmeticException e) likha hua hai catch block ke ander.
            //kb nahi aayegi error --> jb hm ArithmeticException change karenge --> IOException ke naam se. ke under aati hai File reader ki exception.
            //Exception is the super class of all Exeptions classes.
            //iske ander saari exceptions aati hai iska dusra naam Throwable exception bhi hai.
        }catch(Exception e){ //Checked exceptions hai jo check kiye jaate by compile or --> aapko bola jata hai ki --> ho sakta ho ki file na hue ho read txt toh code jo hai compile nahi hoga to isliye signature add a method option in intellijidea error shown or handle it option.
            //ya toh try-catch likh dijiye ya fir add exception to method signature.

        }




      //  level1(); //this is the syntax of calling one function/method to another ones.
        //applying try-catch block.
        //agar mein try catch nahi chalata hu toh pura red wale exceptions aaenge output mein.
        //or agar chala diya toh apne hisaab se pata kr lunga ki konsi exception hai yahan pr.


//        try{
//
//            level1(); //logic in try block.
//
//        }catch(Exception o){ //e change to --> o.
//
//           // System.out.println(e);
//         //  // System.out.println(" ArrayIndexOutOfBoundsException : ");
//
//            o.printStackTrace(); //same cheez aa jayegi red exceptions.
//
//            //or
//
//          //  o.getMessage();
//
//            //or
//
////            StackTraceElement[] stackTrace = o.getStackTrace();
////            for(int i = 1; i < stackTrace.length; i++){
////
////                System.out.println(stackTrace[i]); //same thing print hogi as --> red wale exceptions jaise print ho rahe the vese hi print honge bs tb khud ho rahe the.
////                //ab hm logic likh kr kr rahe hai.
////
////            }

      //  }
    }

    public static void level3(){

        int[] array = new int[5];   //but index in array is start from 0 to 4 because length of array is 5.
        array[5] = 10;   // --> array of 5 index is --> 10;
        //this type of error shown below commented. as exceptions.
//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5.
    }

    public static void level2(){
        level3();
    }

    public static void level1(){
        level2();
    }

}
