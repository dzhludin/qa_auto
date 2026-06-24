package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyMathUtilsTest {

    @Test
    void testFactorial() {

        assertEquals(1, MyMathUtils.factorial(0), "Факториал 0 должен быть 1");
        assertEquals(1, MyMathUtils.factorial(1), "Факториал 1 должен быть 1");
        assertEquals(120, MyMathUtils.factorial(5), "Факториал 5 должен быть 120");

        assertThrows(IllegalArgumentException.class, () -> MyMathUtils.factorial(-5));
    }

    @Test
    void testTriangleArea() {
        assertEquals(10.0, MyMathUtils.triangleArea(5, 4));
        assertEquals(0.5, MyMathUtils.triangleArea(1, 1));

        assertThrows(IllegalArgumentException.class, () -> MyMathUtils.triangleArea(-1, 5));
    }

    @Test
    void testCalculate() {

        assertEquals(10, MyMathUtils.calculate(7, 3, '+'), "7 + 3 должно быть 10");
        assertEquals(4, MyMathUtils.calculate(7, 3, '-'), "7 - 3 должно быть 4");
        assertEquals(21, MyMathUtils.calculate(7, 3, '*'), "7 * 3 должно быть 21");
        assertEquals(2, MyMathUtils.calculate(6, 3, '/'), "6 / 3 (нацело) должно быть 2");

        assertThrows(ArithmeticException.class, () -> MyMathUtils.calculate(7, 0, '/'));
        assertThrows(IllegalArgumentException.class, () -> MyMathUtils.calculate(7, 7, '?'));
    }

    @Test
    void testCompare() {
        assertEquals(1, MyMathUtils.compare(7, 3), "Если первое число больше, результат должен быть 1");
        assertEquals(-1, MyMathUtils.compare(3, 7), "Если первое число меньше, результат должен быть -1");
        assertEquals(0, MyMathUtils.compare(7, 7), "Если числа равны, результат должен быть 0");
    }
}