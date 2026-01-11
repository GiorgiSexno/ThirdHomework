package org.example;
import net.datafaker.Faker;

public class Student {
    private String name;
    private int age;
    private int grade;
    Faker faker = new Faker();
    //getters
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age ;
    }
    public int getGrade(){
        return this.grade;
    }
    //setters
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setGrade(int grade){
        this.grade = grade;

    }

}
