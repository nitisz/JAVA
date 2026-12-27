/*

1. Variables in Java

    Hum program karte hai kuch krne ke liye. Jaise kuch calculations perform krna chahte hai.
    Suppose, hum ek calculator banana chahte hai jo do numbers ko add kare.

    ..... + ..... = output  -> yaha par humne do number input lena pdega aur oose memory me store kawane pdega

    Jab hum kisi chij ko memory me store krwate hai, oos case me memory ki location ko ek variable kahte hai.

            2  +  3  =  5;
            |     |
            x     y  -> consider x and y as a container in which we store 2 and 3 respectively.

    But in programming we don't use the name of variable like x and y. We always give a descriptive name.
    Like,
            firstNum --> 2
            secondNum --> 3

            firstNum = 4; -> value stored in the variable in known as Literal.
                |
            Identifier -> we call it identifier


2. Black box model of learning]

    Jab bhi hum ek programming language samjhte hai, for abhi ke liye java. To oosme bahot saare sytax
    starting me ho skta hai samajh na aaye ki wo kyu likha hai, kyuki hume uske ander jana pdega aur samjhna
    pdega ki wo kyu use hoti, par abhi wo samajh nhi aayega.
    Programming langauge ko samjhna kabhi bhi linear nhi hota, kuch chije Black box ki tarah maan ki chalni
    padti hai.
    Black box mtlb mai kuch input deta aur kuch output milta hai, mujhe nhi ander kaam kaise hota.

    To abhi ke liye hum jab java samjhenge to usme kuch kuch aisa code likha hoga jo hume samjh nhi aaeyga,
    to oose ignore krna hai, aur jo part hume samjhna hai uspr focus krna hai.

    public class Code {
        public static void main(String[] args) {

            // abhi yaha bich me jo likha hoga sirf uspr focus krna hai.

        }
    }


3. Data Types in Java

    Data kis tarah ka hai.
    Hum variable mein kis tarah ka data store krna, jaise integer hai, float hai...wo hume java ko pahle hi
    batana pdta hai.

            ...... firstNum = 10;
               |
            Datatypes

                                            Datatypes
                                           /         \
                                  Primitive            Non-Primitive -> we will study this later.
                                  -Integer
                                    (byte, short, int, long)
                                  -Real numbers
                                    (float, double)
                                  -Character
                                    (char)
                                  -Boolean
                                    (boolean)


    1. INTEGER

            .................firstNum = 10;
           /    |      |     \
       byte   short   int    long
       ------------------------->


    Ab ye 4 alg alg datatype kyu ?
    - bcoz en sab ki range alg alg hai, range ka mtlb hum kitna bada number store karna chahte hai.

    * Representing Binaries - Learn

    * Range of Integer

        Datatype	 Size	           Range
          byte	    1 byte	        -128 to 127
          short  	2 bytes	        -32,768 to 32,767
          int	    4 bytes       	-2,147,483,648 to 2,147,483,647
          long	    8 bytes	        -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807


        - Every number is signed in java.


    2. REAL NUMBER
               |
            Floating point number          ->    ........num = 5.23;
                /           \                       |
             float         double              float or double

     * Range:

        Datatype	 Size	           Range
         float	    4 bytes	       ±1.4 × 10⁻⁴⁵ to ±3.4028235 × 10³⁸
         double	    8 bytes	       ±4.9 × 10⁻³²⁴ to ±1.7976931348623157 × 10³⁰⁸


    3. CHARACTER
            |
           char -> unicode

           --> ASCII = a - z
                       A - Z
                       0 - 9
                       : ; ' ! ...

        ..... alphabet = 'a'; -> value in single quote
          |
         char

        'a' ---> 65

        Java ---> unicodes (every character in the world has a unicode)
        char -> 16 byte


    4. BOOLEAN
          |
         boolean                ........ b = false;
         /     \                    |
     true       false             boolean


4. Declaration & Definition

        int x = 5; -> declaring and defining at the same time.

        int x; -> declaration
        x = 4; -> definition


5. Keywords
    - Keyword Java ka ek reserved word hota hai jiska meaning pehle se Java compiler ko pata hota hai.

    -Java keywords:
     abstract, assert, boolean, break, byte, case, catch, char, class, const, continue, default, do,
     double, else, enum, extends, final, finally, float, for, goto, if, implements, import, instanceof,
     int, interface, long, native, new, package, private, protected, public, return, short, static,
     strictfp, super, switch, synchronized, this, throw, throws, transient, try, void, volatile,
     while, _, exports, module, open, opens, provides, requires, to, transitive, uses, with, var, yield,
     record, sealed, permits, non-sealed, when

    -Reserverd literals: not keywords
     true, false, null

 */

