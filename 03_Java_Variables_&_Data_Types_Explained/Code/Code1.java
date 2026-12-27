public class Code1 {
    public static void main(String[] args) {
        // integers -> byte, short, int, long
        // binary(2), octal(8), hexadecimal(16) number system
        byte b = 5; // decimal
//        byte b = 0b101; // binary
//        byte b = 07; // 0 - 7 --> octal
//        byte b = 0X5; // hexadecimal -> (0 - 15) -->  0-9, A,B,C,D,E,F
//        byte b = 0XF; // 15
        short s = 111;
        int i = 4939;
        long l = 123456789;
//        long l = 12_34_56_789; --> we can put underscore to make it readable and we can do the same in float & double

        // real numbers
        float f = 10.64f; // single precision
//        double d = 24.533298; // double precision --> standard way
        double d = 6.022e23; // 6.022 * 10^23 --> scientific way

        // characters
        char c = 'a'; // --> integer --> binary --> store

        // boolean
        boolean bool = false;

        System.out.println("Integer values --> " + b + ", " + s + ", " + i +  ", " + l );
        System.out.println("Floating values --> " + f + ", " + d);
        System.out.println("Character value --> " + c );
        System.out.println("Boolean value --> " + bool );

    }
}
