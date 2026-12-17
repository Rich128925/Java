package class1;

import java.util.Scanner;

public class LoanCalculator {

  public static void main(String[] args) {

    // Scanner scanner = new Scanner(System.in);

    // System.out.println("Enter loan amount ($): ");
    // double principal = scanner.nextDouble();

    // System.out.println("Enter annual interest rate (%): ");
    // double annualRatePercent = scanner.nextDouble();

    // System.out.println("Enter duration (months): ");
    // int months = scanner.nextInt();

    // System.out.println();
    // System.out.println("Loan amount: " + principal);
    // System.out.println("Annual rate: " + annualRatePercent + "%");
    // System.out.println("Duration: " + months + " months");

    // // Convert annual percentage to monthly decimal rate
    // double monthlyRate = annualRatePercent / 100 / 12;

    // // Calculate monthly payment using the amortization formula
    // double monthlyPayment = (principal * monthlyRate)
    // / (1 - Math.pow(1 + monthlyRate, -months));

    // // Calculate totals
    // double totalRepayment = monthlyPayment * months;
    // double totalInterest = totalRepayment - principal;

    // // Display the results
    // System.out.println();
    // System.out.println("----- LOAN SUMMARY -----");
    // System.out.printf("Monthly payment : %,.2f%n", monthlyPayment);
    // System.out.printf("Total repayment : %,.2f%n", totalRepayment);
    // System.out.printf("Total interest : %,.2f%n", totalInterest);

    // scanner.close();

    // Question: Tunde wants to buy a laptop for his freelance work. It costs
    // ₦850,000, and he wants to buy it in 8 months. He has already saved ₦100,000
    // in his savings app.

    // How much more money does he still need?
    // How much must he save every month?
    // How much must he save every week? (Assume 4 weeks per month.)
    // What percentage of the target has he already reached?

    // solution

    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter target amount (NGN): ");
    double targetAmount = scanner.nextDouble();

    System.out.println("Enter amount already saved (NGN): ");
    double amountSaved = scanner.nextDouble();

    System.out.println("Enter number of months: ");
    int months = scanner.nextInt();

    // Validation
    if (targetAmount <= 0) {
      System.out.println("Error: Target amount must be greater than 0.");
    } else if (months < 1) {
      System.out.println("Error: Number of months must be at least 1.");
    } else if (amountSaved >= targetAmount) {
      System.out.println("Great news! You have already reached your target.");
    } else {

      // 1. How much is still needed
      double amountNeeded = targetAmount - amountSaved;

      // 2. How much to save every month
      double monthlySaving = amountNeeded / months;

      // 3. How much to save every week (4 weeks in a month)
      double weeklySaving = monthlySaving / 4;

      // 4. Percentage of the target already reached
      double percentReached = (amountSaved / targetAmount) * 100;

      System.out.println();
      System.out.println("----- SAVINGS PLAN -----");
      System.out.printf("Target amount      : NGN %,.2f%n", targetAmount);
      System.out.printf("Already saved      : NGN %,.2f%n", amountSaved);
      System.out.printf("Still needed       : NGN %,.2f%n", amountNeeded);
      System.out.printf("Save every month   : NGN %,.2f%n", monthlySaving);
      System.out.printf("Save every week    : NGN %,.2f%n", weeklySaving);
      System.out.printf("Target reached     : %.2f%%%n", percentReached);
    }

    scanner.close();
  }

}