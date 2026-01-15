/**
 * HelloJava.java
 * Task 1 - Java Environment Setup
 * Author: Sakshi Kulkarni
 */

public class HelloJava {

    public static void main(String[] args) {

        // Basic output
        System.out.println("Hello, Java Internship!");

        // Command line arguments
        if (args.length > 0) {
            System.out.println("Command line arguments:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + i + ": " + args[i]);
            }
        } else {
            System.out.println("No command line arguments provided.");
        }
    }
}
