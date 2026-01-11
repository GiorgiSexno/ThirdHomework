package org.example;
import net.datafaker.Faker;

public class Address {
    Faker faker = new Faker();
    String city = faker.address().city();
    String street = faker.address().streetName();
    String zipCode = faker.address().zipCode();
}
