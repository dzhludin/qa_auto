public class Main {

    public static void main(String[] args) {

        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"4", "3", "2", "1"},
                {"1", "2", "3", "4"},
                {"4", "2", "3", "1"}
        };

        String[][] wrongSizeArray = {
                {"1", "2", "3", "4"},
                {"4", "3", "2", "1"},
                {"1", "2", "3", "4"}
        };

        String[][] wrongDataArray = {
                {"1", "2", "3", "4"},
                {"4", "3", "2", "1"},
                {"1", "2", "3", "4"},
                {"4", "3", "2", "ABC"}
        };

        System.out.println("1.Корректный массив");
        try {
            int result = processArray(correctArray);
            System.out.println("Сумма элементов массива: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        System.out.println("\n2.Массив неверного размера");
        try {
            processArray(wrongSizeArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        System.out.println("\n3.Массив с неверными данными");
        try {
            processArray(wrongDataArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        System.out.println("\n4.Генерация и поимка ArrayIndexOutOfBoundsException");
        try {
            int[] smallArray = {1, 2, 3, 4};
            System.out.println(smallArray[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Исключение: " + e);
        }
    }

    public static int processArray(String[][] arr) throws MyArraySizeException, MyArrayDataException {
        if (arr.length != 4) {
            throw new MyArraySizeException("Неверное количество строк. Ожидается 4, получено: " + arr.length);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new MyArraySizeException("Неверное количество элементов в строке " + i + ". Ожидается 4, получено: " + arr[i].length);
            }
        }

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                try {
                    sum = sum + Integer.parseInt(arr[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j, arr[i][j]);
                }
            }
        }

        return sum;
    }
}