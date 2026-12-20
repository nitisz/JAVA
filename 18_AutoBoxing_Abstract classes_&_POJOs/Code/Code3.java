public class Code3 {
    public static void main(String[] args) {
        int x = 100;
        int y = 100;

        System.out.println(x == y); // true

        Integer a = 200;
        Integer b = 200;

        System.out.println(a == b); // false
        System.out.println(a.intValue() == b.intValue()); // true
        a.equals(b); // true
    }
}
    /*
     aisa kyu ho rha hai ?
     Integer a = 200; & Interger b = 200; -> ye non-primitive classes hai to inme values as a reference heap me store hoti hai, aur '==' reference values ko equal nhi dikhati.
     esliye yaha pr result false aa rha.

     Agr hum chahte hai ki result true aaye to humne unke value ko compare krna hoga naaki unke references(memory address) ko.
     like,
           a.intValue() == b.intValue()
           or,
           a.equals(b);

      Note: agr hum values ko -128 to +127 tak lete hai aur compare krte hai, to mostly chances hai ki output true aaye kyoki humari valuesOf() jo hai wo commonly used values (-128 to +127) ka object pahle se bana kar rkhta hai.

      Integer a = 100;
            |
            b = Integer.valuesOf(100)

      Integer b = 100;
            |
            b = Integer.valuesOf(100)

      ye dono same reference ko point krne lagenge.
      esliye hum abhi mordern java me Integer.valuesOf ka use hota hai kyoki ye jayde optimized hai.

      - aur ye sb jo humne samjha ki kaise Integer.valuesOf jyade optimized hai ese hi - cashing bolte hai
      - caching is a technique in which we temporarily store frequently used data

    */

