import java.io.File;
import java.util.Scanner;

public class CheckFileType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file or directory name: ");
        String name = sc.nextLine();

        File f = new File(name);

        if (f.exists()) {
            if (f.isFile()) {
                System.out.println(f.getName() + " is a file.");
            } else if (f.isDirectory()) {
                System.out.println(f.getName() + " is a directory.");
            }
        } else {
            System.out.println("File or directory does not exist.");
        }

        System.out.println("Aryan kaushik  24CSU318");
        sc.close();
  }
}