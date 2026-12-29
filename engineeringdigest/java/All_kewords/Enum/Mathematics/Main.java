package com.engineeringdigest.java.All_kewords.Enum.Mathematics;

public class Main {
    public static void main(String[] args){
        int a = 10;
        int b = 11;

        //pre-defined maths class methods in java.lang package in java are as follows :-

        //1).using Math.max(a,b) method:-
        int max = Math.max(a, b);
        System.out.println(max);

        //2).using Math.min(a,b) method :-
        int min = Math.min(a, b);
        System.out.println(min);

        //3).using Math.abs(c) absolute method :-
        int c = -11;
        int abs = Math.abs(c); //abs --> absolute value.
        System.out.println(abs);

        //4).using Math.ceil(d) ceiling method :-
        double d = 1.52;  //ceil and floor. // 1.12 and 1.52.
        double ceil = Math.ceil(d); // 2.0 <-- ceil --> smallest integer greater than d.
        System.out.println(ceil);

        //5).using Math.floor(d) floor method :-
        System.out.println(Math.floor(d)); //1 <-- floor --> smallest close integer less than d.

        //6).using Math.round(d) rounding-off method :-
        System.out.println(Math.round(d)); //comes from rounding off --> round --> 1.0

        //7).using Math.sqrt() square root of a number method :-
        int e = 144; //144 --> 12.
        int f = 169; //169 --> 13.
        System.out.println(Math.sqrt(e) + " & " + Math.sqrt(f));

        //8).using Math.pow() power of a number method :-
        System.out.println(Math.pow(2,4)); // means power of 2 to 4.--> 2^4 --> 2*2*2*2 --> 16.

        //9).using Math.log base e(f) logarithmic method :-
        System.out.println(Math.log(f) + " & " + Math.log(e));
        System.out.println(Math.log(10));
        System.out.println(Math.log10(10));

        //10).using Trigonometric functions also method :-
        double x = 3*Math.PI/2;
        double z = Math.PI/2;
        System.out.println(Math.sin(x) +" & "+ Math.sin(z));

        double y = Math.PI/4;
        double w = Math.PI/2;
        System.out.println(Math.cos(y) +" & "+ Math.cos(w));

        //11).using Math.PI --> for pi ==> 3.1415 value --> 22/7 method :-
        System.out.println(1 + Math.PI);

        //12).using Math.random() random values dega method :-
        //it gives output values between 0.0 to 1.0 excluding.
        System.out.println(Math.random()); //0.5--> 0.0082 --> kuch na kuch value change hoti rahegi har baar run karnr pr.
        System.out.println((int)(Math.random() * 10));// case1).(minimum --> 0 )//int--> 0.5 * 10 --> 0 * 10 --> 0.  //case2). (maximum --> 0.9 )// int--> 0.99*10 --> 0 * 10 --> 0.
        System.out.println((int)(Math.random() * 11)); // case only one (maximum --> 0.99) // int --> 0.99 * 11 --> int --> 9.9--> 10. //case 2). (minimum --> 0 )// int --> 0.5 * 11 --> 0 * 11 --> 0.

        //13).using Math.toradians to math.todegrees and vice-versa method :-
        // any other requirement used these methods of Math.class --> java.lang package.

        //14). using Math.nextAfter() method :-
        System.out.println(Math.nextAfter(1,0));// 1 to 0 --> nearest value --> 0.999994.
        System.out.println(Math.nextAfter(1,2)); // 1 to 2 --> nearest value --> 1.000001.

    }
    //java --> java.lang package ke under ek math class hai.
    //vo ye kaam hamare liye kar degi.
//    private int max(int a, int b){ //iski koi jarurat nahi hai kyuki math class hai java.lang package ke under.
//        if(a > b) {
//            System.out.println("a is greater than b.");
//            return a;
//        }
//        return b;
//    }

}
