package me.nobugs.lesson.homeWork2.task7.seventhTaskCircle;

public class Circle {
    double radius;

    Circle(double someRadius) {
        this.radius = someRadius;
    }

    double getRadius() {
        return this.radius;
    }

    void setRadius(double newRadius) {
        this.radius = newRadius;
    }

    public double calculateArea() {
        return Math.PI * this.radius * this.radius;
    }

    public double calculateCircumference() {
        return 2 * Math.PI * this.radius;
    }

    void printInfo() {
        System.out.println("Площадь: " + calculateArea() + "\nДлина окружности: " + calculateCircumference());
    }
}
