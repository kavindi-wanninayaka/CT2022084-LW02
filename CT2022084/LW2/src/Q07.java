package Q7;

import java.util.Scanner;

public class Q07 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input weight and height
        System.out.print("Enter weight (kg): ");
        int w = input.nextInt();

        System.out.print("Enter height (cm): ");
        int h = input.nextInt();

        // BMI calculation
        double bmi = w / Math.pow(h / 100.0, 2);

        // Output (2 decimal places)
        System.out.printf("BMI: %.2f", bmi);

        input.close();
    }
}