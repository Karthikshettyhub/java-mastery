public class Logger {

    // 1. volatile ensures visibility of changes across threads
    private static volatile Logger instance;

    // 2. private constructor prevents external object creation
    private Logger() {
        System.out.println("Logger Initialized");
    }

    // 3. global access point (thread-safe with double-checked locking)
    public static Logger getInstance() {

        // First check (fast path)
        if (instance == null) {

            // Locking only happens when instance is null
            synchronized (Logger.class) {

                // Second check (ensures only one instance is created)
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }

        return instance;
    }

    // Example log method
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
