public class Code3 {
    public static void main(String[] args) {
        A a = new B();
        // a.fun();
        System.out.println(a.x);

    
    }
    
}


//Static -  they belong to class and not objects
//private methods cannot be overriden
//final method cannot be overriden

//final --> class ?? - you cannot create child of that class


// class A {
//     static void fun() {
//         System.out.println("Heloo");
//     }

//     private void fun2() {
//         System.out.println("looo");
//     }
//     final void fun3() {
//         System.out.println("mweee");
//     }
// }

// class B extends A {
//     static void fun() {
//         System.out.println("Heyy");
//     }
//     private void fun2() {
//         System.out.println("leee");
//     }
    // final void fun3() {
    //     System.out.println("seeee");
    // }
    
// 



//fields/variable they cannot be polymorphic

class A {
    
    int x = 10;

}

class B extends A {

    int x = 20;
    
}