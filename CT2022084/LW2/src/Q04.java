package Q4;

import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input body weight
        System.out.print("Enter your body weight (in pound): ");
        double bodyWeight = input.nextDouble();

        // Calculate calories
        double calories = bodyWeight * 19;

        // Output
        System.out.println("Calories needed per day: " + calories);

        input.close();
    }
}
