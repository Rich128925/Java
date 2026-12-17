package class1;
import java.util.Scanner;

public class StudentReport {

  static double calculateAverage(double s1, double s2, double s3) {
    return (s1 + s2 + s3) / 3;
  }

  static String getGrade(double average) {
    if (average >= 70) return "A";
    else if (average >= 60) return "B";
    else if (average >= 50) return "C";
    else if (average >= 40) return "D";
    else return "F";
  }

  static boolean hasPassed(double average) {
    return average >= 40;
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Student name: ");
    String name = input.nextLine();
    System.out.print("Score 1: ");
    double s1 = input.nextDouble();
    System.out.print("Score 2: ");
    double s2 = input.nextDouble();
    System.out.print("Score 3: ");
    double s3 = input.nextDouble();

    double average = calculateAverage(s1, s2, s3);

    System.out.println("\n----- Report -----");
    System.out.println("Name: " + name);
    System.out.printf("Average: %.2f%n", average);
    System.out.println("Grade: " + getGrade(average));
    System.out.println("Result: " + (hasPassed(average) ? "Pass" : "Fail"));

    input.close();
  }
}