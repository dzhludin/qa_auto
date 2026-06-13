public class MainTask1 {
    public static void main(String[] args) {

        System.out.println("БЕГ И ПЛАВАНИЕ");

        Dog bobik = new Dog("Бобик");
        Cat barsik = new Cat("Барсик");

        bobik.run(150);
        bobik.swim(5);
        bobik.swim(20);

        barsik.run(250);
        barsik.swim(5);

        System.out.println();

        System.out.println("СТАТИСТИКА ЖИВОТНЫХ");
        System.out.println("Всего создано животных: " + Animal.getAnimalCount());
        System.out.println("Из них собак: " + Dog.getDogCount());
        System.out.println("Из них котов: " + Cat.getCatCount());

        System.out.println();

        System.out.println("КОРМЛЕНИЕ КОТОВ");

        Cat[] catsArray = new Cat[3];
        catsArray[0] = new Cat("Мурзик");
        catsArray[1] = new Cat("Пушок");
        catsArray[2] = new Cat("Рыжик");

        Plate plate = new Plate(30);
        plate.printInfo();

        System.out.println();

        System.out.println("Коты идут кушать");

        for (int i = 0; i < catsArray.length; i++) {
            Cat currentCat = catsArray[i];
            currentCat.eat(plate, 15);
        }

        System.out.println();

        System.out.println("Проверяем сытность котов");
        for (int i = 0; i < catsArray.length; i++) {
            Cat currentCat = catsArray[i];
            String status = currentCat.isFull() ? "Сыт" : "Голоден";
            System.out.println(currentCat.name + " сейчас: " + status);
        }
        plate.printInfo();

        System.out.println();

        System.out.println("Досыпаем еду в миску");
        plate.addFood(20);
        plate.printInfo();
    }
}