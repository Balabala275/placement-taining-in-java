package testquestion;
import java.util.Scanner;
import java.text.DecimalFormat;

public class InterestCalculator {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Create a DecimalFormat object to format output to two decimal places
        DecimalFormat df = new DecimalFormat("0.00");

        // Declare variables
        double principal, rate, hours, simpleInterest;

        // Take input from the user
        System.out.print("Enter the Principal amount (P): ");
        principal = scanner.nextDouble();

        System.out.print("Enter the annual interest Rate (R): ");
        rate = scanner.nextDouble();

        System.out.print("Enter the Time period in hours (H): ");
        hours = scanner.nextDouble();

        // The provided formula (P*R*H)/100 calculates interest based on time in years by default.
        // To use hours, we need to convert hours to years first.
        // There are 8760 hours in a year (365 days * 24 hours/day).
        double timeInYears = hours / 8760.0;

        // Calculate simple interest using the standard formula SI = (P * R * T) / 100
        simpleInterest = (principal * rate * timeInYears) / 100;

        // Display the result, formatted to two decimal places
        System.out.println("The Simple Interest is: " + df.format(simpleInterest));

        // Close the scanner
        scanner.close();
    }
}
