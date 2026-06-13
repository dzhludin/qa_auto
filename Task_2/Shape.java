public interface Shape {

    double getArea();

    double[] getSides();

    default double getPerimeter() {
        double perimeter = 0;

        double[] sides = getSides();

        for (int i = 0; i < sides.length; i++) {
            perimeter = perimeter + sides[i];
        }
        return perimeter;
    }

    String getFillColor();
    String getBorderColor();

    default void printInfo() {
        System.out.println("Площадь: " + getArea());
        System.out.println("Периметр: " + getPerimeter());
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границ: " + getBorderColor());
        System.out.println();
    }
}