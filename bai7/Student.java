package bai7;

public class Student {
    private String id;
    private String name;
    private Address address;

    public Student(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.println("=== THONG TIN SINH VIEN ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address.getStreet() + ", " + address.getCity());
        System.out.println("===========================");
    }
}
