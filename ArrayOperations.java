import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[9];

        System.out.println("Enter 9 numbers:");
        for (int i = 0; i < 9; i++) {
            numbers[i] = sc.nextInt();
        }

        boolean running = true;

        while (running) {
            System.out.println("1.sum");
            System.out.println("2.minima");
            System.out.println("3.maxima");
            int choice = sc.nextInt();
System.out.println("Aryan Kaushik 24csu318");
            if (choice == 1) {
                int sum = 0;
                for (int num : numbers) {
                    sum += num;
                }
                System.out.println("Sum: " + sum);
            } else if (choice == 2) {
                int min = numbers[0];
                for (int num : numbers) {
                    if (num < min) {
                        min = num;
                    }
                }
                System.out.println("Minima: " + min);
            } else if (choice == 3) {
                int max = numbers[0];
                for (int num : numbers) {
                    if (num > max) {
                        max = num;
                    }
                }
                System.out.println("Maxima: " + max);
            } else if (choice == 4) {
                running = false;
                System.out.println("Exit");
            } else {
                System.out.println("bad choice");
            }
        }

        sc.close();
    }
}
