import java.util.Scanner;
public class MoneyConverter {
  public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
  System.out.println("Enter the amount in dollars and cents (e.g., 11.34):");
  double amount = input.nextDouble();
  int cents = (int)Math.round(amount * 100);
  int dollars = cents / 100;
  cents = cents % 100;
  int quarters = cents / 25;
  cents = cents % 25;
  int dimes = cents / 10;
  cents = cents % 10;
  int nickels = cents / 5;
  cents = cents % 5;
  int pennies = cents;
  System.out.println("Your amount consists of:");
  System.out.println(dollars + " dollar(s)" );
  System.out.println(quarters + " quarters(s)" );
  System.out.println(dimes + " dime(s)" );
  System.out.println(nickels + " nickel(s) ");
  System.out.println(pennies + " pennie(s) ");
  input.close();
    }
  }