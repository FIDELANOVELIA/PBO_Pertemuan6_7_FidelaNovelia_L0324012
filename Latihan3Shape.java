/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan1;

/**
 *
 * @author ASUS
 */
public class Latihan3Shape {
    // Kelas abstrak
    static abstract class Shape {
        public abstract double area();
    }

    static class Triangle extends Shape {
        private double base, height;

        public Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        public double area() {
            return 0.5 * base * height;
        }
    }

    static class Rectangle extends Shape {
        private double length, width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        public double area() {
            return length * width;
        }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    // Main method
    public static void main(String[] args) {
        Shape[] shapes = {
            new Triangle(3, 4),
            new Rectangle(5, 6),
            new Circle(2)
        };

        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
        }

        System.out.println("Total area of all shapes: " + totalArea);
    }
}
