package class1;
import java.util.Scanner;

public class Conditional {

  public static void main(String[] args) {
    // Definition: Control flow is the order in which a program’s statements are
    // executed. By default, Java runs code top to bottom, line by line. Control
    // flow statements let you change that order by making decisions, repeating
    // code, or jumping to another part.
    // conditional statements

    // Definition: A conditional statement lets a program make decisions. It checks
    // a condition (an expression that evaluates to true or false) and runs a block
    // of code only if the condition is met.

    // if statement Runs the block only if the condition is true.
    // Boolean isOnline = true;
    // if (isOnline) {
    // System.out.println("Hello User");
    // }

    // int age = 10;

    // if (age >= 18) {
    // System.out.println("You are an adult");
    // } else {
    // System.out.println("You are still a child ");
    // }
    // if else
    // Runs one block if the condition is true, and another if it’s false.

    // System.out.println("Enter your scoe on your result");
    // Scanner input = new Scanner(System.in);

    // System.out.print("Enter your score: ");
    // int score = input.nextInt();

    // if (score == 0 || score > 100) {
    // System.out.println("Invaild score");
    // } else if (score >= 70) {
    // System.out.println("Grade A");
    // } else if (score >= 60) {
    // System.out.println("Grade B");
    // } else if (score >= 50) {
    // System.out.println("Grade C");
    // } else if (score >= 40) {
    // System.out.println("Grade D");
    // } else if (score >= 40) {
    // System.out.println("Grade E");
    // } else {
    // System.out.println("Fail");

    // final int CUT_OFF_MARK = 70;

    // Scanner input = new Scanner(System.in);

    // System.out.print("Enter your score: ");
    // int score = input.nextInt();

    // if (score < 0 || score > 100) {
    // System.out.println("Invalid score");
    // } else {
    // if (score >= 70) {
    // System.out.println("Grade A");
    // } else if (score >= 60) {
    // System.out.println("Grade B");
    // } else if (score >= 50) {
    // System.out.println("Grade C");
    // } else if (score >= CUT_OFF_MARK) {
    // System.out.println("Grade D");
    // } else {
    // System.out.println("Grade F");
    // }

    // if (score >= CUT_OFF_MARK) {
    // System.out.println("Result: Pass");
    // } else {
    // System.out.println("Result: Fail (cut-off mark is " + CUT_OFF_MARK + ")");
    // }
    // }

    // input.close();

    // switch works like if else.
    // A switch statement compares one value against several fixed options (cases)
    // and runs the code for the case that matches. It’s a cleaner alternative to a
    // long if / else if chain when you’re checking the same variable against
    // specific values

    // int day = 4;

    // switch (day) {
    // case 1:
    // System.out.println("Monday");
    // break;

    // case 2:
    // System.out.println("Tuesday");
    // break;

    // case 3:
    // System.out.println("Wednessday");
    // break;

    // case 4:
    // System.out.println("Thursday");
    // break;

    // case 5:
    // System.out.println("Friday");
    // break;

    // case 6:
    // System.out.println("Saturday");
    // break;

    // case 7:
    // System.out.println("Sunday");
    // break;

    // default:
    // break;
    // }

    // String role = "user";

    // switch (role) {
    // case "admin":
    // System.out.println("Full access");
    // break;
    // case "user":
    // System.out.println("Limited access");
    // break;
    // default:
    // System.out.println("No access");
    // }

    // Scanner input = new Scanner(System.in);

    // System.out.print("Enter first number: ");
    // double a = input.nextDouble();

    // System.out.print("Enter operator (+, -, *, /): ");
    // char op = input.next().charAt(0);

    // System.out.print("Enter second number: ");
    // double b = input.nextDouble();

    // switch (op) {
    // case '+' -> System.out.println(a + b);
    // case '-' -> System.out.println(a - b);
    // case '*' -> System.out.println(a * b);
    // case '/' -> {
    // if (b == 0) {
    // System.out.println("Cannot divide by zero");
    // } else {
    // System.out.println(a / b);
    // }
    // }
    // default -> System.out.println("Invalid operator");
    // }

    // input.close();

    // loop
    // A loop repeats a block of code multiple times, either a set number of times
    // or while a condition stays true. Loops save you from writing the same code
    // over and over.

    // for loop Use it when you know how many times to repeat.

    // for (initialization; condition; update) {
    // code to /repeat
    // }

    // for (int i = 0; i <= 10; i++){
    // System.out.println(i);
    // }

    // for (int i = 10; i >= 0; i--) {
    // System.out.println(i);
    // }

    // A while loop repeats a block of code as long as a condition is true. The
    // condition is checked before each round, so if it’s false from the start, the
    // body never runs.
    // Use it when you don’t know how many times to repeat, and want to keep going
    // while a condition is true. The condition is checked before each round
    // while (condition) {
    // code to repeat
    // }

    int i = 0;

    while (i < 5) {
    System.out.println(i);
    i++;
    }

    // do while
    // A do-while loop runs its body first and then checks the condition, so it
    // always runs at least once. It then repeats while the condition is true

    // do {

    // } while (condition:var(boolean));

    // int i = 1;
    // do {
    // System.out.println(i);
    // i++;
    // } while (i <= 5);

    // Scanner input = new Scanner(System.in);
    // String password = "";

    // while (!password.equals("java123")) {
    // System.out.print("Enter password: ");
    // password = input.nextLine();
    // }

    // System.out.println("Access granted");
    // input.close();

  //   for (int i = 1; i <= 10; i++) {
  //     if (i == 5) {
  //       break;
  //     }
  //     System.out.println(i);
  //   }
  //   System.out.println("Loop ended");
//   for (int i = 1; i <= 5; i++) {
//     if (i == 3) {
//         continue;
//     }
//     System.out.println(i);
// }
  }

}
