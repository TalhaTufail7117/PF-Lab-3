import java.util.Scanner; 
public class Time {
  public static void main(String[] args ) {
  Scanner input = new Scanner(System.in);
  System.out.println("Enter number of minutes passed since midnight (e.g.,125): ");
  int N = input.nextInt();
  int hours = (N / 60) % 24;
  int minutes = N % 60;
  System.out.println(hours + " " + minutes);
  input.close();
    }
  }
  