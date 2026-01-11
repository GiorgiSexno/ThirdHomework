package org.example;
import net.datafaker.Faker;

public class Car {
    Faker faker = new Faker();
    String brand = faker.vehicle().make();
    String model = faker.vehicle().model();
    int year = faker.number().numberBetween(1995, 2026);
    public void printInfo(){
        System.out.println("car brand is: " + brand + ", model is: " + model + " and year is: " + year);
    }
}
