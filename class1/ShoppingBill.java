package class1;
import java.util.Scanner;

public class ShoppingBill {

  static final double VAT_RATE = 7.5;   

  static double getDiscountPercent(double total) {
    if (total >= 10000) 
    return 10;
    else if (total >= 5000) 
    return 5;
    else return 0;
  }

  static double applyPercent(double amount, double percent) {
    return amount * percent / 100;
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("How many items? ");
    int count = input.nextInt();

    double subtotal = 0;
    for (int i = 1; i <= count; i++) {
      System.out.print("Price of item " + i + ": ");
      subtotal += input.nextDouble();
    }

    double discountPercent = getDiscountPercent(subtotal);
    double discount = applyPercent(subtotal, discountPercent);
    double afterDiscount = subtotal - discount;
    double vat = applyPercent(afterDiscount, VAT_RATE);
    double total = afterDiscount + vat;

    System.out.println("\n------- Receipt -------");
    System.out.printf("Subtotal:  NGN %.2f%n", subtotal);
    System.out.printf("Discount (%.0f%%): NGN %.2f%n", discountPercent, discount);
    System.out.printf("VAT (%.1f%%):  NGN %.2f%n", VAT_RATE, vat);
    System.out.printf("TOTAL:     NGN %.2f%n", total);

    input.close();
  }
}