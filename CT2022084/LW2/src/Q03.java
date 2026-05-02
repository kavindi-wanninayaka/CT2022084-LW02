package Q3;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Convert to Fahrenheit
        double fahrenheit = (1.8 * celsius) + 32;

        // Output (one line)
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        input.close();
    }
}
