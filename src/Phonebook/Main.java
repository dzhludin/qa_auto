package Phonebook;

public class Main {

    public static void main(String[] args) {

        Phonebook phoneBook = new Phonebook();

        phoneBook.add("Иванов", "8-999-111-11-11");
        phoneBook.add("Петров", "8-999-222-22-22");
        phoneBook.add("Иванов", "8-999-333-33-33");
        phoneBook.add("Сидоров", "8-999-444-44-44");
        phoneBook.add("Иванов", "8-999-555-55-55");

        System.out.println("Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Петров: " + phoneBook.get("Петров"));
        System.out.println("Сидоров: " + phoneBook.get("Сидоров"));
        System.out.println("Смирнов: " + phoneBook.get("Смирнов"));
    }
}