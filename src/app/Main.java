package app;

import animals.Cat;
import vehicles.Car;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, world!");
        
        Cat cat = new Cat();
        System.out.println("Cat says:");
        cat.meow();
        
        Car car = new Car();
        System.out.println("Car says:");
        car.meow();
    }
}