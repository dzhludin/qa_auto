//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("1. Метод printThreeWords");
        printThreeWords();

        System.out.println();

        System.out.println("2. Метод checkSumSign");
        checkSumSign();

        System.out.println();

        System.out.println("3. Метод printColor");
        printColor();

        System.out.println();

        System.out.println("4. Метод compareNumbers");
        compareNumbers();

        System.out.println();

        System.out.println("5. Метод checkSum");
        boolean result = checkSum(5, 5);
        System.out.println("Результат: " + result);

        System.out.println();

        System.out.println("6. Метод printNumberSign");
        printNumberSign(-1);

        System.out.println();

        System.out.println("7. Метод isNegative");
        boolean num = isNegative(-1);
        System.out.println("Результат: " + num);

        System.out.println();

        System.out.println("8. Метод printStringMultiTimes");
        printStringMultiTimes("String", 4);
        System.out.println();

        System.out.println();

        System.out.println("9. Метод isLeapYear");
        boolean year = isLeapYear(2028);
        System.out.println("Результат: " + year);

        System.out.println();

        System.out.println("10. Метод convertArray");
        convertArray();

        System.out.println();

        System.out.println("11. Метод fillArrToHundred");
        fillArrToHundred();

        System.out.println();

        System.out.println("12. Метод multiplyLessThanSix");
        multiplyLessThanSix();

        System.out.println();

        System.out.println("13. Метод createSquareArr");
        createSquareArr();

        System.out.println();

        System.out.println("14. Метод createArrWithInitialValue");
        int[] customArray = createArrWithInitialValue(5, 6);

        System.out.print("Созданный массив: ");
        for (int i = 0; i < customArray.length; i++) {
            System.out.print(customArray[i] + " ");
        }
        System.out.println();

    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = -15;
        int b = 15;

        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 101;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {

        int a = 9;
        int b = 9;

        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean checkSum(int a, int b) {
        int sum = a + b;

        if (sum >= 10 && sum <= 20) {
            return true;
        } else {
            return false;
        }
    }

    public static void printNumberSign(int num) {
        if (num >= 0) {
            System.out.println("Число: " + num + " - положительное");
        } else {
            System.out.println("Число: " + num + " - отрицательное");
        }
    }

    public static boolean isNegative(int num) {
        if (num < 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void printStringMultiTimes(String str, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void convertArray() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        System.out.println("Измененный массив:");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void fillArrToHundred() {
        int[] arr = new int[100];

        System.out.println("Весь массив от 1 до 100:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void multiplyLessThanSix() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        System.out.println("Измененный массив:");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] = arr[i] * 2;
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void createSquareArr() {

        int[][] arr = new int[3][3];

        for (int i = 0; i < arr.length; i++) {
            arr[i][i] = 1;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[] createArrWithInitialValue(int len, int initialValue) {
        int[] arr = new int[len];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = initialValue;
        }
        return arr;
    }
}