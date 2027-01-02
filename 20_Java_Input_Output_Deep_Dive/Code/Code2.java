import java.io.IOException;

public class Code2 {
    public static void main(String[] args) throws IOException {
        int x = System.in.read(); // read() - it read one byte at a time

        System.out.println(x); // 65
        System.out.println((char)x); // A
    }
}

// A --> 65 --> binary form of 65