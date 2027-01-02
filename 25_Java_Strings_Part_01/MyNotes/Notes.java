/*

1. Strings

        Characters - 'A', 'a',.....1,2,3..0...
        String - sequence of characters.
               - array of characters.
                    char[] = ['a', 'b', 'c',.....]

               - non-primitive datatype.
               - it is a class.


2. String a class
        |
        java.lang.String

        class String {

            // something

        }

        Making object:
        String s = new String();'

        but hum to aisa banate --> String s = "Hello";
        to kya java humse kuchh chhupa rha hai kya ?

        jab humne int ka wrapper class Integer dekha tha:

            Integer i = 4;
                |
                new Integer(4); // old java ka tarika
                Integer.valueof(4); // new java ka tarika

        to jab hum (String s = "Hello";) --> aise likhte hai to yaha par bhi kahi na
        kahi new operator call hota hi hai jab bhi hum object banate hai.


3. String property

        1. Immutable class
        2. Non-primitive datatype

4. String declaration

        1. Using Literal - String s1 = "Hello";
        2. Using new operator - String s1 = new String("Hello);


5. String Pool


6. Golden Rule

        - only compile time constants go to string pool automatically.
        - runtime created string go to heap.

 */