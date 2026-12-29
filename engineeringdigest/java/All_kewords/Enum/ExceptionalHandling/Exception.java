package com.engineeringdigest.java.ExceptionalHaling;


public class Exception {


    //1).ToString Method() : kya hota hai ye toString method() ??
    //-->duniya mein jitne bhi classes hai or hm banayenge ya fir pehle se bhi bani hui hai.
    //-->sab object ek class hai usko extend karti hai.
    //--> jb divide / by zero exception aata hai tb constructor call hota hai.
    //-->ushe set kar rahe hai jishki value detailed message hai.
    //--> All set in screenshots of java exception language.
    //object name in code like exception e.



    //2).Hierrarcy : likhi hui hai in screenshot in hierrarchical structure.
    //-->hr class java mein extends karti hai object class ko ..... in going in roadmap check exception of arithmetic to match screen shots.
    //-->the link is to connect all packages in java. --> follows Herrarchical Nature.
    //-->Polymorphishm : agar aap reference de rahe ho parent class ka toh object bana sakte ho usme.


    //3).StackTrace :
    //
    //
    //

    //can i say this program will run perfectly ?

     public static void main(String[] args){
//        Student student = new Student();
//         System.out.println(student); // print hota tha as Student@53d8d10a.
    int[] numerators = {10, 200, 30, 40};
    int[] denominator = {1, 2, 0, 4};
    for(int i = 0; i < 10; i++){
        //char line print hongi acche se fir alag tarah ka exception aa jayega. //condition i < numerators.length .---> changed to 10. for making error in code is known as another word Exception (ArrayIndexOutOfBoundsException)--> to handle this through exception handling.
        //after 10 when indexing or length or an array elements is --> printing with the given length of array indexices after that print exception name --> ArrayIndexOutOfBoundsException .

         try{

             System.out.println(divide(numerators[i], denominator[i]));

         }catch(java.lang.Exception e){  //-->ArrayIndexOutOfBoundsException :
             // agar naam likh doge or object se call hoga vo toh full exception name nahi likha aayega.
             //agar pura likhna hai toh ish error or exception ki parent exception class likhni padegi --> Exception e <-- ArrayIndexOutOfBoundsException e.

             System.out.println(" ArrayIndexOutOfBoundsException :");

         }

          }
            System.out.println("Good job :");
       }
            //ye code chal toh jaa yega intellij idea mein pr dikkat hogi ek kya--> 10 /n 100 /n zero not divide any of digit --> infinity.

    //exception aaya hai 20 line main arithmetic exception aaya hai.
    //* ish statement or code ko try kariyega to resolve or handling exception (Exceptional Handling).
    //  try{
    //     return a / b;
    //     }catch (ArithmeticException e){ //e as an object is thrown by JVM. or e object hai Arithmetic exception ka. //exception aayega agar kuch bhi toh vo catch me aayega likha hua statement.
    //        return -1;
    //      }
    //to use kijiye ish ko code ke ander.
    // */

    public static int divide(int a, int b){
         try {
             // return a / b; //return comment kiya hai taaki samjh sake numllpointer exception ko.

//             Student student = null; //koi saa bhi exception aa sakta hai --> null pointer shown in the student class.
//             student.setId(1234);
//             System.out.println(student.getId());
             return a / b;

             //aapne parent class daal di hai upar
             //koi sa bhi exception aayega yahi catch ho jaayega.

         } catch(Throwable e) {  //apne aap likh kr aa gaya nullpointer exception. //likh sakte ho aap --> ArithmeticException --> RuntimeException --> Exception(Readability or maintainability thik rahegi ish se.) --> Throwable.(Catch Exception instead of Throwable.)
                 System.out.println(e);
               return -1;  //return comment kiya hai for error naa aaye.
             //   return -1;
             //or sub-class daal di hai niche.

             //hm arranged karenge exceptions ko in an hierrarchical order mein to set an order and error free code.
         }  //catch(ArithmeticException  | NullPointerException e){ //multi exception hai yaha pr --> check karenge hm order ko ushi table ke hisaab se.
             //null pointerexception is the sub class exception hai of ArithmeticException ki.
             //disjoint exception hone chahiye in Multi-Exception mein.
             //runtime exception is the subclass of exception class ki.
             //hm & or | or --> logical operator ka use karte hai.


            // System.out.println("Arithmetic exception : ");
           //  return -1;

            //catch(NullpointerException e){} --> yeh null pointer exception ka hai. // low level ki exception hogi ye //1). null pointer ki error ki vajah se ye chalega.
             //Exception 'java.lang.NullPointerException' has already been caught.
             //ek baar check kr lena table se order mein Hierrarchical order ke hissab se.

//             System.out.println("Null pointer exception : ");
//             return -1;
             //nahi toh return ho jayega -1 upar se hi.

//         }catch(ArithmeticException e) { //Between the Two exceptions expection. // 2). Arithmetic error ki vajh se ye chalega.
//             //Exception 'java.lang.ArithmeticException' has already been caught.
//
//             System.out.println("Arithmetic exception :");
//             return -1;

        // }
         //catch(RuntimeException e){ //sub class Exception hai ye jo ki iske niche likhi hai --> Parent exception hai.
          //   System.out.println("Runtime Exception : ");
          //   return -1;

        // }
//         catch(java.lang.Exception e) { //Father or Parent class. // 3). or koi bhi error hogi toh saare or koi se bhi errors ho sab mein yahi error aayega because of father of all exception is Exception or Throwable.
//             System.out.println("Exception :");
//             return -1;
//
//         }
             //to ye ab chal kaise gaya code so it will see in ToString()Method.

             //lekin hamara pura code chal jayega rest of exception ko chod kr.

//         // 30/0 --> infinity hota hai.
//        //sir compilation me koi dikkat nahi hai code chal bhi raha hai --> 1st iteration complete --> 2nd iteration complete --> 3rd iteration me code hamara fat gaya hai ya error(exception). aa gayi hai.--> 4 iteration (40/4 --> 10 ans aata lekin nahi chla.) toh  chalna chahiye tha pr code hamara ruk gaya hai yahi pr.
//        //ruk gaya hai hamara code or after all iteration complete hone ke baad good job bhi print nahi hua hai.
//
//        //toh hame pata hai ki exceptions aate hai code mein toh unko hm --> handle karenge through (Exceptional Handling).

        //process finished with exit code 1.
        // ans --> program will crash during run time errors.


      //  return a; //for nullpointer exception chalane ke liye tha ye.

    }


}

