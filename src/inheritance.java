// Demonstrates constructors in inheritance in Java
// Base -> Derived -> SubDerived
// Shows constructor execution order and super() usage

class Base {

    int baseValue;

    Base() {
        baseValue = 10;
        System.out.println("Base no-arg constructor executed");
    }

    Base(int value) {
        baseValue = value;
        System.out.println("Base parameterized constructor executed");
    }
}

class Derived extends Base {

    int derivedValue;

    Derived() {
        // super() is implicitly called
        derivedValue = 20;
        System.out.println("Derived no-arg constructor executed");
    }

    Derived(int baseValue, int derivedValue) {
        super(baseValue);
        this.derivedValue = derivedValue;
        System.out.println("Derived parameterized constructor executed");
    }
}

class SubDerived extends Derived {

    int subDerivedValue;

    SubDerived(int baseValue, int derivedValue, int subDerivedValue) {
        super(baseValue, derivedValue);
        this.subDerivedValue = subDerivedValue;
        System.out.println("SubDerived constructor executed");
    }

    void displayValues() {
        System.out.println("Base Value: " + baseValue);
        System.out.println("Derived Value: " + derivedValue);
        System.out.println("SubDerived Value: " + subDerivedValue);
    }
}

public class inheritance {

    public static void main(String[] args) {

        SubDerived obj = new SubDerived(100, 200, 300);
        obj.displayValues();
    }
}

/*
EXPECTED OUTPUT:

Base parameterized constructor executed
Derived parameterized constructor executed
SubDerived constructor executed
Base Value: 100
Derived Value: 200
SubDerived Value: 300
*/
