package org.example;

import org.testng.annotations.Test;
import org.testng.Assert;

public class MyMathUtilsTest {

    @Test
    public void testFactorial() {
        Assert.assertEquals(MyMathUtils.factorial(0), 1L, "Факториал 0 должен быть 1");
        Assert.assertEquals(MyMathUtils.factorial(1), 1L, "Факториал 1 должен быть 1");
        Assert.assertEquals(MyMathUtils.factorial(5), 120L, "Факториал 5 должен быть 120");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        MyMathUtils.factorial(-5);
    }

    @Test
    public void testTriangleArea() {
        Assert.assertEquals(MyMathUtils.triangleArea(5, 4), 10.0);
        Assert.assertEquals(MyMathUtils.triangleArea(1, 1), 0.5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTriangleAreaNegative() {
        MyMathUtils.triangleArea(-1, 5);
    }

    @Test
    public void testCalculate() {

        Assert.assertEquals(MyMathUtils.calculate(7, 3, '+'), 10, "Сложение работает неверно");
        Assert.assertEquals(MyMathUtils.calculate(7, 3, '-'), 4, "Вычитание работает неверно");
        Assert.assertEquals(MyMathUtils.calculate(7, 3, '*'), 21, "Умножение работает неверно");
        Assert.assertEquals(MyMathUtils.calculate(6, 3, '/'), 2, "Деление работает неверно");
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testCalculateDivisionByZero() {
        MyMathUtils.calculate(5, 0, '/');
    }

    @Test
    public void testCompare() {
        Assert.assertEquals(MyMathUtils.compare(5, 3), 1, "Если первое число больше, результат должен быть 1");
        Assert.assertEquals(MyMathUtils.compare(2, 4), -1, "Если первое число меньше, результат должен быть -1");
        Assert.assertEquals(MyMathUtils.compare(7, 7), 0, "Если числа равны, результат должен быть 0");
    }
}