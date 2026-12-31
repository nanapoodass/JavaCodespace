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
}}
