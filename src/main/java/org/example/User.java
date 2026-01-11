package org.example;
import net.datafaker.Faker;

public class User {
    Faker faker = new Faker();
    String name;
    String email;
    Address address;
    public User(String name){
        this.name = faker.name().fullName();
        this.address = new Address();
    }
    public User(String name, String email){
        this(name);
        this.email = faker.internet().emailAddress();
    }
}
