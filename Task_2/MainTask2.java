public class MainTask2 {

    public static void main(String[] args) {

        System.out.println();

        Shape[] shape = new Shape[3];

        shape[0] = new Circle(5.0, "Красный", "Черный");
        shape[1] = new Rectangle(4.0, 6.0, "Синий", "Белый");
        shape[2] = new Triangle(3.0, 4.0, 5.0, "Зеленый", "Желтый");

        for (int i = 0; i < shape.length; i++) {

            Shape currentShape = shape[i];

            if (currentShape instanceof Circle) {
                System.out.println("Тип фигуры: Круг");
            }
            else if (currentShape instanceof Rectangle) {
                System.out.println("Тип фигуры: Прямоугольник");
            }
            else if (currentShape instanceof Triangle) {
                System.out.println("Тип фигуры: Треугольник");
            }

            currentShape.printInfo();
        }
    }
}
