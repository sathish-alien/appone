package com.example01.appone.basics;

public class MethodsDemo {
    public static void main(String[] args) {

        int sum = add(10, 20);
        System.out.println("Sum: " + sum);
        int sum1 = add(99, 101);
        System.out.println("sum1: " + sum1);

        String message = greet("Sathish");
        System.out.println(message);
    }

    // Method 1: returns int
    public static int add(int a, int b) {
        return a + b;
    }

    // Method 2: returns String
    public static String greet(String name) {
        return "Hello " + name;
    }
}
