package Q8;

import java.util.Scanner;

public class Q08 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input radius
        System.out.print("Enter radius: ");
        double r = input.nextDouble();

        // Calculate volume (using PI = 3.14 as given)
        double volume = (4.0 / 3.0) * 3.14 * Math.pow(r, 3);

        // Output (2 decimal places)
        System.out.printf("Volume of sphere: %.2f", volume);

        input.close();
    }
}