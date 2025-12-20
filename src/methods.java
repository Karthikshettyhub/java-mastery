/*
 * File Name: AllMethodsInOneFile.java
 *
 * This file demonstrates ALL important types of methods in Java:
 * 1. Instance methods
 * 2. Static methods
 * 3. Methods with parameters & return types
 * 4. Void methods
 * 5. Method overloading
 * 6. Method overriding
 * 7. Final method
 * 8. Abstract method
 * 9. Synchronized method
 * 10. Recursive method
 * 11. main() method
 *
 * NOTE:
 * - Only ONE public class is allowed per file
 * - Other classes are non-public
 */

public class methods {

    // 1. INSTANCE METHOD

    // Belongs to object, needs object to call
    void instanceMethod() {
        System.out.println("1. Instance method called");
    }

    // 2. STATIC METHOD

    // Belongs to class, no object needed
    static void staticMethod() {
        System.out.println("2. Static method called");
    }

    // 3. METHOD WITH PARAMETERS & RETURN TYPE

    int add(int a, int b) {
        return a + b;
    }

    // 4. VOID METHOD (NO RETURN)

    void printMessage(String name) {
        System.out.println("Hello, " + name);
    }


    // 5. RECURSIVE METHOD

    int factorial(int n) {
        if (n == 1)
            return 1;

        return n * factorial(n - 1);
    }


    // main() METHOD

    // Entry point of Java program
    public static void main(String[] args) {

        // Creating object for instance methods
        methods obj = new methods();

        obj.instanceMethod(); // instance method
        staticMethod();       // static method

        int sum = obj.add(10, 20);
        System.out.println("3. Sum = " + sum);

        obj.printMessage("Karthik");

        System.out.println("5. Factorial of 5 = " + obj.factorial(5));

        // METHOD OVERLOADING

        OverloadDemo od = new OverloadDemo();
        System.out.println("6. Overloading int: " + od.add(5, 5));
        System.out.println("6. Overloading double: " + od.add(5.5, 4.5));

        // METHOD OVERRIDING

        Parent p = new Child();
        p.show();

        // FINAL METHOD

        FinalMethodDemo fmd = new FinalMethodDemo();
        fmd.display();

        // ABSTRACT METHOD

        Animal a = new Dog();
        a.sound();

        // SYNCHRONIZED METHOD

        Table t = new Table();
        t.printTable(5);
    }
}

/*

 * METHOD OVERLOADING CLASS
 * Same method name, different parameters
 * Compile-time polymorphism
 */
class OverloadDemo {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

/*
 * METHOD OVERRIDING CLASSES
 * Runtime polymorphism
 */
class Parent {
    void show() {
        System.out.println("7. Parent show method");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("7. Child show method (Overridden)");
    }
}

/*
 * FINAL METHOD CLASS
 * Final methods cannot be overridden
 */
class FinalMethodDemo {

    final void display() {
        System.out.println("8. Final method called");
    }
}

/*
 * ABSTRACT METHOD CLASSES
 */
abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {
    void sound() {
        System.out.println("9. Dog barks");
    }
}

/*
 * SYNCHRONIZED METHOD CLASS
 * Used in multithreading for thread safety
 */
class Table {

    synchronized void printTable(int n) {
        System.out.println("10. Synchronized method output:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(n * i);
        }
    }
}

