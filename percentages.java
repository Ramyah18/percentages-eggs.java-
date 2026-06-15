import java.util.Scanner;

public class Percentages {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the first double value: ");
        double first = scanner.nextDouble();
        
        System.out.print("Enter the second double value: ");
        double second = scanner.nextDouble();
        
        System.out.println("\n--- Standard Order ---");
        computePercent(first, second);
        
        System.out.println("\n--- Reversed Order ---");
        computePercent(second, first);
        
        scanner.close();
    }

    /**
     * Computes and displays what percent the first value is of the second value.
     * Includes a check to prevent division-by-zero errors.
     */
    public static void computePercent(double first, double second) {
        if (second == 0.0) {
            System.out.println("Error: Cannot divide by zero. The second value cannot be 0.0.");
        } else {
            double percentage = (first / second) * 100.0;
            System.out.printf("%.1f is %.1f percent of %.1f%n", first, percentage, second);
        }
    }
}