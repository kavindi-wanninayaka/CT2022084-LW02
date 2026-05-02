package Q1;

import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // a. sqrt(B^2 + 4AC)
        System.out.print("Enter value for A: ");
        double A = input.nextDouble();

        System.out.print("Enter value for B: ");
        double B = input.nextDouble();

        System.out.print("Enter value for C: ");
        double C = input.nextDouble();

        double resultA = Math.sqrt(B * B + 4 * A * C);
        System.out.println("Answer (a): " + resultA);

        // b. sqrt(X + 4Y^3)
        System.out.print("\nEnter value for X: ");
        double X = input.nextDouble();

        System.out.print("Enter value for Y: ");
        double Y = input.nextDouble();

        double resultB = Math.sqrt(X + 4 * Math.pow(Y, 3));
        System.out.println("Answer (b): " + resultB);

        // c. cube root of (X * Y)
        double resultC = Math.cbrt(X * Y);
        System.out.println("Answer (c): " + resultC);

        // d. area of a circle
        System.out.print("\nEnter radius (r): ");
        double r = input.nextDouble();

        double resultD = Math.PI * r * r;
        System.out.println("Answer (d): " + resultD);

        input.close();
    }
}