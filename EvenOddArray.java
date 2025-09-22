import java.util.Scanner;

public class EvenOddArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println("Aryan Kaushik 24csu318");
    
        int evenCount = 0, oddCount = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) evenCount++;
            else oddCount++;
        }

        int[] evenArray = new int[evenCount];
        int[] oddArray = new int[oddCount];
        int e = 0, o = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) evenArray[e++] = arr[i];
            else oddArray[o++] = arr[i];
        }

        System.out.print("Original Array: ");
        for (int i : arr) System.out.print(i + " ");
        System.out.println("\nLength: " + arr.length);

        System.out.print("Even Array: ");
        for (int i : evenArray) System.out.print(i + " ");
        System.out.println("\nLength: " + evenArray.length);

        System.out.print("Odd Array: ");
        for (int i : oddArray) System.out.print(i + " ");
        System.out.println("\nLength: " + oddArray.length);
    }
}
