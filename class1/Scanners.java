package class1;
import java.util.Scanner;
public class Scanners {
  
  // Definition: Input/output is how a program communicates with the outside world. Output sends information out (to the screen), and input brings information in (from the user). scanner then print it out. for you to use scanner you have to import 
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter your name: ");
    String name = input.nextLine();
    String name2 = input.next();

    System.out.println("How old are you: ");
    int age = input.nextInt();

    System.out.println("What is the price: ");
    double price = input.nextDouble();

    System.out.println("Hello," + name + " i am " + age + " year old, the price of the lan is " + price);

    input.close();

  }

  

}
