package Q9;

import java.util.Scanner;

public class Q09 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input values
        System.out.print("Enter principal amount (P): ");
        double P = input.nextDouble();

        System.out.print("Enter interest rate (R %): ");
        double R = input.nextDouble();

        System.out.print("Enter number of years (N): ");
        int N = input.nextInt();

        // Calculate final amount
        double amount = P * Math.pow((1 + R / 100), N);

        // Money earned
        double earned = amount - P;

        // Output
        System.out.printf("Money earned after %d years: %.2f", N, earned);

        input.close();
    }
}