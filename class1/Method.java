package class1;
// public class method {

/// A method is a named block of code that performs a specific task and can be
/// reused by calling its name. Instead of writing the same code again and again,
/// you write it once inside a method and call it whenever you need it. (In other
/// languages, this is called a function.)
/// 
/// 
/// returnType methodName(parameters) {
// code
// return value; // only if returnType is not void
// }
// public static void main(String[] args) {
// greet("Alex", 23);
// }
// static void greet (String name, int age){
// System.out.println("Hello " + name + " You are " + age + " years old.");
// }
// static void printProfile(String name, int age, String country) {
// System.out.println("Name: " + name);
// System.out.println("Age: " + age);
// System.out.println("Country: " + country);
// }

// public static void main(String[] args) {
// printProfile("Richard", 24, "USA");
// printProfile("Richard", 28, "UK");
// }

// calculator for discount and profit
// public class method {
// static double calDiscount(double priceOfProduct, double discountPercentage) {
// double discount = priceOfProduct * discountPercentage / 100;
// double finalPrice = priceOfProduct - discount;
// return finalPrice;
// }

// public static void main(String[] args) {
// double result = calDiscount(3000, 5);
// System.out.println("Your total price is $" + result);
// }

// }
// }

import java.util.Scanner;

public class Method {

  static void displayMenu() {
    System.out.println("======== Banking System =========");
    System.out.println("1. Check Account Balance");
    System.out.println("2. Deposit");
    System.out.println("3. Withdraw");
    System.out.println("4. Transfer");
    System.out.println("5. Exit");
    System.out.println("=================================");
  }

  static void checkBalance(double balance) {
    System.out.println("Your account balance is $" + balance);
  }

  static double depositMoney(double balance, double amount) {
    if (amount < 50) {
      System.out.println("Invalid deposit amount. Minimum deposit is $50.");
      return balance;
    }

    balance = balance + amount;
    System.out.println("Deposit successful. New balance: $" + balance);
    System.out.println("CR " + amount);
    return balance;
  }

  static double withdrawMoney(double balance, double amount) {
    if (amount <= 0) {
      System.out.println("Invalid withdrawal amount.");
      return balance;
    }
    if (amount > balance) {
      System.out.println("Insufficient funds.");
    } else {
      balance = balance - amount;
      System.out.println("Withdrawal successful. New balance: $" + balance);
      System.out.println("DR " + amount);
    }
    return balance;
  }

  static double transferMoney(double balance, String accountNumber, double amount) {

    String accountnumber = "1234567890";
  
    if (accountNumber.length() != 10 || !accountNumber.matches("[0-9]+")) {
      System.out.println("Invalid account number. It must be exactly 10 digits.");
      return balance; 
    }
    if (amount <= 0) {
      System.out.println("Invalid transfer amount.");
      return balance;
    }
    if (amount > balance) {
      System.out.println("Insufficient funds.");
      return balance;
    }

    balance = balance - amount;
    System.out.println("Transfer of $" + amount + " to account " + accountNumber + " successful.");
    System.out.println("New balance: $" + balance);
    System.out.println("DR " + amount);
    return balance;
  }
  
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double balance = 500000;
    int choice;

    do {
      displayMenu();
      System.out.print("Choose an option: ");
      choice = input.nextInt();

      switch (choice) {
        case 1:
          checkBalance(balance);
          break;
        case 2:
          System.out.print("Enter amount to deposit: ");
          double depositAmount = input.nextDouble();
          balance = depositMoney(balance, depositAmount);
          break;
        case 3:
          System.out.print("Enter amount to withdraw: ");
          double withdrawAmount = input.nextDouble();
          balance = withdrawMoney(balance, withdrawAmount);
          break;
        case 4:
          System.out.print("Enter recipient account number: ");
          String recipient = input.next();
          System.out.print("Enter amount to transfer: ");
          double transferAmount = input.nextDouble();
          balance = transferMoney(balance, recipient, transferAmount);
          break;
        case 5:
          System.out.println("Thank you for banking with us. Goodbye!");
          break;
        default:
          System.out.println("Invalid option. Choose 1 to 5.");
      }
      System.out.println();

    } while (choice != 5);

    input.close();
  }
}