package org.example;

public class Main {
    public static void main( String[] args ) {
        // პირველი დავალება
        Car car = new Car();
        car.printInfo();
        //მეორე დავალება
        User user1 = new User("გიო");
        User user2 = new User("გიო","gio@gmail.com");
        System.out.println("name is : " + user1.name);
        System.out.println("name is : " + user2.name + ", And Email is: " + user2.email);
        System.out.println("City: " + user1.address.city);
        System.out.println("Street: " + user1.address.street);
        System.out.println("ZipCode: " + user1.address.zipCode);
        //მესამე დავალება
        Student student = new Student();
        student.setName(student.faker.name().firstName());
        student.setAge(student.faker.number().numberBetween(18,120));
        student.setGrade(student.faker.number().numberBetween(1, 100));
        System.out.println("Name: " + student.getName());
        System.out.println("Age : " + student.getAge());
        System.out.println("Grade : " + student.getGrade());
        // მეოთხე დავალება
        Calculator cal = new Calculator();
        cal.Multiply(cal.a, cal.b);
        cal.Multiply(cal.a, cal.b, cal.c);
        //მეხუთე დავალება
        Book book = new Book();
        System.out.println(book);
        // დავალება 6
        BankAccount account = new BankAccount();
        account.checkBalanceLimit();
        // დავალება 7
        Product prod = new Product();
        System.out.println("Price is: " + prod.price);
        System.out.println("Discount is: " + prod.discount);
        System.out.println("Price after Discount is: " + prod.priceAfterDiscount());
        //დავალება 8
        Address address = new Address();
        System.out.println("City: " + address.city);
        System.out.println("Street: " + address.street);
        System.out.println("ZipCode " + address.zipCode);
        //დავალება 9
        StudentNine stud1 = new StudentNine();
        StudentNine stud2 = new StudentNine();
        System.out.println("Student 1 ID is : " + stud1.studentId);
        System.out.println("Student 2 ID is : " + stud2.studentId);
        System.out.println("Equals? " + stud1.studentId.equals(stud2.studentId));
    }
}
