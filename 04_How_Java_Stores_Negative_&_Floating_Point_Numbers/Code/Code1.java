public class Code1 {
    public static void main(String[] args) {
        // problem with floating numbers
        float f = 8.125f;
        float f2 = 0.7f;

        System.out.println(f); // 8.125
        System.out.println(f2); // 0.7

        System.out.printf("%.20f%n", f2); // 0.69999998807907100000 -> hume exactly 0.7 kyu nhi mil rha
    }
}
