import java.io.File;

public class ChangeFilePermissions {
    public static void main(String[] args) {
        File file = new File("example.txt");

        if (file.exists()) {
            file.setWritable(false);
            file.setReadable(true);

            System.out.println("File permissions changed successfully!");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
        } else {
            System.out.println("File not found!");
        }

        System.out.println("Aryan Kaushik 24CSU318");
   }
}