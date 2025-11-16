class CheckArgumentException extends Exception {
    CheckArgumentException(String message) {
        super(message);
    }
}

public class CheckArgumentExceptionDemo {
    public static void main(String[] args) {
        try {
            if (args.length < 5) {
                throw new CheckArgumentException("Error: Please enter 5 integer command line arguments!");
            }

            int sum = 0;
            System.out.println("You entered the following numbers:");
            for (int i = 0; i < 5; i++) {
                int num = Integer.parseInt(args[i]);
                System.out.println("Number " + (i + 1) + ": " + num);
                sum += num;
            }

            System.out.println("Sum of all 5 numbers = " + sum);
        } catch (CheckArgumentException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers only!");
        }

        System.out.println("Aryan Kaushik 24CSU318");
    }
}
