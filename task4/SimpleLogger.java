package ua.university.task4;

public class SimpleLogger {
    private final String name;

    SimpleLogger (String name) {
        this.name = name;
    }
    void log (String message) {
        System.out.println("[" + name + "] " + message);
    }
    void error (String message) {
        System.out.println("[" + name + "] " + message);
    }
    void warn (String message) {
        System.out.println("[" + name + "] " + message);
    }
}
