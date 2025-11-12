import java.util.Scanner;
public class IntegerReader {
  public static void main (String[] args) {
  Scanner input = new Scanner (System.in);
  System.out.println("Enter an Integer between 0 and 1000: ");
  int number = input.nextInt();
  int digit1 = number % 10;
  int digit2 = (number / 10) % 10;
  int digit3 = (number / 100) % 10;
  int totalSum = digit1 + digit2 + digit3;
  System.out.println("The sum of the Digits is: " + totalSum);
  input.close();
    }
  }