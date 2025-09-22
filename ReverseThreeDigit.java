import java.util.Scanner;

public class ReverseThreeDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Aryan Kaushik  24csu318");

        if (n >= 100 && n <= 999) {
            int a = n / 100;
            int b = (n / 10) % 10;
            int c = n % 10;
            int rev = c * 100 + b * 10 + a;
            System.out.println("Reversed number: " + rev);
        } else {
            System.out.println("Not a 3-digit number");
        }
    }
}
