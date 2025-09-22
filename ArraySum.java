import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int sum = 0, altSum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            if (i % 2 == 0) altSum += arr[i];
        }
        System.out.println("Sum: " + sum);
        System.out.println("Alternate Sum: " + altSum);
        System.out.println("Aryan Kaushik_24csu318");
    }
}
