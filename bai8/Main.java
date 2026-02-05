package bai8;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee("E001", "Tran Van G");
        Department dept = new Department("IT Department", emp);
        dept.display();
    }
}
