package class1;
import java.util.Scanner;
// Runs one block if the condition is true, and another if it’s false.
  // A company wants to build a simple logic authenatication system 
  // the corect username is admin, and the password is java123
  // write a java program that:
  // - Request a username.
  // - Request a password.
  // - check whether both crednticals are correct
  // - Display "Login Successful" if both are correct
  // - Otherwise, display "Invaild username or password" 


public class Login {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter Your Username: ");
    String username = input.nextLine();

    System.out.println("Enter Your Password: ");
    String password = input.nextLine();


    if (username.equals("admin") && password.equals("java123")) {
      System.out.println("Login Successful");
    } else {
      System.out.println("Invalid username or password");
    }

    input.close();
  }

}
