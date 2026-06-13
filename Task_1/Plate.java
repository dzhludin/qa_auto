public class Plate {

    private int food;

    public Plate(int food) {
        if (food < 0) {
            this.food = 0;
        } else {
            this.food = food;
        }
    }

    public boolean decreaseFood(int amount) {

        if (amount <= food) {
            food = food - amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food = food + amount;
            System.out.println("В миску добавили " + amount + " еды.");
        }
    }

    public void printInfo() {
        System.out.println("В миске осталось еды: " + food);
    }
}
