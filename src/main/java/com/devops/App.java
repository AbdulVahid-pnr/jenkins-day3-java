package com.devops;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {

        System.out.println("Jenkins Day 3 Maven Project");
        System.out.println("Addition: " + add(10, 20));
        System.out.println("Subtraction: " + subtract(20, 10));
        System.out.println("Multiplication: " + multiply(5, 5));
        System.out.println("Division: " + divide(20, 5));
    }
}
