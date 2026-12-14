package com.calculator;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Addition (5 + 3): " + calculator.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calculator.subtract(5, 3));
    }
}