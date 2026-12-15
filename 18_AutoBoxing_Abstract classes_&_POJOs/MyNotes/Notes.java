/*

1. Why one public class per file ?
   Why name of that public class should be same as filename ?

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
                          Cashing ka use krta hai ese optimize krne ke liye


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
            //return value;
        }

    }












 */