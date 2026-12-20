public class Code2 {
    public static void main(String[] args) {
        // Autoboxing
        int x = 10;
        Integer y = x; // autoboxing ho rhi hai

        System.out.println(x);
        System.out.println(y); // unboxing ho rhi hai

        // Unboxing
        Integer a = Integer.valueOf(20);
        int b = a;

        System.out.println(a);
        System.out.println(b);

    }

}

// Autoboxing and Unboxing kab kab hoti hai ?
// 1. Assignments statement me
// 2. Method calls me
// 3. Arithmetic operations me