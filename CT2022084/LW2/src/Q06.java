package Q6;

import java.util.Scanner;
import java.time.Year;

public class Q06 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Enter your birth year: ");
        int birthYear = input.nextInt();

        // Current year
        int currentYear = Year.now().getValue();

        // Age
        int age = currentYear - birthYear;

        // Output in required format
        System.out.println("You were born in " + birthYear +
                " and will be (are) " + age + " this year.");

        input.close();
    }
}