import java.util.*;

public class dataTypes {

    public static void main(String[] args) {


        byte byteValue = 100;                 // 8-bit
        short shortValue = 10000;             // 16-bit
        int intValue = 100000;                // 32-bit
        long longValue = 10000000000L;        // 64-bit

        float floatValue = 10.5f;             // 32-bit decimal
        double doubleValue = 99.99;           // 64-bit decimal

        char charValue = 'A';                 // single character
        boolean booleanValue = true;           // true / false

        // String
        String name = "Java Mastery";

        // Array
        int[] numbers = {1, 2, 3, 4, 5};

        // Class Object
        Student student = new Student("Karthik", 21);

        // Interface reference
        Runnable task = new Task();

        // Collection Framework
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Spring Boot");

        Set<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");

        // Wrapper Classes
        Integer intWrapper = 100;
        Double doubleWrapper = 99.99;
        Character charWrapper = 'Z';
        Boolean boolWrapper = true;

        // Enum
        Day today = Day.MONDAY;


        System.out.println("Byte: " + byteValue);
        System.out.println("Short: " + shortValue);
        System.out.println("Int: " + intValue);
        System.out.println("Long: " + longValue);
        System.out.println("Float: " + floatValue);
        System.out.println("Double: " + doubleValue);
        System.out.println("Char: " + charValue);
        System.out.println("Boolean: " + booleanValue);

        System.out.println("String: " + name);
        System.out.println("Array element: " + numbers[0]);
        System.out.println("Student Name: " + student.name);
        System.out.println("Enum value: " + today);
        System.out.println("List: " + list);
        System.out.println("Set: " + set);
        System.out.println("Map: " + map);
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Task implements Runnable {
    public void run() {
        System.out.println("Task running...");
    }
}

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
