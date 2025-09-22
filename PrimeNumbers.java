public class PrimeNumbers {
    public static void main(String[] args) {
        int n = 100;
        System.out.println("Prime numbers up to " + n + " are:");
         System.out.println("Aryan Kaushik_24csu318");
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}
