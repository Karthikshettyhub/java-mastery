import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfacesDemo {

    public static void main(String[] args) {
        // 1. Predicate<T>: Evaluates a condition and returns a boolean
        Predicate<String> isLongWord = s -> s.length() > 5;
        System.out.println("Is 'Mastery' a long word? " + isLongWord.test("Mastery"));

        // 2. Consumer<T>: Performs an operation on a single input argument
        Consumer<String> printer = message -> System.out.println("Log: " + message);
        printer.accept("Application started successfully.");

        // 3. Function<T, R>: Takes one argument and produces a result
        Function<String, Integer> stringLength = s -> s.length();
        Integer length = stringLength.apply("Java Programming");
        System.out.println("Length of 'Java Programming': " + length);

        // 4. Supplier<T>: Takes no arguments and returns a result
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println("Random Supplier Value: " + randomValue.get());

        // Practical example: Combining Predicate and Consumer with Collections
        List<String> names = Arrays.asList("Java", "Python", "JavaScript", "C++");
        
        System.out.println("\nLanguages with more than 3 characters:");
        processElements(names, name -> name.length() > 3, name -> System.out.println("- " + name));
    }

    // Helper method demonstrating higher-order function pattern
    public static <T> void processElements(List<T> list, Predicate<T> predicate, Consumer<T> consumer) {
        for (T item : list) {
            if (predicate.test(item)) {
                consumer.accept(item);
            }
        }
    }
}
