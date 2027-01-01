/*

1. Type Conversion -converting one data type into another data type.
        |
        1. Implicit - jo type conversion java khud se kar de.
        2. Explicit - jo type coversion java na kare, hume karne pade.


2. Rules of type conversion

        * Implicit Conversion - widening conversion
        Destination data type should be wider than source data type.
        byte b = 12;
        int i;
        i = b;
        System.out.println(i); // 12

        * Explicit Coversion - narrowing conversion
        Manually covert krna pdta hai, by the use of casting.
        int i = 300;
        byte b;
        b = i; // wrong -  here we got a compiler error

        b = (byte)i; // correct - casting
        System.out.println(b); // 44  - truncate ho jayega aur answer 44 aa jayega

        Note: b = 300 % (Range of byte),          Range of byte = -128 to 127
                = 300 %  256                                    = 256 character
                                                               = a^8


3. Truncating conversion

        float f = 16.25f;
        int i;
        i = f; // wrong

        i = (int)f;
        System.out.println(i); // 16 - decimal part truncate.


4. Automatic Type Promotion

        byte a = 50;
        byte b = 40;
        byte b = 100;

        int i = (a * b) / c;
                   |
                yaha par ye calculation automaticcally int me convert ho jayega

        byte b = 50;
        b = b * 2; // error - wrong (yaha par calculation hokr ek int bnega jo ki
              |               automatically ek byte me nhi store ho skta.
              |
             50*2 = 100 (int)

        b = (byte) b * 2; // correctc (casting)


4. Rule of Type Promotion

        1. byte, short and char values are promoted to int.
        2. If one operand is long, the whole expression will become long.
        3. If one operand is float, entire expression will become float.
        4. If one operand is double, result is double.


 */
