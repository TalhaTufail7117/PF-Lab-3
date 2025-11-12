import java.util.Scanner;
public class ReplacingDesks {
  public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
  int a = input.nextInt();
  int b = input.nextInt();
  int c = input.nextInt();
  int NewDesks = (a + b + c)/2;
  System.out.println(NewDesks);
  input.close();
    }
  }