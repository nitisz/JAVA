public class Code2 {
    public static void main(String[] args) {
        // Inner class

        Outer2 outer2 = new Outer2();

        // Outer2.Inner2 inner2 = new Outer2.Inner2(); -> incorrect

        // Outer2.Inner2 inner2 = outer2.new Inner2();
        Outer2.Inner2 inner2 = new Outer2().new Inner2();
    }
}

class Outer2 {

    class Inner2 {
        void fun() {
            System.out.println("heloooo");
        }

    }
}