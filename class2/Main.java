package class2;

import java.lang.reflect.Constructor;

public class Main {

  // public static void main(String[] args) {
    
  //   class Student {
  //     String name;
  //     String gender;
  //     int age;    
  //     String course;

  //     void study(){
  //       System.out.println("Is Studying");
  //     }
  //   }

  //   Student std1 = new Student();
  //   std1.age = 24;
  //   std1.name = "Richard";
  //   std1.gender = "Male";
  //   std1.course = "Computer Science";
  //   std1.study();

  //   System.out.println("Name: " + std1.name + "\n"
  //   + "Age: " + std1.age + "\n"
  //   + "Gender: " + std1.gender + "\n"
  //   + "Course: " + std1.course);


  //   // System.out.println(std1.name + "Name");
  //   // System.out.println(std1.gender + "gender");
  //   // System.out.println(std1.age + "Age"); 
  //   // System.out.println(std1.course + "Course");
  // }

  static class Car {
    String brand;
    String color;
    int price;
    int speed;
  }

  public static void main(String[] args) {
    Car myCar = new Car();
    myCar.brand = "Toyota";
    myCar.color = "Red";
    myCar.price = 10000;
    myCar.speed = 200;

    System.out.println("Brand: " + myCar.brand + "\n"
        + "Color: " + myCar.color + "\n"
        + "Price: $" + myCar.price + "\n"
        + "Speed: " + myCar.speed + " km/h");
  }

  // A Constructor is a special member of a class that is automatically invoked when an object is created. It is primarily used to initialize the object's data members and set up the initial state of an object.
  //Constructor name must be the same as the class name.
  //It does not have any return type, not even void.
  //It is automatically called when an object is created using the new keyword.
  //Constructors help initialize object properties during object creation.
}

