/*

1. Nested Classes -> class ke ander class
    |
    1. Static Nested
    2. Inner Class
    3. Local Class
    4. Anonymous Class

    but ek class ke ander dusri class banane ka logic kya hai ?
    1. Logic Grouping
       - aisa ho skta hai ki ek class logically ek class ke ander hi aani chahiye, to usko bahar
         banane ka koi sense nhi hota.
    2. Better access to outer class
       - inner class outer class ke private member ko bhi access kr skti hai.


2. Static Nested Class - in code
    - Key Properties:
    1. Does not need an instance of Outer class.
    2. Class can be instantiated like a Normal class.
    3. Can access only static members of Outer class.
    4. Can access non-static members by having a reference of Outer class.
    5. It is just like a Normal class and can do anything an Outer class does.


3. Inner Class - Koi bhi class jo ek outer class ke ander ho.


 */