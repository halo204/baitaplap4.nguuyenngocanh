package bai8;

public class Department {
    private String deptName;
    private Employee employee;

    public Department(String deptName, Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    public void display() {
        System.out.println("=== THONG TIN PHONG BAN ===");
        System.out.println("Department: " + deptName);
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getName());
        System.out.println("============================");
    }
}
