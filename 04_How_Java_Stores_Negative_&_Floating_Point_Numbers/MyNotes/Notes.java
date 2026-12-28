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


 */