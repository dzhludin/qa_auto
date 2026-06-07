public class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String originCountry;
    private int price;
    private boolean customerReservationStatus;
    public Product (String name, String productionDate, String manufacturer, String originCountry, int price, boolean customerReservationStatus) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.originCountry = originCountry;
        this.price = price;
        this.customerReservationStatus = customerReservationStatus;
    }
    public void info () {
        System.out.println("ИНФОРМАЦИЯ О ТОВАРЕ");
        System.out.println("Название товара: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + originCountry);
        System.out.println("Цена: " + price);
        System.out.println("Состояние бронирования: " + customerReservationStatus);
    }
}