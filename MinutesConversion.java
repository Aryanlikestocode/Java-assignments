import java.util.Scanner;

public class MinutesConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();
        int years = minutes / (60 * 24 * 365);
        int days = (minutes / (60 * 24)) % 365;
        int months = days / 30;
        days = days % 30;
         System.out.println("Aryan Kaushik_24csu318");
        System.out.println(years + " Years, " + months + " Months, " + days + " Days");
    }
}
