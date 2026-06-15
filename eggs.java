import java.util.Scanner;

public class Eggs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of eggs ordered: ");
        int eggs = scanner.nextInt();
        
        // Call methods to perform calculations
        int dozens = calculateDozens(eggs);
        int loose = calculateLooseEggs(eggs);
        double totalCost = calculateTotalCost(dozens, loose);
        
        // Build and display the explanation
        String explanation = buildExplanation(eggs, dozens, loose, totalCost);
        System.out.println(explanation);
        
        scanner.close();
    } // Closes main method

    /**
     * Calculates the number of dozens in the total egg count.
     */
    public static int calculateDozens(int eggs) {
        return eggs / 12;
    } // Closes calculateDozens

    /**
     * Calculates the leftover loose eggs (not part of a dozen).
     */
    public static int calculateLooseEggs(int eggs) {
        return eggs % 12;
    } // Closes calculateLooseEggs

    /**
     * Calculates the total cost based on dozens and loose eggs.
     */
    public static double calculateTotalCost(int dozens, int looseEggs) {
        return (dozens * 3.25) + (looseEggs * 0.45);
    } // Closes calculateTotalCost

    /**
     * Builds a full explanatory string for the order.
     */
    public static String buildExplanation(int totalEggs, int dozens, int looseEggs, double totalCost) {
        return String.format("You ordered %d eggs. That's %d dozen at $3.25 per dozen and %d loose eggs at $0.45 each for a total of $%.2f.",
                totalEggs, dozens, looseEggs, totalCost);
    } // Closes buildExplanation

} // <-- THIS is the brace that was missing! It closes the Eggs class.