package org.example;

public class MyMathUtils {

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    public static double triangleArea(int base, int height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны должны быть больше нуля");
        }
        return (base * height) / 2.0;
    }

    public static int calculate(int a, int b, char operation) {

        switch (operation) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':

                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль невозможно");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operation);
        }
    }

    public static int compare(int a, int b) {
        return Integer.compare(a, b);
    }
}