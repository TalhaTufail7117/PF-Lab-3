import java.util.Scanner;
public class SummerJob {
  public static void main(String[] args) {
  Scanner input = new Scanner (System.in);
  final double payperhour = 15.50;
  System.out.println("Enter number of hours you worked in one week: ");
  double hoursperweek = input.nextDouble();
  double incomeBeforeTax = payperhour * hoursperweek * 5;
  double incomeAfterTax = incomeBeforeTax * (1-0.14);
  double clothes = incomeAfterTax * 0.10;
  double supplies = incomeAfterTax * 0.01;
  double remaining = incomeAfterTax - clothes - supplies;
  double savingBonds = remaining * 0.25;
  double parentBonds = savingBonds * 0.50;
  System.out.println("Income Before Tax: $" + incomeBeforeTax);
  System.out.println("Income After Tax: $" + incomeAfterTax); 
  System.out.println("Money spent on Clothes: $" + clothes); 
  System.out.println("Money spent on school  supplies: $" + supplies);
  System.out.println("Money spent on saving bonds: $" + savingBonds); 
  System.out.println("Money your parents spent on bonds: $" + parentBonds);
  input.close();
    }
  } 