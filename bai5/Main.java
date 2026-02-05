package bai5;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("5.5 + 3.2 = " + calc.add(5.5, 3.2));
        System.out.println("1 + 2 + 3 = " + calc.add(1, 2, 3));
    }
}
