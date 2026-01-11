package org.example;
import net.datafaker.Faker;

public class Book {
    Faker faker = new Faker();
    String title = faker.book().title();
    String author = faker.book().author();
    int pages = faker.number().numberBetween(10, 2000);
    public String toString() {
        return "book: " + title + ", By: " + author + ", book pages are: " + pages;
    }
}
