package org.example;
import net.datafaker.Faker;

public class Product {
    Faker faker = new Faker();
    int price = faker.number().numberBetween(100,2000);
    int discount = faker.number().numberBetween(10,80);

    public int priceAfterDiscount(){
        return price - discount;
    }
}
