import java.io.*;

public class SimpleReadWrite {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, this is a sample text written to file.\n");
            writer.write("Java File Handling Example.");
            writer.close();

            FileReader reader = new FileReader("sample.txt");
            int ch;
            System.out.println("Contents of the file:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        System.out.println("\n\n--- Aryan Kaushik  24CSU318---");
      }
}