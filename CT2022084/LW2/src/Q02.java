package Q2;

import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter length in centimeters: ");
        double cm = input.nextDouble();

        double totalInches = cm / 2.54;

        int feet = (int) (totalInches / 12);
        int inches = (int) Math.round(totalInches % 12);

        // One line output
        System.out.println(feet + " ft " + inches + " in");

        input.close();
    }
}