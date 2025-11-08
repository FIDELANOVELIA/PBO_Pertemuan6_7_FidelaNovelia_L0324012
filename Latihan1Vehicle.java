/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan1;

/**
 *
 * @author ASUS
 */
public class Latihan1Vehicle {
    // Kelas induk
    static class Vehicle {
        protected String brand;

        public Vehicle(String brand) {
            this.brand = brand;
        }

        public void start() {
            System.out.println(brand + " vehicle starts");
        }
    }

    // Kelas turunan Car
    static class Car extends Vehicle {
        public Car(String brand) {
            super(brand);
        }

        @Override
        public void start() {
            System.out.println(brand + " car starts with key ignition");
        }
    }

    // Kelas turunan Motorcycle
    static class Motorcycle extends Vehicle {
        public Motorcycle(String brand) {
            super(brand);
        }

        @Override
        public void start() {
            System.out.println(brand + " motorcycle starts with self-starter");
        }
    }

    // Main method
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("Toyota"),
            new Motorcycle("Yamaha")
        };

        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}

