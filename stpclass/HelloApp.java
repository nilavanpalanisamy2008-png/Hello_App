/**
 * HelloApp.java - A simple Java application that displays Hello World
 * and a personalized greeting using command-line arguments.
 */
public class HelloApp {
    public static void main(String[] args) {

        // UC 1: Display Hello World
        System.out.println("Hello World");

        // UC 2: Check if name is provided
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            System.out.println("No name provided.");
        }
    }
}