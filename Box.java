import java.util.Scanner;

public class Box {
            int width, height, length;

        void setDim(int w, int h, int l) {
            width = w;
            height = h;
            length = l;
        }

        int getVolume() {
            return width * height * length;
        }
    }
    class BoxDemo {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BoxDemo d = new BoxDemo();
          System.out.println("Aryan Kaushik_24csu318");
        System.out.print("Enter dimensions for the box (width, height, length): ");
        int width = sc.nextInt();
        int height = sc.nextInt();
        int length = sc.nextInt();

        d.setDim(width, height, length);

        System.out.println("The volume of the box is: " + d.getVolume());
    }
}
