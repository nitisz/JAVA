public class Code1 {
    public static void main(String[] args) {
        Outer outer = new Outer();

        Outer.Inner inner = new Outer.Inner(outer);
        inner.fun();
    }
}

// static nested class
class Outer {

    static int x = 2;
    int y;

    static class Inner {
        // class staic hai to ese access krne ke liye outer class class ka oject banane ki jarurat nhi hai
        // and kyoki ye static hai to ye class Outer class ke non-static member ko access nhi kr skti...kyuki static member outer ke object ke sath link hoga (static member ko outer ka object banakar access krte).
        // but koi tarika nhi hai kya ? koi to tarika hona chahiye non-static ko access krne ki -> nicche code me kiya hai

        Outer outer;

        Inner(Outer outer) {
            this.outer = outer;
        }

        void fun() {
            System.out.println("heyeyey");
            System.out.println(outer.y);
        }

    class BankAccount {

            private static class InterestCalculator {
                static double calculateYearly(double principal, double rate) {
                    return principal * rate;
                }
            }

            public double computeInterest(double principal) {
                return InterestCalculator.calculateYearly(principal, 0.09);
            }

    }

    }
}

/*

 Use cases of static nested class:
 1. As helper class for any outer class.
 2. Builder Design pattern.
 3. If you want to have a static methods inside a nested class.

 */
