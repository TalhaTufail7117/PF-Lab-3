import java.util.Scanner;
public class AppleDistribution {
  public static void main(String[] args) {
  Scanner input = new Scanner (System.in);
  int N = input.nextInt();
  int K = input.nextInt();
  int eachGets = K / N;
  int remain = K % N;
  System.out.println(eachGets);
  System.out.println(remain);
  input.close();
     }
  }