/*

1. Problem with floating numbers - in code1


2. How negative numbers are stored

        byte b = -42;
        Let us see ki -42 kaise store hota hai ?
        First we will see ki +42 kaise store hota hai.

        +42
        Binary of +42 = 00101010

        byte b = 42;
                  |
                00101010 -> in container b

        System.out.println(b); // 42

        Now negative number kaise store hota hai.
        byte b = -42; -> hume ese store krna hai
        Esko store krne ka java me jo tarika use karte hai, oose hum kahte hai 2's Complement.


3. 2's Complement

        byte b = -42;

        First ignore the minus(-) sign.

        Binary of 42   =    0 0 1 0 1 0 1 0
                            | | | | | | | |
        1's complement->    1 1 0 1 0 1 0 1
                          +               1
        2's complement->    1 1 0 1 0 1 1 0

        byte b = -42;
                   |
                 11010110
        System.out.println(b); // -42
        11010110 -> es binary number se java ko kaise pata chala ki ye number negative hai ?


4. MSB & LSB

                            1 1 0 1 0 1 1 0                  MSB - Most Significant Bit
                           /               \                 LSB - Least Significant Bit
                        MSB                 LSB

        Java ye dekhta hai ki binary number ki MSB kya hai.
        Agar 0 hai to number +ve hai.
        Agar 1 hai to number -ve hai.

        But ye bhi to ho skta hai ki kisi +ve number ka bhi MSB 1 ho, answer hai NO,
        aisa kabhi nhi ho skta.

        byte = 0  1  1  1  1  1  1  1       Range of byte - -128 to +127
               |  |  |  |  |  |  |  |
             128  64 32 16 8  4  2  1

        Maximum positive value hum 127 store kar skte hai. Mtlb humare sare positive me MSB 0 hi
        rahegi.
        Agr ab hume koi bhi negative number represent karna hai jaise -128 to -1 tak ki.
        To mai kya krta tha mai sign ignore krta tha aur uska binary nikalta tha.
        Jaise agr hume -127 ka nikalna ho.

        127 -> 0  1  1  1  1  1  1  1
               |  |  |  |  |  |  |  |
               1  0  0  0  0  0  0  0  -> 1's complement
            +                       1
               1  0  0  0  0  0  0  1  -> 2's complement

        1 add krne se sign me koi fark nhi padega, but ek case padega 0 ke case me.


5. Case of 0's

        byte b = 0; -> 0 0 0 0 0 0 0 0
        But what if someone write -0;
        byte b = -0; -> -0 to maths me invalid hai, means -0 ka mtlb bhi 0 hi hona chahiye mtlb 0 ka ek hi case hona chahiye.

        Java dekhaga ki -0 hai to wo pahle 1's complement nikalega

        0 - 0  0  0  0  0  0  0  0
            |  |  |  |  |  |  |  |
            1  1  1  1  1  1  1  1 -> 1's complement
                                 1
        1   0  0  0  0  0  0  0  1 -> 2's complement
        |
 ignore this

        Kyuki last bit 0 hai to -0 bhi as 0 hi consider hoga.
        (-0 = 0) -> kyuki ye case aa paye taaki humara jo -0 hai usko hum invalidate kar paye, aur 0 ki ek hi condtion ho,
                  agr koi -0 bhi likh de to wo 0 hi consider ho, esliye humne numbers ko 2's complement ke form me negative
                  number express kiya.


6. How floating point numbers are stored

        flaot f = 8.125f;

                _|________|_______________________  -> 32 bits
           (1bit)  (8bits)        (23bits)
             |        |              |
            sign  exponent        mantisaa
            bit

        float f = 8.125f;
                 /     \
             1000      001

        Step 1. Find binary of above number
                8.125 = 1000.001

        Step 2. Make it in the form of-
                (1.xx)*2^exp

                -> 1.000001 * 2^3  (yaha par jo xx wala part hai wo mantissa hai)

        Step 3. Add Bias to the exponent
                For floar, bias = 127
                -> 3 + 127 = 130
                -> 10000010 (binary of 130)
                -> exp = 10000010

        Step 4. Place value in memory
                -Kyuki 8.125 ek +ve number hai to
                 sign bit 0 hoga.
                -exp = 10000010
                -mantissa = 000001


            0  10000010  00000100000000000000000
           /        |       |
          sign     exp     mantissa
          bit


7. How java retrive the floating point number

        System.out.println(f);

            (-1)^sign * (1 + mantissa) * 2^exp-bias
        ->  (-1)^0    * (1 + 2^-6)     * 2^3
        ->  1         * (1 + 2^-6)     * 8
        ->  1         * 1.015625       * 8   (after calculation)

        ->  8.125     (after calculation)


8. Non-exact Conversion

        float f = 0.7f;
                 /   \
                0     10110 0110 0110...

        Step 1. Find binary of above number
                0.7 = 0.10110 0110 0110...

        Step 2. Make it in the form of-
                (1.xx)*2^exp

                -> 1.0110 0110 0110... * 2^-1

        Step 3. Add Bias to the exponent
                For float, bias = 127
                -> -1 + 127 = 126
                -> 01111110 (binary of 126)
                -> exp = 01111110

        Step 4. Place value in memory
                -Kyuki 0.7 ek +ve number hai to
                 sign bit 0 hoga.
                -exp = 1111110
                -mantissa = 000001

            0  01111110  0110 0110 0110 0110 0110 011
           /        |        |
          sign     exp     mantissa
          bit

        Retrive:
        System.out.println(f);

              (-1)^sign * (1 + mantissa) * 2^exp-bias
         ->   (-1)^0    * (1 + ________) * 2^126-127
         ->   1         * (1 + ________) * 1/2
         ->   1         * (1 + 1/2^2 +   * 1/2
                             1/2^3 +
                             1/2^6 +
                             1/2^7 +
                             1/2^10 +
                             1/2^11 +
                             1/2^14 +
                             1/2^15 +
                             1/2^18 +
                             1/2^19 +
                             1/2^22 +
                             1/2^23 )

         ->  1.39999997615814208984375/2
         ->  0.69999998807907100000 close to 0.7


9. Bias

        Why bias = 127 ?

                _|________|_______________________  -> 32 bits
           (1bit)  (8bits)        (23bits)
             |        |              |
            sign  exponent        mantisaa
            bit

        32 bits - IEEE : Ye jo 32 bit format hai flaoting number ko store krne ka,
                         ye hai IEEE standard ke hisab se.

                         Ab IEEE ye kahta hai, agar hume negative number store karna hai,
                         jaise 0.7 ki case me exp = 2^-1 aa gya tha, to ye kahta ki agr
                         koi bhi number -ve aa jaye to mai oose store oose nhi krna chahta,
                         hume oose +ve banana hoga, to esliye hume oosme +127 ka bias add
                         krna hoga taaki wo number +ve ban jaye

                         But why 127 ?
                         exp = 8 bits : (2^8 - 1) -> ( 0 - 255 tak esme store kr skta hu)
                                                         |
                                                     To mai ye chahta hu ki mai eska
                                                     centre le lu jo ki hai 127, aur esko
                                                     as a bias use karu.


10. Expressing double in memory

               _|___________|____________________________________________________  -> 64 bits
           (1bit)  (11bits)                        (52bits)
             |        |                               |
            sign  exponent                         mantisaa
            bit

            Same process as float.


 */