package bai9;

public class Computer {
    private String model;
    private CPU cpu;

    public Computer(String model, CPU cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    public void displayInfo() {
        System.out.println("=== THONG TIN MAY TINH ===");
        System.out.println("Model: " + model);
        System.out.println("CPU Brand: " + cpu.getBrand());
        System.out.println("CPU Speed: " + cpu.getSpeed() + " GHz");
        System.out.println("===========================");
    }
}
