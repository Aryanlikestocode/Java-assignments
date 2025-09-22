import java.util.Scanner;

class AddSub {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1, num2;
System.out.println("Aryan Kaushik 24csu318");
        System.out.print("Enter first number: ");
        num1 = scan.nextInt();

        System.out.print("Enter second number: ");
        num2 = scan.nextInt();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));
    }
}
