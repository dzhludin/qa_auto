public class Cat extends Animal {

    private static int catCount = 0;

    private boolean isFull;

    public Cat(String name) {
        super(name, 200, 0);

        this.isFull = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isFull() {
        return isFull;
    }

    public void eat(Plate plate, int amount) {
        if (isFull) {
            System.out.println(name + " уже сыт.");
            return;
        }

        boolean success = plate.decreaseFood(amount);

        if (success) {
            this.isFull = true;
            System.out.println(name + " съел " + amount + " еды и теперь сыт!");
        } else {
            System.out.println(name + " хотел съесть " + amount + " еды, но в миске слишком мало корма. Кот остался голодным.");
        }
    }
}
