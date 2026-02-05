package bai9;

public class Main {
    public static void main(String[] args) {
        CPU cpu = new CPU("Intel Core i7", 3.6);
        Computer computer = new Computer("Dell XPS 15", cpu);
        computer.displayInfo();
    }
}
