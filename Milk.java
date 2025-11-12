import java.util.Scanner;
public class Milk {
  public static void main(String[] args) {
  Scanner input = new Scanner (System.in);
  System.out.print("Enter total amount of milk produced (in liters): ");
  double totalMilk = input.nextDouble();
  final double CARTON_CAPACITY = 3.78;
  int cartons = (int)Math.round(totalMilk / CARTON_CAPACITY);
  final double COST_PER_LITER = 0.38;
  double cost = totalMilk * COST_PER_LITER;
  final double PROFIT_PER_CARTON = 0.27;
  double profit = cartons * PROFIT_PER_CARTON;
  System. out.println("Number of cartons needed: " + cartons);
  System. out.println("Cost of producing milk: $" + cost);
  System. out.println("Profit from producing milk: $" + profit);
  input.close();
    }
  }