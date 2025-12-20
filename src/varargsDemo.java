/**
 * Demonstrates variable arguments (varargs) in Java.
 * Varargs allow a method to accept zero or more arguments
 * of the same type. Internally, varargs are treated as arrays.
 */
public class varargsDemo {

    /**
     * Prints any number of integers.
     *
     * @param numbers variable number of int values
     */
    static void printNumbers(int... numbers) {
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    /**
     * Returns the sum of given integers.
     *
     * @param values variable number of int values
     * @return sum of all values
     */
    static int sum(int... values) {
        int total = 0;
        for (int v : values) {
            total += v;
        }
        return total;
    }

    /**
     * Demonstrates varargs with a fixed parameter.
     * Varargs must always be the last parameter.
     *
     * @param title message to display before values
     * @param data  variable number of int values
     */
    static void display(String title, int... data) {
        System.out.println(title);
        for (int d : data) {
            System.out.print(d + " ");
        }
        System.out.println();
    }

    /**
     * Entry point of the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        printNumbers(10, 20, 30);
        printNumbers(100);
        printNumbers();

        System.out.println("Sum = " + sum(1, 2, 3, 4, 5));

        display("Values:", 5, 10, 15, 20);
    }
}
