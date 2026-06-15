public class MyArrayDataException extends Exception {
    public MyArrayDataException(int i, int j, String value) {
        super("Ошибка в ячейке [" + i + "][" + j + "]: невозможно преобразовать " + value + " в число.");
    }
}