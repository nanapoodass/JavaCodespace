package math;
import java.util.Scanner;

public class Fraction {

  public static void main(String[] args) {
    System.out.print("Enter Numerator: ");
    Scanner scanner = new Scanner(System.in);
    int numerator, denominator, result;
    numerator = scanner.nextInt();

    System.out.print("Enter Denominator: ");
    denominator = scanner.nextInt();
    result = numerator / denominator;
    System.out.println("Quotient: " + result);

    System.out.println("Remainder: " + (numerator % denominator));
    System.out.println("GCD: " + gcd(numerator, denominator));
  }

  public static int gcd(int a, int b) {
    return b == 0 ? a : gcd(b, a % b);
  }
}
