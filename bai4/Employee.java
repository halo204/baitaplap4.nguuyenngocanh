package bai4;

public class Employee {
    private String id;
    private String name;
    private double salary;

    // Constructor 1 tham số
    public Employee(String name) {
        this.name = name;
    }

    // Constructor 3 tham số
    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary < 0 ? 0 : salary;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------");
    }
}
