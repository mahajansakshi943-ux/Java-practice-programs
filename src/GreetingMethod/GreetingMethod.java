package GreetingMethod;

public class GreetingMethod {
    static void greet(String name) {
    System.out.println("Hello, " + name + "! Welcome to Java Session 4.");
}

    public static void main(String[] args) {
        String[] students = {"Aarav", "Priya", "Rohan"};

        for (String student : students) {
            greet(student);
        }
    }
}

