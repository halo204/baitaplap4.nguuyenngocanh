package bai3;

public class Book {
    private String id;
    private String title;
    private double price;

    // Constructor không tham số
    public Book() {
        this.price = 0;
    }

    // Constructor đầy đủ tham số
    public Book(String id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}
