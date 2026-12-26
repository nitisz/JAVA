/*

1. Why one public class per file ?

    Ans - First thing is that ki main() method static kyu hota hai, wo esliye ki JVM ko main method
          run krne ke liye uska object na banana pade.
          Now, the question is ki ek file me sirf ek hi public class kyu hoti hai, wo esliye taaki
          JVM us class ko access kar paaye jis class me main method hai, aur kai sari public class
          hone par JVM confuse hoga, ki main() kis class me hai.
          That is why java me sirf ek public class ek file me hoti hai.

   Why name of that public class should be same as filename ?
    Ans - wo esliye ki taaki JVM ke liye ke liye simple rhe class ko load krna. Agr file ka name same
          class ka name hoga to JVM classname.java krne simple class load kr skta hai.

    JVM --> Demo.java --> Demo.main()



2. Wrapper classes

                                               Datatypes
                                              /         \
                                      Primitives         Non-primitives
                                        int       ---->     Integer
                                        long      ---->     Long
                                        short     ---->     Short
                                        float     ---->     Float
                                        double    ---->     Double
                                        char      ---->     Character
                                        boolean   ---->     Boolean

    Why wrapper class exist ?
    Ans - bahot saari java me aisi chije hai jaise collection framework, wo sirf classes se deal krti hai.
        - kyoki java ek oops lang hai, to java ko chahiye ki har primitive ke ek substituable non-primitive
          class honi chahiye.
        - kyoki classes hume bahot saari chije provide krti hai, jaise usme value daal, usme method define
          kr skte hai, etc.

    If wrapper are there then why primitives are still exist ?
    Ans - 1. because of legacy
          2. primitive fast hote hai


3. Autoboxing & Unboxing

    Autoboxing
       |
      int -> Integer

      int x = 10;
      Integer y = x; // Autoboxing
            |
           Integer y = new Integer(x);  // pahle ke java me internally aise hi hota tha
           Integer y = Integer.valueOf(x); // abhi ke mordern java me internally aise hota hai
                               |
                          ye jayde optimized hai

    Conceptual view of Integer class:
    class Integer {
        int value;
        // constructor

        static Integer valueOf(int x) {

        }

    }



    Unboxing
       |
    Integer x = 10;
    int y = x;  // Unboxing
        |
       int y = x.intValue();


    Conceptual view of Integer class:
    class Integer {
        int value;
        // constructors

        static integer valueOf(int x) {
            //something
        }

        intvalue() {
            return this.value;
        }

    }


    Autoboxing and Unboxing kab hoti hai ?
      1. Assignments statement me
      2. Method calls me
      3. Arithmetic operations me



4. NullPointerException

    Interger x = null; // aisa hum kar skte hai kyoki class null bhi store kar skti hai
    int y = x; // yaha par hum null ko primitive me store krne ki kosish kr rhe hai

    abhi to koi error nhi aayega but jab code ko run krenge ko ek NullPointerException error ayega
    ki primitive value me null nhi store ho skta to hume dhyan rakhna pdega ki kabhi bhi hum null
    store krne ki try na kare.

    System.out.println(y); // NullPointerException error


5. '==' operator vs equals() - in code3


6. Caching inside Integer class - in code3


7. POJO Classes
    |
    Plain Old Java Object - Hardcore buisness logic na likha ho.
    - getter/setter
    - constructor
    - variable
    - builder
    - thoda bahut buisness logic

    class Sample {
        int x;
        String y;
        Sample(int x, String y){

        }
        int getx() {
            return x;
        }
        void setx() {

        }
    }


                   P O J O
                 /         \
     Anemic model           Rich domaim model
     -getter/setter         - buisness logic
     -constructor
     -fields


 */

