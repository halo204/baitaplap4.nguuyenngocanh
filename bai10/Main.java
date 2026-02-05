package bai10;

public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Nguyen Thi H", "Mathematics");
        ClassRoom classRoom = new ClassRoom("10A1", teacher);
        classRoom.display();
    }
}
