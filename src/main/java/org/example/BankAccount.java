package org.example;
import net.datafaker.Faker;

public class BankAccount {
    Faker faker = new Faker();
    double balance = faker.number().numberBetween(1, 500);
    public void checkBalanceLimit(){
       String result = (balance < 100) ? "ბალანსი ნაკლებია 100 ზე ": "ბალანსი მეტია 100 ზე";
       System.out.println("ბალანსი: " + balance);
       System.out.println(result);
        }
    }
