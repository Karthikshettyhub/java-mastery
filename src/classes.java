public class classes {

    public static void main(String[] args) {

        // 2. CellPhone
        CellPhone phone = new CellPhone();
        phone.ring();
        phone.vibrate();
        phone.callFriend();

        System.out.println();

        // 3. Square
        Square square = new Square();
        square.setSide(5);
        System.out.println("Square Area: " + square.area());
        System.out.println("Square Perimeter: " + square.perimeter());

        System.out.println();

        // 4. Rectangle
        Rectangle rectangle = new Rectangle();
        rectangle.setDimensions(10, 5);
        System.out.println("Rectangle Area: " + rectangle.area());
        System.out.println("Rectangle Perimeter: " + rectangle.perimeter());

        System.out.println();

        // 5. TommyVercetti
        TommyVercetti tommy = new TommyVercetti();
        tommy.hit();
        tommy.run();
        tommy.fire();

        System.out.println();

        // 6. Circle
        Circle circle = new Circle();
        circle.setRadius(7);
        System.out.println("Circle Area: " + circle.area());
        System.out.println("Circle Circumference: " + circle.circumference());

        System.out.println();

        // SalaryMan (Classic OOP Question)
        SalaryMan emp = new SalaryMan();
        emp.setName("Karthik");
        emp.setSalary(50000);

        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());
        System.out.println("Salary After Increment: " + emp.incrementSalary(10));
    }
}

/* ---------------- CellPhone ---------------- */
class CellPhone {

    void ring() {
        System.out.println("Ringing...");
    }

    void vibrate() {
        System.out.println("Vibrating...");
    }

    void callFriend() {
        System.out.println("Calling a friend...");
    }
}

/* ---------------- Square ---------------- */
class Square {

    int side;

    void setSide(int side) {
        this.side = side;
    }

    int area() {
        return side * side;
    }

    int perimeter() {
        return 4 * side;
    }
}

/* ---------------- Rectangle ---------------- */
class Rectangle {

    int length;
    int breadth;

    void setDimensions(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }

    int perimeter() {
        return 2 * (length + breadth);
    }
}

/* ---------------- TommyVercetti ---------------- */
class TommyVercetti {

    void hit() {
        System.out.println("Hitting the enemy");
    }

    void run() {
        System.out.println("Running fast");
    }

    void fire() {
        System.out.println("Firing the gun");
    }
}

/* ---------------- Circle ---------------- */
class Circle {

    double radius;

    void setRadius(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}

/* ---------------- SalaryMan (Classic OOP) ---------------- */
class SalaryMan {

    private String name;
    private double salary;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void setSalary(double salary) {
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }

    double incrementSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
        return salary;
    }
}
