package bai10;

public class ClassRoom {
    private String className;
    private Teacher teacher;

    // Constructor không tham số
    public ClassRoom() {
    }

    // Constructor 1 tham số
    public ClassRoom(String className) {
        this.className = className;
    }

    // Constructor đầy đủ
    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public void display() {
        System.out.println("=== THONG TIN LOP HOC ===");
        System.out.println("Class Name: " + className);
        if (teacher != null) {
            System.out.println("Teacher: " + teacher.getName());
            System.out.println("Specialization: " + teacher.getSpecialization());
        } else {
            System.out.println("Teacher: Not assigned");
        }
        System.out.println("=========================");
    }
}
