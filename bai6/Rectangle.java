package bai6;

public class Rectangle {
    private double width;
    private double height;

    // Constructor không tham số - hình chữ nhật 1x1
    public Rectangle() {
        this.width = 1;
        this.height = 1;
    }

    // Constructor 1 tham số - hình vuông
    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    // Constructor 2 tham số - hình chữ nhật bất kỳ
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public void display() {
        System.out.println("Width: " + width + ", Height: " + height);
        System.out.println("Area: " + getArea());
        System.out.println("-------------------");
    }
}
