import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number");
        int number = scanner.nextInt();
         System.out.println("Aryan Kaushik_24csu318");
        System.out.println("\nMultiplication Table of "+number+":");
        int i = 1;
        do {
            int result = number * i;
            System.out.println(number + "x"+ i +" = " + result);
            i++;
        } while (i <= 10);
        
        scanner.close();
    }
}