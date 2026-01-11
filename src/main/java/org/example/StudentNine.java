package org.example;

import net.datafaker.Faker;

public class StudentNine {
    Faker faker = new Faker();
    String studentId = faker.idNumber().valid();
}
