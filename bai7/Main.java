package bai7;

public class Main {
    public static void main(String[] args) {
        Address address = new Address("123 Nguyen Hue", "Ho Chi Minh");
        Student student = new Student("SV001", "Nguyen Van F", address);
        student.display();
    }
}
