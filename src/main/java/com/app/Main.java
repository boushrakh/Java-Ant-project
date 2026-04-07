package com.app;

public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Addition : " + calc.add(5, 3));
        System.out.println("Soustraction : " + calc.subtract(5, 3));
        System.out.println("Multiplication : " + calc.multiply(5, 3));
        System.out.println("Division : " + calc.divide(6, 2));
    }
}