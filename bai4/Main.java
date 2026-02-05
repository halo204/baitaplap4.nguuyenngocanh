package bai4;

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Le Van C");
        emp1.display();

        Employee emp2 = new Employee("E001", "Pham Thi D", 15000000);
        emp2.display();

        Employee emp3 = new Employee("E002", "Hoang Van E", -5000000);
        emp3.display();
    }
}
