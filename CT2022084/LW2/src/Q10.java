package Q10;

import java.util.Scanner;

public class Q10 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final int MONTHS_IN_YEAR = 12;

        // Inputs
        System.out.print("Enter loan amount: ");
        double loanAmount = input.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double annualInterestRate = input.nextDouble();

        System.out.print("Enter loan period (years): ");
        int loanPeriod = input.nextInt();

        // Calculations
        double monthlyInterestRate = annualInterestRate / 100.0 / MONTHS_IN_YEAR;
        int numberOfPayments = loanPeriod * MONTHS_IN_YEAR;

        double monthlyPayment = (loanAmount * monthlyInterestRate) /
                (1 - Math.pow(1 / (1 + monthlyInterestRate), numberOfPayments));

        double totalPayment = monthlyPayment * numberOfPayments;

        // Output (2 decimal places)
        System.out.printf("Monthly Payment: %.2f\n", monthlyPayment);
        System.out.printf("Total Payment: %.2f", totalPayment);

        input.close();
    }
}