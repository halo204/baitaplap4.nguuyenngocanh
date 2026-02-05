package bai1;

public class Student {
    private String id;
    private String name;
    private double score;

    // Getter và Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // Kiểm tra sinh viên có đạt hay không
    public boolean isPass() {
        return score >= 5;
    }

    // Hiển thị thông tin sinh viên
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Status: " + (isPass() ? "PASS" : "FAIL"));
    }
}
