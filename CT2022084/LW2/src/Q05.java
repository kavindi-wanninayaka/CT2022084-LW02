package Q5;

import java.util.Scanner;

public class Q05 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Conversion
        double celsius = (5.0 / 9.0) * (fahrenheit - 32);

        // Output (2 decimal places)
        System.out.printf("Temperature in Celsius: %.2f", celsius);

        input.close();
    }
}