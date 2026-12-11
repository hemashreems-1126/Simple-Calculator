package com.calculator;

public class CalculatorApp {

    public static void main(String[] args) {
        calci calc = new calci();
        System.out.println("Second-Assessment Calculator");
        System.out.println("10 + 5 = " + calc.add(10, 5));
        System.out.println("10 - 5 = " + calc.subtract(10, 5));
        System.out.println("10 * 5 = " + calc.multiply(10, 5));
        System.out.println("10 / 5 = " + calc.divide(10, 5));
    }
}