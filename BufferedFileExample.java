import java.io.*;

public class BufferedFileExample {
    public static void main(String[] args) {
        String fileName = "student_data.txt";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            bw.write("Serial No\tFirst Name\tCGPA\tGrade");
            bw.newLine();
            bw.write("1\tAryaveer\t9.5\tA+");
            bw.newLine();
            bw.write("2\tKabir\t8.5\tA");
            bw.newLine();
            bw.write("3\tMadhav\t8.2\tA");
            bw.newLine();
            bw.write("4\tAryan\t7.8\tB+");
            bw.close();
            System.out.println("Data written successfully!");

            System.out.println("\nReading Data from file:");
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        System.out.println("\nAryan Kaushik 24CSU318");
  }
}