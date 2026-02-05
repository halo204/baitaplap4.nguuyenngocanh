package bai1;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.setId("SV001");
        student.setName("Nguyen Van A");
        student.setScore(7.5);

        student.display();
        System.out.println("Is Pass: " + student.isPass());
    }
}
