import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Aryan Kaushik_24csu318");
        int num = sc.nextInt();
        boolean prime = true;
        if (num <= 1) prime = false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                prime = false;
                break;
            }
        }
        if (prime) System.out.println("Prime");
        else System.out.println("Not Prime");
    }
}
