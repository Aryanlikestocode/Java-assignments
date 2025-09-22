import java.util.Scanner;

class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Aryan Kaushik  24csu318");
        
        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();
        
        int digit1 = num / 100;        
        int digit2 = (num / 10) % 10;  
        int digit3 = num % 10;         
        int rev = digit3*100+digit2*10+digit1;
        int sum = digit1 + digit2 + digit3;
        
        System.out.println("Sum of digits: " + sum);
        System.out.println("reverse of diigits "+rev);
    }
}
