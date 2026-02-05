package bai3;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book();
        book1.display();

        Book book2 = new Book("B001", "Java Programming", 250000);
        book2.display();
    }
}
