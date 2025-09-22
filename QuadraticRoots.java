import java.util.Scanner;
import java.lang.Math;

public class QuadraticRoots {
    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
        System.out.println("Aryan Kaushik  24csu318");2
    
        System.out.println("=== Quadratic Equation Root Finder ===");
        System.out.println("This program finds roots of ax² + bx + c = 0");
        System.out.println();
        
        // Get coefficients from user
        System.out.print("Enter coefficient a (cannot be 0): ");
        double a = input.nextDouble();
        
        System.out.print("Enter coefficient b: ");
        double b = input.nextDouble();
        
        System.out.print("Enter coefficient c: ");
        double c = input.nextDouble();
        
        
        if (a == 0) {
            System.out.println("Error: 'a' cannot be zero in a quadratic equation!");
            System.out.println("This would make it a linear equation, not quadratic.");
        } else {
        
            System.out.println("\nYour equation: " + a + "x² + " + b + "x + " + c + " = 0");
            
    
            double discriminant = (b * b) - (4 * a * c);
            
            System.out.println("Discriminant = b² - 4ac = " + discriminant);
            System.out.println();
            if (discriminant > 0) {
                
                System.out.println("Discriminant > 0: Two distinct real roots exist");
                
                double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                
                System.out.println("Root 1 = " + String.format("%.4f", root1));
                System.out.println("Root 2 = " + String.format("%.4f", root2));
                
            } else if (discriminant == 0) {
        
                System.out.println("Discriminant = 0: One repeated real root exists");
                
                double root = -b / (2 * a);
                
                System.out.println("Root = " + String.format("%.4f", root));
                System.out.println("(repeated"); 
                
            } else {
        
                System.out.println("Discriminant < 0: 2 comblex roots");
                
    
                double realPart = -b / (2 * a);
                double imaginary = Math.sqrt(-discriminant) / (2 * a);
                
                System.out.println("Root 1 = " + String.format("%.4f", realPart) + " + " + String.format("%.4f", imaginary) + "i");
                System.out.println("Root 2 = " + String.format("%.4f", realPart) + " - " + String.format("%.4f", imaginary) + "i");
            
            }
        }
        

        input.close();
    
    }
}