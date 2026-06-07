public class Main {
    public static void main(String[] args) {

        Product product = new Product(
                "Смартфон",
                "07.06.2026",
                "TCorp",
                "Китай",
                5500,
                false
        );
        product.info();

        System.out.println();

        Product[] productsArr = new Product[5];

        productsArr[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArr[1] = new Product("iPhone 16 Pro Max", "10.09.2024", "Apple Inc.", "China", 14500, false);
        productsArr[2] = new Product("Google Pixel 9 Pro", "13.08.2025", "Google", "Vietnam", 9500, true);
        productsArr[3] = new Product("Xiaomi 14 Ultra", "25.02.2025", "Xiaomi", "China", 11000, false);
        productsArr[4] = new Product("OnePlus 13", "11.01.2026", "OnePlus", "China", 7500, false);

        for (int i = 0; i < productsArr.length; i++) {
            productsArr[i].info();
            System.out.println();
        }
        System.out.println();

        Park park = new Park("Диво Остров");
        Park.Attraction booster = park.new Attraction("Бустер", "11:00 - 23:00", 2000);
        Park.Attraction storm = park.new Attraction("Шторм", "11:00 - 23:00", 400);
        Park.Attraction rocket = park.new Attraction("Ракета", "11:00 - 23:00", 1800);

        System.out.println("СПИСОК АТТРАКЦИОНОВ");
        booster.info();
        storm.info();
        rocket.info();
    }
}