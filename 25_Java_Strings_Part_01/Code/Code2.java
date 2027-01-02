public class Code2 {
    public static void main(String[] args) {
        // literal
        String s1 = "Hello";
        String s2 = "Hello";

        System.out.println(s1 == s2); // true


        // using new operator
        String s3 = new String("Nitish");
        String s4 = new String("Nitish");

        System.out.println(s3 == s4); // false
    }
}
