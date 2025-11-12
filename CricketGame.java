import java.util.Scanner;
public class CricketGame {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number of Class A tickets sold: ");
    int classA = input.nextInt();
    System.out.print("Enter number of Class B tickets sold: ");
    int classB = input.nextInt();
    System.out.print("Enter number of Class C tickets sold: ");
    int classC = input.nextInt();
    System.out.print("Enter number of Class D tickets sold: ");
    int classD = input.nextInt();
    int incomeA = classA * 20;
    int incomeB = classB * 15;
    int incomeC = classC * 10;
    int incomeD = classD * 5;
    int totalIncome = incomeA + incomeB + incomeC + incomeD;
    System.out.println("\n--- Income Report ---");
    System.out.println("Class A income: $" + incomeA);
    System.out.println("Class B income: $" + incomeB);
    System.out.println("Class C income: $" + incomeC);
    System.out.println("Class D income: $" + incomeD);
    System.out.println("Total income: $" + totalIncome);
    input.close();
       }
    }
