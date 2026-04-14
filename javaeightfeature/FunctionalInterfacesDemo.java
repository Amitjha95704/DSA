package javaeightfeature;

// // @FunctionalInterface
// interface Test {
//     void show();
//     default void display() {
//         System.out.println("Default method in functional interface");
//     }
// }

// @FunctionalInterface
// interface Add {
//     int sum(int a, int b);
// }

// @FunctionalInterface
// interface Predicate<T>{
//     boolean test(T a);
    
// }



// public class Lembda {
//     public static void main(String[] args) {
//         Test t = () -> System.out.println("Hello");
//         t.show();
//         t.display();

//         Add a = (y, z) -> { return y + z; };
//         System.out.println(a.sum(10, 20));

//         Predicate<Integer> p =  x -> x>10;
//         System.out.println(p.test(15));
//     }
// }


import java.util.function.*;

@FunctionalInterface
interface Test {
    void show();
}

public class FunctionalInterfacesDemo {

    public static void main(String[] args) {

        // ✅ 1. Custom Functional Interface
        Test t = () -> System.out.println("Hello from Test Interface");
        t.show();

        // ✅ 2. Predicate (returns boolean)
        Predicate<Integer> isGreater = x -> x > 10;
        System.out.println("Predicate: " + isGreater.test(15));

        // ✅ 3. Consumer (takes input, no return)
        Consumer<String> printName = name -> System.out.println("Consumer: " + name);
        printName.accept("Amit");

        // ✅ 4. Supplier (no input, returns value)
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println("Supplier: " + randomValue.get());

        // ✅ 5. Function (takes input, returns output)
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("Function: " + square.apply(5));

        // ✅ 6. BiFunction (2 inputs, 1 output)
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("BiFunction: " + add.apply(10, 20));

        // ✅ 7. BiPredicate (2 inputs, boolean output)
        BiPredicate<Integer, Integer> checkEqual = (a, b) -> a.equals(b);
        System.out.println("BiPredicate: " + checkEqual.test(5, 5));

        // ✅ 8. BiConsumer (2 inputs, no return)
        BiConsumer<String, Integer> printDetails =
                (name, age) -> System.out.println("BiConsumer: " + name + " " + age);
        printDetails.accept("Amit", 22);

        Supplier<Integer> otp = () -> (int)(Math.random() * 10000);

        System.out.println("OTP: " + otp.get());
    }
}